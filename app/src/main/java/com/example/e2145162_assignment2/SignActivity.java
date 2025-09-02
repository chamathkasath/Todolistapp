package com.example.e2145162_assignment2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.e2145162_assignment2.databinding.ActivitySignBinding;

public class SignActivity extends AppCompatActivity {

    ActivitySignBinding binding;
    DbHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper=new DbHelper(this);
        binding.signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email=binding.signupEmail.getText().toString();
                String password=binding.signupPassword.getText().toString();
                String confirmPassword=binding.signupConfirm.getText().toString();

                if (email.equals("") || password.equals("") || confirmPassword.equals(""))
                    Toast.makeText(SignActivity.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {
                    if (password.equals(confirmPassword)){
                        Boolean checkUserEmail = dbHelper.checkEmail(email);

                        if(checkUserEmail == false){
                            Boolean insert = dbHelper.insertData(email,password);

                            if (insert == true){
                                Toast.makeText(SignActivity.this, "Signup Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent=new Intent(getApplicationContext(), LogActivity.class);
                                startActivity(intent);
                            }else {
                                Toast.makeText(SignActivity.this, "Signup Failed", Toast.LENGTH_SHORT).show();
                            }
                        }else {
                            Toast.makeText(SignActivity.this, "User already exists,Please Login", Toast.LENGTH_SHORT).show();
                        }
                    }else {
                        Toast.makeText(SignActivity.this, "Invalid password", Toast.LENGTH_SHORT).show();
                    }
                }

            }
        });
        binding.loginredirect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),LogActivity.class);
            }
        });
    }
}