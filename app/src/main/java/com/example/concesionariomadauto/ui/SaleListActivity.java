package com.example.concesionariomadauto.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.db.Database;

public class SaleListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SaleAdapter saleAdapter;
    private Database dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sale_list);

        TextView tvTitle = findViewById(R.id.tvTitle);
        Button btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.recyclerViewSales);
        dbHelper = new Database(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        saleAdapter = new SaleAdapter(null);
        recyclerView.setAdapter(saleAdapter);

        loadSales();

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadSales() {
        Cursor cursor = dbHelper.getAllSales();
        saleAdapter.swapCursor(cursor);
    }
}