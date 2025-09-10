package com.example.prac1_and_prac2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity9 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(new Mview(this));
    }

    private class Mview extends View {

        Paint p;

        public Mview(Context context) {
            super(context);
            p = new Paint();
            p.setStyle(Paint.Style.FILL);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            int x = getWidth();
            int y = getHeight();

            int rad = 100;

            // Paint background white
            p.setColor(Color.WHITE);
            canvas.drawPaint(p);

            // Draw yellow circle in center
            p.setColor(Color.YELLOW);
            canvas.drawCircle(x / 2, y / 2, rad, p);

            // Draw rectangle (left, top, right, bottom)
            p.setColor(Color.RED);
            canvas.drawRect(100, 100, 300, 250, p);
        }
    }
}