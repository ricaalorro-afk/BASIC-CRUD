package com.example.crudapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    ListView userListView;
    Button logoutBtn;
    FloatingActionButton addFab;
    DatabaseHelper db;
    ArrayList<PersonalInfo> userList;
    UserAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        db = new DatabaseHelper(this);

        userListView = findViewById(R.id.userListView);
        logoutBtn = findViewById(R.id.logoutBtn);
        addFab = findViewById(R.id.addFab);

        userList = db.getAllUsers();

        adapter = new UserAdapter(this, userList);
        userListView.setAdapter(adapter);

        logoutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        addFab.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AddEditActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        userList.clear();
        userList.addAll(db.getAllUsers());
        adapter.notifyDataSetChanged();
    }
}