package com.example.concesionariomadauto.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.db.Database;
import android.database.Cursor;

public class AddEditCarActivity extends AppCompatActivity {

    private EditText etBrand, etModel, etPrice, etYear;
    private Button btnSave,btnCancel;
    private Database dbHelper;
    private int carId = -1; // -1 significa que es un coche nuevo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_car);

        etBrand = findViewById(R.id.etBrand);
        etModel = findViewById(R.id.etModel);
        etPrice = findViewById(R.id.etPrice);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
        dbHelper = new Database(this);

        // Comprobar si estamos editando
        carId = getIntent().getIntExtra("EXTRA_CAR_ID", -1);
        if (carId != -1) {
            setTitle("Editar Coche");
            loadCarData(); // <-- NUEVO MÉTODO PARA CARGAR DATOS
        } else {
            setTitle("Añadir Coche");
        }

        btnSave.setOnClickListener(v -> saveCar());

        btnCancel.setOnClickListener(v -> {
            finish();
        });
    }

    private void loadCarData() {
        Cursor cursor = dbHelper.getCarById(carId);
        if (cursor != null && cursor.moveToFirst()) {
            etBrand.setText(cursor.getString(cursor.getColumnIndexOrThrow("marca")));
            etModel.setText(cursor.getString(cursor.getColumnIndexOrThrow("modelo")));
            etPrice.setText(String.valueOf(cursor.getDouble(cursor.getColumnIndexOrThrow("precio"))));
            etYear.setText(String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("año"))));
            cursor.close();
        }
    }

    private void saveCar() {
        String brand = etBrand.getText().toString().trim();
        String model = etModel.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String yearStr = etYear.getText().toString().trim();

        if (brand.isEmpty() || model.isEmpty() || priceStr.isEmpty() || yearStr.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceStr);
        int year = Integer.parseInt(yearStr);

        if (carId == -1) {
            // Añadir nuevo coche
            dbHelper.addCar(brand, model, price, year);
            Toast.makeText(this, "Coche añadido", Toast.LENGTH_SHORT).show();
        } else {
            // Actualizar coche existente
            dbHelper.updateCar(carId, brand, model, price, year);
            Toast.makeText(this, "Coche actualizado", Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish(); // Cerrar la activity y volver a la lista
    }
}