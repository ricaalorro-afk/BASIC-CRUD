package com.example.crudapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class UserAdapter extends ArrayAdapter<PersonalInfo> {

    private final Context context;
    private final ArrayList<PersonalInfo> users;

    public UserAdapter(Context context, ArrayList<PersonalInfo> users){
        super(context, 0, users);
        this.context = context;
        this.users = users;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
        if(convertView == null){
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.list_item_personal_info, parent, false);
        }

        // Get user data for this row
        PersonalInfo user = users.get(position);

        // Find views
        TextView nameTv = convertView.findViewById(R.id.nameTv);
        TextView emailTv = convertView.findViewById(R.id.emailTv);
        TextView phoneTv = convertView.findViewById(R.id.phoneTv);
        Button editBtn = convertView.findViewById(R.id.editBtn);
        Button deleteBtn = convertView.findViewById(R.id.deleteBtn);

        // Set data
        nameTv.setText(user.getName());
        emailTv.setText(user.getEmail());
        phoneTv.setText(user.getPhone());

        // Edit button click
        editBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditActivity.class);
            intent.putExtra("userId", user.getId());
            context.startActivity(intent);
        });

        // Delete button click
        deleteBtn.setOnClickListener(v -> {
            try (DatabaseHelper db = new DatabaseHelper(context)) {
                if (db.deleteUser(user.getId())) {
                    Toast.makeText(context, "User deleted", Toast.LENGTH_SHORT).show();
                    users.remove(position);
                    notifyDataSetChanged();
                }
            }
        });

        return convertView;
    }
}