package com.example.businessapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        findViewById(R.id.nairobi).setOnClickListener(v -> startActivity(new Intent(this, MainActivity4.class)));
        findViewById(R.id.kisumu).setOnClickListener(v -> startActivity(new Intent(this, MainActivity5.class)));
        findViewById(R.id.mombasa).setOnClickListener(v -> startActivity(new Intent(this, MainActivity6.class)));

        findViewById(R.id.logout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}