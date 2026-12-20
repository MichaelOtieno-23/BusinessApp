package com.example.businessapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.Date;

public class MainActivity6 extends AppCompatActivity {

    String branchId = "Mombasa", branchName = "Mombasa Branch", userName;
    CheckBox drinkA, drinkB, drinkC;
    EditText quantityA, quantityB, quantityC, totalPriceDisplay;
    double totalAmount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);

        drinkA = findViewById(R.id.drinkA);
        drinkB = findViewById(R.id.drinkB);
        drinkC = findViewById(R.id.drinkC);
        
        quantityA = findViewById(R.id.quantityA);
        quantityB = findViewById(R.id.quantityB);
        quantityC = findViewById(R.id.quantityC);
        
        totalPriceDisplay = findViewById(R.id.totalPrice);

        setupListeners();

        String uid = FirebaseAuth.getInstance().getUid();
        FirebaseFirestore.getInstance().collection("users").document(uid).get()
            .addOnSuccessListener(doc -> userName = doc.getString("name"));

        findViewById(R.id.buy).setOnClickListener(v -> buy());
    }

    private void setupListeners() {
        drinkA.setOnCheckedChangeListener((v, checked) -> quantityA.setEnabled(checked));
        drinkB.setOnCheckedChangeListener((v, checked) -> quantityB.setEnabled(checked));
        drinkC.setOnCheckedChangeListener((v, checked) -> quantityC.setEnabled(checked));
    }

    private void calculate() {
        totalAmount = 0;
        if (drinkA.isChecked()) totalAmount += getVal(quantityA) * 100;
        if (drinkB.isChecked()) totalAmount += getVal(quantityB) * 150;
        if (drinkC.isChecked()) totalAmount += getVal(quantityC) * 200;
        totalPriceDisplay.setText(String.valueOf(totalAmount));
    }

    private int getVal(EditText et) {
        try { return Integer.parseInt(et.getText().toString()); } catch (Exception e) { return 0; }
    }

    private void buy() {
        calculate();
        if (totalAmount <= 0) {
            return;
        }

        StringBuilder details = new StringBuilder();
        if (drinkA.isChecked()) details.append("Drink A (").append(getVal(quantityA)).append(") ");
        if (drinkB.isChecked()) details.append("Drink B (").append(getVal(quantityB)).append(") ");
        if (drinkC.isChecked()) details.append("Drink C (").append(getVal(quantityC)).append(") ");

        Sale sale = new Sale(FirebaseAuth.getInstance().getUid(), userName, branchId, branchName, details.toString(), details.toString(), 1, totalAmount, new Date());
        FirebaseFirestore.getInstance().collection("sales").add(sale)
            .addOnSuccessListener(doc -> {
                finish();
            });
    }
}