package com.example.prac1_and_prac2;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity13 extends AppCompatActivity implements View.OnClickListener {

    SQLiteDatabase db;
    EditText editSearchContact, editName, editEmailAddress, editMessage;
    Button btnSave, btnDelete, btnModify, btnView, btnSearch;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main13);
        // Create or open database
        db = openOrCreateDatabase("ContactDb", Context.MODE_PRIVATE, null);

        // Create table if it doesn't exist
        db.execSQL("CREATE TABLE IF NOT EXISTS Contact(cId INTEGER PRIMARY KEY AUTOINCREMENT, Name VARCHAR, Mail VARCHAR, CMessage VARCHAR);");

        // Initialize views
        editSearchContact = findViewById(R.id.editTextSearch);
        editName = findViewById(R.id.editTextName);
        editEmailAddress = findViewById(R.id.editTextEmailAddress);
        editMessage = findViewById(R.id.editTextMessage);

        btnSave = findViewById(R.id.btnsave);
        btnDelete = findViewById(R.id.btndel);
        btnModify = findViewById(R.id.btnupdate);
        btnView = findViewById(R.id.btnselect);
        btnSearch = findViewById(R.id.btnselectperticular);

        // Set click listeners
        btnSave.setOnClickListener( this);
        btnDelete.setOnClickListener( this);
        btnModify.setOnClickListener( this);
        btnView.setOnClickListener( this);
        btnSearch.setOnClickListener(this);
    }

    private void showMessage(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnsave) {
            saveData();
        } else if (v.getId() == R.id.btnupdate) {
            updateData();
        } else if (v.getId() == R.id.btndel) {
            deleteData();
        } else if (v.getId() == R.id.btnselect) {
            selectAllData();
        } else if (v.getId() == R.id.btnselectperticular) {
            selectParticularData();
        }
    }

    private void saveData() {
        if (isAnyFieldEmpty(editName, editEmailAddress, editMessage)) {
            showMessage(this, "Please enter all values");
            return;
        }

        String sql = "INSERT INTO Contact(Name, Mail, CMessage) VALUES (?, ?, ?)";
        db.execSQL(sql, new Object[]{
                editName.getText().toString(),
                editEmailAddress.getText().toString(),
                editMessage.getText().toString()
        });

        clearFields();
        showMessage(this, "Response Noted, Thanks!!");
    }

    private void updateData() {
        if (editSearchContact.getText().toString().trim().isEmpty()) {
            showMessage(this, "Enter Name");
            return;
        }

        Cursor c = db.rawQuery("SELECT * FROM Contact WHERE Name = ?", new String[]{editSearchContact.getText().toString()});
        if (c.moveToFirst()) {
            String sql = "UPDATE Contact SET Name = ?, Mail = ?, CMessage = ? WHERE Name = ?";
            db.execSQL(sql, new Object[]{
                    editName.getText().toString(),
                    editEmailAddress.getText().toString(),
                    editMessage.getText().toString(),
                    editSearchContact.getText().toString()
            });
            clearFields();
            editSearchContact.getText().clear();
            showMessage(this, "Record Modified");
        } else {
            showMessage(this, "Invalid Name");
        }
        c.close();
    }

    private void deleteData() {
        if (editSearchContact.getText().toString().trim().isEmpty()) {
            showMessage(this, "Please enter Name");
            return;
        }

        Cursor c = db.rawQuery("SELECT * FROM Contact WHERE Name = ?", new String[]{editSearchContact.getText().toString()});
        if (c.moveToFirst()) {
            db.execSQL("DELETE FROM Contact WHERE Name = ?", new String[]{editSearchContact.getText().toString()});
            clearFields();
            showMessage(this, "Record Deleted");
        } else {
            showMessage(this, "Invalid Name");
        }
        c.close();
    }

    private void selectAllData() {
        Cursor c = db.rawQuery("SELECT * FROM Contact", null);
        if (c.getCount() == 0) {
            showMessage(this, "No records found");
            return;
        }

        StringBuilder buffer = new StringBuilder();
        while (c.moveToNext()) {
            buffer.append("Name: ").append(c.getString(1)).append("\n");
            buffer.append("Mail: ").append(c.getString(2)).append("\n");
            buffer.append("Message: ").append(c.getString(3)).append("\n\n");
        }

        showMessage(this, buffer.toString());
        c.close();
    }

    private void selectParticularData() {
        if (editSearchContact.getText().toString().trim().isEmpty()) {
            showMessage(this, "Enter Name");
            return;
        }

        Cursor c = db.rawQuery("SELECT * FROM Contact WHERE Name = ?", new String[]{editSearchContact.getText().toString()});
        if (c.moveToFirst()) {
            editName.setText(c.getString(1));
            editEmailAddress.setText(c.getString(2));
            editMessage.setText(c.getString(3));
        } else {
            showMessage(this, "Invalid Name");
        }
        c.close();
    }

    private boolean isAnyFieldEmpty(EditText... fields) {
        for (EditText field : fields) {
            if (field.getText().toString().trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private void clearFields() {
        editName.getText().clear();
        editEmailAddress.getText().clear();
        editMessage.getText().clear();
    }
}
