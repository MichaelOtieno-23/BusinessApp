package com.example.businessapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {

   EditText name, email, phone, password, confirmPassword;
   Button register, LoginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            checkUserRoleAndRedirect(currentUser.getUid());
        }

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        register = findViewById(R.id.register);
        LoginButton = findViewById(R.id.LoginButton);

        register.setOnClickListener(v -> registerUser());
        LoginButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MainActivity2.class)));
    }

    private void checkUserRoleAndRedirect(String uid) {
        FirebaseFirestore.getInstance().collection("users").document(uid).get()
            .addOnSuccessListener(doc -> {
                if (doc.exists()) {
                    String role = doc.getString("role");
                    if ("owner".equals(role)) {
                        startActivity(new Intent(MainActivity.this, MainActivity7.class));
                    } else {
                        startActivity(new Intent(MainActivity.this, MainActivity3.class));
                    }
                    finish();
                }
            });
    }

    private void registerUser() {
        String nameStr = name.getText().toString().trim();
        String emailStr = email.getText().toString().trim();
        String phoneStr = phone.getText().toString().trim();
        String pass = password.getText().toString().trim();

        if (TextUtils.isEmpty(nameStr) || TextUtils.isEmpty(emailStr) || TextUtils.isEmpty(pass)) {
            return;
        }

        // Step 1: Create the user in Firebase Authentication
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(emailStr, pass)
            .addOnSuccessListener(authResult -> {
                // Step 2: Get the new user's ID
                String uid = authResult.getUser().getUid();

                // Step 3: Create a user object with the entered data
                User user = new User(nameStr, emailStr, phoneStr, "customer");

                // Step 4: Save the user data in Firestore
                FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(uid)
                    .set(user);

                // Step 5: Move to the next screen
                startActivity(new Intent(MainActivity.this, MainActivity3.class));
                finish();
            });
    }
}