package com.example.prac1_and_prac2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button button;
    private EditText editText;
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button = findViewById(R.id.button1);
        editText = findViewById(R.id.edit1);
        textView = findViewById(R.id.text1);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String message = editText.getText().toString();
                if (!message.isEmpty()) {
                    textView.setText(message);
                } else {
                    textView.setText("Please enter a message");
                }
            }
        });

    }
}
    /*@Override
    Log.d("Lifecycle", "Bhawarth Padwal(Roll No: 107)");
        Log.d("Lifecycle", "onCreate called");
    protected void onStart() {
        super.onStart();
        Log.d("Lifecycle", "onStart called");  }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Lifecycle", "onResume called"); }
    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "onPause called"); }
    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle", "onStop called"); }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Lifecycle", "onRestart called"); }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy called");
    }
}*/