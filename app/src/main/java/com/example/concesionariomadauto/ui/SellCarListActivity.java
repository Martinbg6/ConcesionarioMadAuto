package com.example.concesionariomadauto.ui;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.db.Database;
import android.widget.Button;
import android.view.View;
import android.widget.TextView;


public class SellCarListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CarAdapter carAdapter;
    private Database dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_list);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Seleccionar Coche para Vender");

        Button btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.recyclerViewCars);

        FloatingActionButton fabAddCar = findViewById(R.id.fabAddCar);
        fabAddCar.setVisibility(View.GONE);

        dbHelper = new Database(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        carAdapter = new CarAdapter(this,null);
        recyclerView.setAdapter(carAdapter);

        loadAvailableCars();


        carAdapter.setOnItemClickListener(id -> {
            Intent intent = new Intent(SellCarListActivity.this, SellCarActivity.class);
            intent.putExtra("EXTRA_CAR_ID", id);
            startActivityForResult(intent, 1);
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadAvailableCars() {
        Cursor cursor = dbHelper.getAvailableCars();
        carAdapter.swapCursor(cursor);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            loadAvailableCars(); // Refrescar la lista al volver
        }
    }
}