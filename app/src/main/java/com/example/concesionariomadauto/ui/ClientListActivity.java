package com.example.concesionariomadauto.ui;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.concesionariomadauto.R;
import com.example.concesionariomadauto.db.Database;
import android.widget.Button;

public class ClientListActivity extends AppCompatActivity implements ClientAdapter.OnItemClickListener, ClientAdapter.OnDeleteClickListener {

    private RecyclerView recyclerView;
    private ClientAdapter clientAdapter;
    private Database dbHelper;
    private static final int ADD_CLIENT_REQUEST_CODE = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_list);

        Button btnBack = findViewById(R.id.btnBack);
        recyclerView = findViewById(R.id.recyclerViewClients);
        FloatingActionButton fabAddClient = findViewById(R.id.fabAddClient);
        dbHelper = new Database(this);

        btnBack.setOnClickListener(v -> finish());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        clientAdapter = new ClientAdapter(null);
        recyclerView.setAdapter(clientAdapter);

        loadClients();

        clientAdapter.setOnItemClickListener(this);
        clientAdapter.setOnDeleteClickListener(this);

        fabAddClient.setOnClickListener(v -> {
            Intent intent = new Intent(ClientListActivity.this, AddEditClientActivity.class);
            startActivityForResult(intent, ADD_CLIENT_REQUEST_CODE);
        });
    }

    private void loadClients() {
        Cursor cursor = dbHelper.getAllClients();
        clientAdapter.swapCursor(cursor);
    }

    @Override
    public void onItemClick(int id) {
        Intent intent = new Intent(ClientListActivity.this, AddEditClientActivity.class);
        intent.putExtra("EXTRA_CLIENT_ID", id);
        startActivityForResult(intent, ADD_CLIENT_REQUEST_CODE);
    }

    @Override
    public void onDeleteClick(int id) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Cliente")
                .setMessage("¿Estás seguro de que quieres eliminar este cliente?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    dbHelper.deleteClient(id);
                    Toast.makeText(this, "Cliente eliminado", Toast.LENGTH_SHORT).show();
                    loadClients();
                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            loadClients();
        }
    }
}