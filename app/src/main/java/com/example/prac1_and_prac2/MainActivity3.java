package com.example.prac1_and_prac2;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
    }
    public void ADD(View view) {
        performOperation(view, Operation.ADD);
    }

    public void SUB(View view) {
        performOperation(view, Operation.SUBTRACT);
    }

    public void MUL(View view) {
        performOperation(view, Operation.MULTIPLY);
    }

    public void DIV(View view) {
        performOperation(view, Operation.DIVIDE);
    }

    private void performOperation(View view, Operation operation) {
        EditText num1 = findViewById(R.id.num1);
        EditText num2 = findViewById(R.id.num2);
        EditText result = findViewById(R.id.result);

        try {
            int x = Integer.parseInt(num1.getText().toString());
            int y = Integer.parseInt(num2.getText().toString());
            float result_num = 0;

            switch (operation) {
                case ADD:
                    result_num = x + y;
                    break;
                case SUBTRACT:
                    result_num = x - y;
                    break;
                case MULTIPLY:
                    result_num = x * y;
                    break;
                case DIVIDE:
                    if (y != 0) {
                        result_num = (float) x / y;
                    } else {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    break;
            }

            result.setText(String.valueOf(result_num));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private enum Operation {
        ADD, SUBTRACT, MULTIPLY, DIVIDE
    }
}

