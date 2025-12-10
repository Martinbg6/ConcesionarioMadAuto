package com.example.concesionariomadauto.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SimpleCursorAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.db.Database;

public class SellCarActivity extends AppCompatActivity {

    private TextView tvCarInfo, tvCarPrice;
    private Spinner spinnerClients;
    private Button btnConfirmSale;
    private Database dbHelper;
    private int carId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sell_car);

        tvCarInfo = findViewById(R.id.tvCarInfo);
        tvCarPrice = findViewById(R.id.tvCarPrice);
        spinnerClients = findViewById(R.id.spinnerClients);
        btnConfirmSale = findViewById(R.id.btnConfirmSale);
        dbHelper = new Database(this);

        // Obtener el ID del coche
        carId = getIntent().getIntExtra("EXTRA_CAR_ID", -1);
        if (carId == -1) {
            Toast.makeText(this, "Error: coche no especificado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadCarDetails();
        loadClientsIntoSpinner();

        btnConfirmSale.setOnClickListener(v -> confirmSale());
    }

    private void loadCarDetails() {
        Cursor cursor = dbHelper.getCarById(carId);
        if (cursor != null && cursor.moveToFirst()) {
            String brand = cursor.getString(cursor.getColumnIndexOrThrow("marca"));
            String model = cursor.getString(cursor.getColumnIndexOrThrow("modelo"));
            int year = cursor.getInt(cursor.getColumnIndexOrThrow("año"));
            double price = cursor.getDouble(cursor.getColumnIndexOrThrow("precio"));

            tvCarInfo.setText(brand + " " + model + " (" + year + ")");
            tvCarPrice.setText("Precio: €" + String.format("%.2f", price));
            cursor.close();
        }
    }

    private void loadClientsIntoSpinner() {
        Cursor clientCursor = dbHelper.getAllClients();
        String[] fromColumns = {"nombre"};
        int[] toViews = {android.R.id.text1};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                android.R.layout.simple_spinner_item,
                clientCursor,
                fromColumns,
                toViews,
                0
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerClients.setAdapter(adapter);
    }

    private void confirmSale() {
        Cursor selectedClientCursor = (Cursor) spinnerClients.getSelectedItem();
        if (selectedClientCursor == null) {
            Toast.makeText(this, "Por favor, selecciona un cliente", Toast.LENGTH_SHORT).show();
            return;
        }

        int clientId = selectedClientCursor.getInt(selectedClientCursor.getColumnIndexOrThrow("_id"));

        long result = dbHelper.addSale(carId, clientId);

        if (result != -1) {
            Toast.makeText(this, "Venta registrada con éxito", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK); // Indicamos que la lista de coches debe actualizarse
        } else {
            Toast.makeText(this, "Error al registrar la venta", Toast.LENGTH_SHORT).show();
        }

        finish(); // Cerramos la actividad y volvemos a la lista
    }
}