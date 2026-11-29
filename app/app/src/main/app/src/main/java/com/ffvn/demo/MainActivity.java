package com.ffvn.demo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {

    static {
        System.loadLibrary("ffvndemo");
    }

    private native void nativeSetHeadshot(boolean enabled);
    private native void nativeSetEsp(boolean enabled);

    private boolean headshot = false;
    private boolean esp = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.rgb(20, 20, 28));

        TextView title = new TextView(this);
        title.setText("FFVN DEMO MENU");
        title.setTextSize(26);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText("C++ Native Android Demo");
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        Button headButton = new Button(this);
        headButton.setText("HEADSHOT DEMO: OFF");
        layout.addView(headButton);

        Button espButton = new Button(this);
        espButton.setText("ESP DEMO: OFF");
        layout.addView(espButton);

        headButton.setOnClickListener(v -> {
            headshot = !headshot;
            nativeSetHeadshot(headshot);
            headButton.setText("HEADSHOT DEMO: " +
                    (headshot ? "ON" : "OFF"));
        });

        espButton.setOnClickListener(v -> {
            esp = !esp;
            nativeSetEsp(esp);
            espButton.setText("ESP DEMO: " +
                    (esp ? "ON" : "OFF"));
        });

        setContentView(layout);
    }
}
