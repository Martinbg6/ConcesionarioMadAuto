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

public class AddEditClientActivity extends AppCompatActivity {

    private EditText etName, etPhone, etEmail;
    private Button btnSave, btnCancel;
    private Database dbHelper;
    private int clientId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_client);

        etName = findViewById(R.id.etClientName);
        etPhone = findViewById(R.id.etClientPhone);
        etEmail = findViewById(R.id.etClientEmail);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        dbHelper = new Database(this);

        clientId = getIntent().getIntExtra("EXTRA_CLIENT_ID", -1);
        if (clientId != -1) {
            setTitle("Editar Cliente");
            loadClientData();
        } else {
            setTitle("Añadir Cliente");
        }

        btnSave.setOnClickListener(v -> saveClient());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadClientData() {
        Cursor cursor = dbHelper.getClientById(clientId);
        if (cursor != null && cursor.moveToFirst()) {
            etName.setText(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
            etPhone.setText(cursor.getString(cursor.getColumnIndexOrThrow("telefono")));
            etEmail.setText(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            cursor.close();
        }
    }

    private void saveClient() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (clientId == -1) {
            dbHelper.addClient(name, phone, email);
            Toast.makeText(this, "Cliente creado", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.updateClient(clientId, name, phone, email);
            Toast.makeText(this, "Cliente editado", Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish();
    }
}