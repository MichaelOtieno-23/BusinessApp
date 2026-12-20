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
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity2 extends AppCompatActivity {

    EditText email, password;
    Button login, RegisterButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);
        RegisterButton = findViewById(R.id.RegisterButton);

        login.setOnClickListener(v -> {
            String emailStr = email.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (TextUtils.isEmpty(emailStr) || TextUtils.isEmpty(pass)) {
                return;
            }

            FirebaseAuth.getInstance().signInWithEmailAndPassword(emailStr, pass)
                .addOnSuccessListener(authResult -> {
                    String uid = authResult.getUser().getUid();
                    FirebaseFirestore.getInstance().collection("users").document(uid).get()
                        .addOnSuccessListener(doc -> {
                            if (doc.exists()) {
                                String role = doc.getString("role");
                                if ("owner".equals(role)) {
                                    startActivity(new Intent(MainActivity2.this, MainActivity7.class));
                                } else {
                                    startActivity(new Intent(MainActivity2.this, MainActivity3.class));
                                }
                                finish();
                            }
                        });
                })
        });
        RegisterButton.setOnClickListener(v -> startActivity(new Intent(MainActivity2.this, MainActivity.class)));
    }
}