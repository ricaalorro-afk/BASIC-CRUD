package com.example.crudapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    private EditText nameEt, emailEt, phoneEt, passwordEt;
    private Button saveBtn;
    private DatabaseHelper db;
    private int userId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        db = new DatabaseHelper(this);

        nameEt = findViewById(R.id.nameEt);
        emailEt = findViewById(R.id.emailEt);
        phoneEt = findViewById(R.id.phoneEt);
        passwordEt = findViewById(R.id.passwordEt);
        saveBtn = findViewById(R.id.saveBtn);

        userId = getIntent().getIntExtra("userId", -1);

        if (userId != -1) {
            PersonalInfo user = db.getUserById(userId);
            nameEt.setText(user.getName());
            emailEt.setText(user.getEmail());
            phoneEt.setText(user.getPhone());
            passwordEt.setText(user.getPassword());
        }

        saveBtn.setOnClickListener(v -> {
            String name = nameEt.getText().toString();
            String email = emailEt.getText().toString();
            String phone = phoneEt.getText().toString();
            String password = passwordEt.getText().toString();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                if (userId == -1) {
                    if (password.isEmpty()) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (db.insertUser(name, email, password, phone)) {
                        Toast.makeText(this, "Record added successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Failed to add record", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    if (db.updateUser(userId, name, email, phone)) {
                        Toast.makeText(this, "Record updated successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Failed to update record", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}