package com.example.prac1_and_prac2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RatingBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity6 extends AppCompatActivity {

    EditText e1;
    RadioButton r1, r2;
    CheckBox c1, c2;
    Button b1;
    RatingBar rb1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

        e1 = findViewById(R.id.et1);
        r1 = findViewById(R.id.rb1);
        r2 = findViewById(R.id.rb2);
        c1 = findViewById(R.id.cb1);
        c2 = findViewById(R.id.cb2);
        b1 = findViewById(R.id.b1);
        rb1 = findViewById(R.id.ratingbar1);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gender;
                String name = e1.getText().toString();
                String course = "";
                String rating = String.valueOf(rb1.getRating());

                if (r1.isChecked()) {
                    gender = r1.getText().toString();
                } else {
                    gender = r2.getText().toString();
                }

                if (c1.isChecked()) {
                    course += c1.getText().toString();
                }
                if (c2.isChecked()) {
                    if (!course.isEmpty()) {
                        course += ", ";
                    }
                    course += c2.getText().toString();
                }

                Intent intent = new Intent(MainActivity6.this, MainActivity7.class);
                intent.putExtra("NAME", name);
                intent.putExtra("GENDER", gender);
                intent.putExtra("COURSE", course);
                intent.putExtra("RATING", rating);
                startActivity(intent);
            }
        });
    }

}