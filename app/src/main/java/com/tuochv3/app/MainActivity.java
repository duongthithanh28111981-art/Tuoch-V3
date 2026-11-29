package com.tuochv3.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private boolean enabled = false;
    private TextView status;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("TUOCH V3");
        title.setTextSize(34);
        title.setTextColor(Color.RED);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("TOUCH OPTIMIZATION");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.GRAY);
        subtitle.setGravity(Gravity.CENTER);

        button = new Button(this);
        button.setText("BẬT TỐI ƯU");
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(Color.RED)
        );

        status = new TextView(this);
        status.setText("TRẠNG THÁI: ĐANG TẮT");
        status.setTextSize(17);
        status.setTextColor(Color.BLACK);
        status.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams buttonParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        buttonParams.setMargins(0, 45, 0, 25);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(button, buttonParams);
        layout.addView(status);

        button.setOnClickListener(v -> {
            enabled = !enabled;

            if (enabled) {
                button.setText("TẮT TỐI ƯU");
                status.setText("TRẠNG THÁI: ĐANG BẬT");
            } else {
                button.setText("BẬT TỐI ƯU");
                status.setText("TRẠNG THÁI: ĐANG TẮT");
            }
        });

        setContentView(layout);
    }
          }
