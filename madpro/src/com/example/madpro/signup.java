 package com.example.madpro;


 import android.app.Activity;
 import android.content.Intent;
 import android.os.Bundle;
 import android.view.View;
 import android.widget.Button;
 import android.widget.EditText;
 import android.widget.TextView;
 import android.widget.Toast;

 public class signup extends Activity {

     EditText name, department, phone, email, password, confirmPassword;
     Button signUpButton;
     TextView loginLink;
     DatabaseHelper dbHelper;

     @Override
     protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
         setContentView(R.layout.activity_signup);

         name = (EditText) findViewById(R.id.name);
         department = (EditText) findViewById(R.id.department);
         phone = (EditText) findViewById(R.id.phone);
         email = (EditText) findViewById(R.id.email);
         password = (EditText) findViewById(R.id.password);
         confirmPassword = (EditText) findViewById(R.id.confirmPassword);
         signUpButton = (Button) findViewById(R.id.signUpButton);
         loginLink = (TextView) findViewById(R.id.loginLink);

         dbHelper = new DatabaseHelper(this);

         signUpButton.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 String fullName = name.getText().toString().trim();
                 String dept = department.getText().toString().trim();
                 String phoneNumber = phone.getText().toString().trim();
                 String userEmail = email.getText().toString().trim();
                 String userPassword = password.getText().toString();
                 String confirmPass = confirmPassword.getText().toString();

                 if (fullName.isEmpty() || dept.isEmpty() || phoneNumber.isEmpty() || userEmail.isEmpty() || userPassword.isEmpty() || confirmPass.isEmpty()) {
                     Toast.makeText(signup.this, "All fields are required!", Toast.LENGTH_SHORT).show();
                     return;
                 }

                 if (!userPassword.equals(confirmPass)) {
                     Toast.makeText(signup.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                     return;
                 }

                 if (dbHelper.insertUser(fullName, userEmail, userPassword, phoneNumber, dept)) {
                     Toast.makeText(signup.this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                     startActivity(new Intent(signup.this, Login.class));
                     finish();
                 } else {
                     Toast.makeText(signup.this, "Email already exists!", Toast.LENGTH_SHORT).show();
                 }
             }
         }); // Redirect to Login
         loginLink.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 startActivity(new Intent(signup.this, Login.class));
                 finish();
             }
         });
     }
 }

