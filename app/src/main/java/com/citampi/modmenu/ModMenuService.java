package com.citampi.modmenu;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class ModMenuService extends Service {

    private WindowManager windowManager;
    private View floatingButton;
    private View overlayMenu;
    private boolean isMenuVisible = false;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);

        // Create floating button
        createFloatingButton();

        // Create overlay menu (initially hidden)
        createOverlayMenu();

        return START_STICKY;
    }

    private void createFloatingButton() {
        floatingButton = LayoutInflater.from(this).inflate(R.layout.floating_button, null);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 0;
        params.y = 100;

        floatingButton.setOnTouchListener(new View.OnTouchListener() {
            private int initialX;
            private int initialY;
            private float initialTouchX;
            private float initialTouchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = params.x;
                        initialY = params.y;
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        params.x = initialX + (int) (event.getRawX() - initialTouchX);
                        params.y = initialY + (int) (event.getRawY() - initialTouchY);
                        windowManager.updateViewLayout(floatingButton, params);
                        return true;

                    case MotionEvent.ACTION_UP:
                        if (Math.abs(event.getRawX() - initialTouchX) < 10 &&
                            Math.abs(event.getRawY() - initialTouchY) < 10) {
                            toggleMenu();
                        }
                        return true;
                }
                return false;
            }
        });

        windowManager.addView(floatingButton, params);
    }

    private void createOverlayMenu() {
        overlayMenu = LayoutInflater.from(this).inflate(R.layout.overlay_menu, null);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.CENTER;
        params.x = 0;
        params.y = 0;

        // Setup Money Editor
        EditText moneyInput = overlayMenu.findViewById(R.id.money_input);
        Button btnSetMoney = overlayMenu.findViewById(R.id.btn_set_money);

        btnSetMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String moneyStr = moneyInput.getText().toString();
                if (!moneyStr.isEmpty()) {
                    int money = Integer.parseInt(moneyStr);
                    setMoney(money);
                    Toast.makeText(ModMenuService.this, "Money set to: " + money, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Setup Stats Editor
        final SeekBar energySeekbar = overlayMenu.findViewById(R.id.energy_seekbar);
        final SeekBar hungerSeekbar = overlayMenu.findViewById(R.id.hunger_seekbar);
        final SeekBar socialSeekbar = overlayMenu.findViewById(R.id.social_seekbar);

        final TextView energyLabel = overlayMenu.findViewById(R.id.energy_label);
        final TextView hungerLabel = overlayMenu.findViewById(R.id.hunger_label);
        final TextView socialLabel = overlayMenu.findViewById(R.id.social_label);

        energySeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                energyLabel.setText("Energy: " + progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        hungerSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                hungerLabel.setText("Hunger: " + progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        socialSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                socialLabel.setText("Social: " + progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        Button btnApplyStats = overlayMenu.findViewById(R.id.btn_apply_stats);
        btnApplyStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int energy = energySeekbar.getProgress();
                int hunger = hungerSeekbar.getProgress();
                int social = socialSeekbar.getProgress();

                setStats(energy, hunger, social);
                Toast.makeText(ModMenuService.this, "Stats applied!", Toast.LENGTH_SHORT).show();
            }
        });

        // Setup Time Controller
        final Spinner timeSpeedSpinner = overlayMenu.findViewById(R.id.time_speed_spinner);
        Button btnSetTime = overlayMenu.findViewById(R.id.btn_set_time);

        btnSetTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selected = timeSpeedSpinner.getSelectedItem().toString();
                float speed = parseTimeSpeed(selected);
                setTimeScale(speed);
                Toast.makeText(ModMenuService.this, "Speed set to: " + selected, Toast.LENGTH_SHORT).show();
            }
        });

        windowManager.addView(overlayMenu, params);
        overlayMenu.setVisibility(View.GONE); // Start hidden
    }

    private void toggleMenu() {
        isMenuVisible = !isMenuVisible;
        overlayMenu.setVisibility(isMenuVisible ? View.VISIBLE : View.GONE);
    }

    // Game modification methods
    private void setMoney(int amount) {
        // This would write to game memory
        // In real implementation, use direct memory access or Unity API
        Toast.makeText(this, "Setting money to: " + amount, Toast.LENGTH_SHORT).show();
    }

    private void setStats(int energy, int hunger, int social) {
        // This would modify game stats
        Toast.makeText(this, "Stats: E=" + energy + " H=" + hunger + " S=" + social,
                      Toast.LENGTH_SHORT).show();
    }

    private void setTimeScale(float speed) {
        // This would modify Unity's Time.timeScale
        Toast.makeText(this, "Time scale: " + speed + "x", Toast.LENGTH_SHORT).show();
    }

    private float parseTimeSpeed(String speedStr) {
        // Extract number from string like "2x (Fast)"
        String[] parts = speedStr.split("x");
        return Float.parseFloat(parts[0].trim());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (floatingButton != null) {
            windowManager.removeView(floatingButton);
        }
        if (overlayMenu != null) {
            windowManager.removeView(overlayMenu);
        }
    }
}