package com.example.concesionariomadauto.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.utils.SessionManager;

public class MainActivity extends AppCompatActivity {

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);

        //Mensaje de bienvenida
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnManageCars = findViewById(R.id.btnManageCars);

        if (sessionManager.getUsername() != null) {
            tvWelcome.setText("¡Bienvenido/a, " + sessionManager.getUsername() + "!");
        }

        // Botón para ir a la gestión de coches
        if (btnManageCars != null) {
            btnManageCars.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, CarListActivity.class);
                startActivity(intent);
            });
        }

        // Botón para ir a la gestión de clientes
        Button btnManageClients = findViewById(R.id.btnManageClients);
        btnManageClients.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ClientListActivity.class);
            startActivity(intent);
        });

        // Boton para registrar ventas
        Button btnSellCar = findViewById(R.id.btnSellCar);
        btnSellCar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SellCarListActivity.class);
            startActivity(intent);
        });

        // Boton para consultar ventas
        Button btnListSales = findViewById(R.id.btnListSales);
        btnListSales.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SaleListActivity.class);
            startActivity(intent);
        });

        // Botón para cerrar sesión
        btnLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Toast.makeText(MainActivity.this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}