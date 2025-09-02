package com.example.e2145162_assignment2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.e2145162_assignment2.databinding.ActivityLogBinding;

public class LogActivity extends AppCompatActivity {

    ActivityLogBinding binding;
    DbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLogBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper =new DbHelper(this);

        binding.LogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email=binding.logEmail.getText().toString();
                String password=binding.logPassword.getText().toString();

                if(email.equals("") || password.equals(""))
                    Toast.makeText(LogActivity.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {
                   Boolean checkcredentials = dbHelper.checkEmailPassword(email, password);

                   if(checkcredentials==true){
                       Toast.makeText(LogActivity.this, "Login successfully", Toast.LENGTH_SHORT).show();
                       Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                       startActivity(intent);
                   }else {
                       Toast.makeText(LogActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                   }
                }
            }
        });
        binding.signredirect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(LogActivity.this, SignActivity.class);
                startActivity(intent);
            }
        });

    }
}