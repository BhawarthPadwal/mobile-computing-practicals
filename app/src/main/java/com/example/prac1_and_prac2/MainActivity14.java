package com.example.prac1_and_prac2;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity14 extends AppCompatActivity {

    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main14);
        imageView = findViewById(R.id.imageView); // Initialize once

    }

    public void move(View view) {
        startAnimation(R.anim.move);
    }

    public void fade(View view) {
        startAnimation(R.anim.fade_in);
    }

    public void rotate(View view) {
        startAnimation(R.anim.rotate);
    }

    public void blink(View view) {
        startAnimation(R.anim.blink);
    }

    private void startAnimation(int animationResource) {
        Animation animation = AnimationUtils.loadAnimation(getApplicationContext(), animationResource);
        imageView.startAnimation(animation);
    }
}