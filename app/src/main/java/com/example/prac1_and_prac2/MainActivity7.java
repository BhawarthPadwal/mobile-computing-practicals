package com.example.prac1_and_prac2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity7 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main7);
        TextView tv1 = findViewById(R.id.tv_name);
        TextView tv2 = findViewById(R.id.tv_gender);
        TextView tv3 = findViewById(R.id.tv_Course);
        TextView tv4 = findViewById(R.id.tv_rating);

        Intent intent = getIntent();
        String name = intent.getStringExtra("NAME");
        String gender = intent.getStringExtra("GENDER");
        String course = intent.getStringExtra("COURSE");
        String rating = intent.getStringExtra("RATING");

        tv1.setText("Name: " + name);
        tv2.setText("Gender: " + gender);
        tv3.setText("Course: " + course);
        tv4.setText("Rating: " + rating);
    }
}