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
import android.widget.Toast;
import android.widget.Button;

public class CarListActivity extends AppCompatActivity implements CarAdapter.OnItemClickListener,
        CarAdapter.OnDeleteClickListener {

    private RecyclerView recyclerView;
    private CarAdapter carAdapter;
    private Database dbHelper;
    private static final int ADD_CAR_REQUEST_CODE = 1;
    private static final int EDIT_CAR_REQUEST_CODE = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_list);

        Button btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.recyclerViewCars);
        FloatingActionButton fabAddCar = findViewById(R.id.fabAddCar);
        dbHelper = new Database(this);

        btnBack.setOnClickListener(v -> finish());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        carAdapter = new CarAdapter(this,null);
        recyclerView.setAdapter(carAdapter);

        loadAllCars();

        carAdapter.setOnItemClickListener(this);
        carAdapter.setOnDeleteClickListener(this);

      /*  carAdapter.setOnItemClickListener(id -> {
            // Al hacer clic en un coche, lo abrimos en modo edición
            Intent intent = new Intent(CarListActivity.this, AddEditCarActivity.class);
            intent.putExtra("EXTRA_CAR_ID", id);
            startActivityForResult(intent, EDIT_CAR_REQUEST_CODE);
        }); */

        fabAddCar.setOnClickListener(v -> {
            // Al hacer clic en el FAB, abrimos la pantalla para añadir
            Intent intent = new Intent(CarListActivity.this, AddEditCarActivity.class);
            startActivityForResult(intent, ADD_CAR_REQUEST_CODE);
        });
    }

    private void loadCars() {
        Cursor cursor = dbHelper.getAllCars();
        carAdapter.swapCursor(cursor);
    }

    private void loadAllCars() {
        Cursor cursor = dbHelper.getAllCarsWithStatus();
        carAdapter.swapCursor(cursor);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            loadAllCars(); // Recargar la lista cuando volvemos de añadir o editar
        }
    }

    @Override
    public void onItemClick(int id) {
        Intent intent = new Intent(CarListActivity.this, AddEditCarActivity.class);
        intent.putExtra("EXTRA_CAR_ID", id);
        startActivityForResult(intent, EDIT_CAR_REQUEST_CODE);
    }

    @Override
    public void onDeleteClick(int id) {
        // Mostrar un diálogo de confirmación antes de eliminar
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Eliminar Coche")
                .setMessage("¿Estás seguro de que quieres eliminar este coche?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    dbHelper.deleteCar(id);
                    Toast.makeText(this, "Coche eliminado", Toast.LENGTH_SHORT).show();
                    loadAllCars(); // Refrescar la lista
                })
                .setNegativeButton("No", null)
                .show();
    }
}