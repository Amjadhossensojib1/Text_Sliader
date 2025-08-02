package com.amjad.textsliader;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.widget.TextSwitcher;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextSwitcher textSwitcher;
    private final String[] messages = {
            "আল্লাহ সবসময় আমাদের সঙ্গে আছেন।",
            "নামাজ মানুষকে মন্দ কাজ থেকে বিরত রাখে।",
            "জ্ঞান অর্জন প্রত্যেক মুসলিমের দায়িত্ব।"
    };

    private int index = 0;
    private final Handler handler = new Handler();

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            textSwitcher.setText(messages[index]);
            index = (index + 1) % messages.length;
            handler.postDelayed(this, 5000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textSwitcher = findViewById(R.id.textSwitcher);
        textSwitcher.setFactory(() -> {
            TextView textView = new TextView(MainActivity.this);
            textView.setTextSize(18);
            textView.setTextColor(Color.BLACK);
            textView.setGravity(Gravity.CENTER);
            return textView;
        });

        textSwitcher.setText(messages[0]);
        handler.postDelayed(runnable, 5000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }
}
