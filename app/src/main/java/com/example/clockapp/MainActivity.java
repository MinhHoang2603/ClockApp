package com.example.clockapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {
    private TextView alarmButton;
    private TextView clockButton;
    private TextView timerButton;
    private TextView stopwatchButton;
    private ImageView addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        findViews();
        setEven();

        if (savedInstanceState == null) {
            alarmButton.setSelected(true);
            alarmButton.setTextColor(getResources().getColor(R.color.selected_text_color));
            loadFragment(new AlarmActivity());
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    void setEven() {
        alarmButton.setSelected(true);
        alarmButton.setTextColor(getResources().getColor(R.color.selected_text_color));
        alarmButton.setOnClickListener(v -> {
            clearSelection();
            alarmButton.setSelected(true);
            loadFragment(new AlarmActivity());
            alarmButton.setTextColor(getResources().getColor(R.color.selected_text_color));
        });
        clockButton.setOnClickListener(v -> {
            clearSelection();
            clockButton.setSelected(true);
            loadFragment(new ClockActivity());
            clockButton.setTextColor(getResources().getColor(R.color.selected_text_color));
        });
        timerButton.setOnClickListener(v -> {
            clearSelection();
            timerButton.setSelected(true);
            loadFragment(new TimerActivity());
            timerButton.setTextColor(getResources().getColor(R.color.selected_text_color));
        });
        stopwatchButton.setOnClickListener(v -> {
            clearSelection();
            stopwatchButton.setSelected(true);
            loadFragment(new StopwatchActivity());
            stopwatchButton.setTextColor(getResources().getColor(R.color.selected_text_color));
        });
    }
    void findViews() {
        alarmButton = findViewById(R.id.alarm_button);
        clockButton = findViewById(R.id.clock_button);
        timerButton = findViewById(R.id.timer_button);
        stopwatchButton = findViewById(R.id.stopwatch_button);
        addButton = findViewById(R.id.add_button);
    }
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.content_container, fragment)
                .commit();
    }
    private void clearSelection() {
        alarmButton.setSelected(false);
        clockButton.setSelected(false);
        timerButton.setSelected(false);
        stopwatchButton.setSelected(false);
        alarmButton.setTextColor(getResources().getColor(R.color.text_color));
        clockButton.setTextColor(getResources().getColor(R.color.text_color));
        timerButton.setTextColor(getResources().getColor(R.color.text_color));
        stopwatchButton.setTextColor(getResources().getColor(R.color.text_color));
    }
}