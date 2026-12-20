package com.example.businessapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity7 extends AppCompatActivity {

   RecyclerView allSales;
   EditText totalRevenue;
   List<Sale> salesList = new ArrayList<>();
   SalesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);

        allSales = findViewById(R.id.allSales);
        totalRevenue = findViewById(R.id.totalRevenue);
        allSales.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SalesAdapter(salesList);
        allSales.setAdapter(adapter);

        FirebaseFirestore.getInstance().collection("sales")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener((value, error) -> {
                if (value != null) {
                    salesList.clear();
                    double total = 0;
                    for (QueryDocumentSnapshot doc : value) {
                        Sale s = doc.toObject(Sale.class);
                        salesList.add(s);
                        total += s.totalPrice;
                    }
                    totalRevenue.setText(String.valueOf(total));
                    adapter.notifyDataSetChanged();
                }
            });

        findViewById(R.id.logout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    private class SalesAdapter extends RecyclerView.Adapter<SalesAdapter.VH> {
        private List<Sale> data;
        private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy HH:mm", Locale.getDefault());
        SalesAdapter(List<Sale> data) { this.data = data; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup p, int t) {
            return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_sale, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int p) {
            Sale s = data.get(p);
            h.header.setText("Branch: " + s.branchId + " | " + s.drinkName);
            h.details.setText("User: " + s.userName + " | Qty: " + s.quantity + " | Ksh " + s.totalPrice);
            h.date.setText(s.timestamp != null ? sdf.format(s.timestamp) : "");
        }

        @Override
        public int getItemCount() { return data.size(); }

        class VH extends RecyclerView.ViewHolder {
            TextView header, details, date;
            VH(View v) {
                super(v);
                header = v.findViewById(R.id.saleHeader);
                details = v.findViewById(R.id.saleDetails);
                date = v.findViewById(R.id.saleDate);
            }
        }
    }
}
