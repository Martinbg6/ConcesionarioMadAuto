package com.example.concesionariomadauto.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.concesionariomadauto.model.Usuario;

public class Database extends SQLiteOpenHelper {

    // Nombre y versión de la base de datos
    private static final String DATABASE_NAME = "Concesionariomadauto.db";
    private static final int DATABASE_VERSION = 1;

    // Nombre de la tabla y columnas
    private static final String TABLA_USUARIO = "usuario";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE = "nombre";
    private static final String COLUMN_PASSWORD = "password";

    private static final String TABLA_COCHE = "coche";
    private static final String COLUMN_COCHE_ID = "coche_id";
    private static final String COLUMN_MARCA = "marca";
    private static final String COLUMN_MODELO = "modelo";
    private static final String COLUMN_PRECIO = "precio";
    private static final String COLUMN_AÑO = "año";
    private static final String COLUMN_ESTADO = "estado";

    private static final String TABLA_CLIENTE = "cliente";
    private static final String COLUMN_CLIENTE_ID = "cliente_id";
    private static final String COLUMN_CLIENTE_NOMBRE = "nombre";
    private static final String COLUMN_CLIENTE_TELEFONO = "telefono";
    private static final String COLUMN_CLIENTE_EMAIL = "email";

    private static final String TABLA_VENTA = "venta";
    private static final String COLUMN_VENTA_ID = "venta_id";
    private static final String COLUMN_VENTA_COCHE_ID = "coche_id";
    private static final String COLUMN_VENTA_CLIENTE_ID = "cliente_id";
    private static final String COLUMN_VENTA_FECHA = "fecha";


    // Query SQL para crear la tabla Usuario
    private static final String CREATE_TABLE_USUARIO = "CREATE TABLE " + TABLA_USUARIO + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NOMBRE + " TEXT UNIQUE,"
            + COLUMN_PASSWORD + " TEXT"
            + ")";

    public Database(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Se ejecuta cuando la base de datos se crea por primera vez
        db.execSQL(CREATE_TABLE_USUARIO);

        String CREATE_TABLE_CARS = "CREATE TABLE " + TABLA_COCHE + "("
                + COLUMN_COCHE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_MARCA + " TEXT,"
                + COLUMN_MODELO + " TEXT,"
                + COLUMN_PRECIO + " REAL,"
                + COLUMN_AÑO + " INTEGER, "
                + COLUMN_ESTADO + " TEXT "
                + ")";
        db.execSQL(CREATE_TABLE_CARS);

        String CREATE_TABLE_CLIENTS = "CREATE TABLE " + TABLA_CLIENTE + "("
                + COLUMN_CLIENTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_CLIENTE_NOMBRE + " TEXT,"
                + COLUMN_CLIENTE_TELEFONO + " TEXT,"
                + COLUMN_CLIENTE_EMAIL + " TEXT"
                + ")";
        db.execSQL(CREATE_TABLE_CLIENTS);

        String CREATE_TABLE_SALES = "CREATE TABLE " + TABLA_VENTA + "("
                + COLUMN_VENTA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_VENTA_COCHE_ID + " INTEGER,"
                + COLUMN_VENTA_CLIENTE_ID + " INTEGER,"
                + COLUMN_VENTA_FECHA + " DATETIME DEFAULT CURRENT_TIMESTAMP"
                + ")";
        db.execSQL(CREATE_TABLE_SALES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se ejecuta cuando la versión de la BD cambia. Aquí simplemente borramos y creamos de nuevo.
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_USUARIO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_COCHE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CLIENTE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_VENTA);
        onCreate(db);
    }

    // Método para crear un nuevo usuario
    public long addUser(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, usuario.getNombre());
        values.put(COLUMN_PASSWORD, usuario.getPassword());

        // Se crea el primer Usuario
        long id = db.insert(TABLA_USUARIO, null, values);
        db.close();
        return id;
    }

    // Método para validar el inicio de sesión
    public boolean checkUser(String nombre, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_NOMBRE + " = ?" + " AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {nombre, password};

        Cursor cursor = db.query(TABLA_USUARIO, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();

        // Si count > 0, el usuario existe y la contraseña es correcta
        return count > 0;
    }

    public long addCar(String brand, String model, double price, int year) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MARCA, brand);
        values.put(COLUMN_MODELO, model);
        values.put(COLUMN_PRECIO, price);
        values.put(COLUMN_AÑO, year);
        values.put(COLUMN_ESTADO, "Disponible");

        long id = db.insert(TABLA_COCHE, null, values);
        db.close();
        return id;
    }

    public Cursor getAllCars() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLA_COCHE, null, null, null, null, null, COLUMN_MARCA + " ASC");
    }

    public Cursor getCarById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLA_COCHE, null, COLUMN_COCHE_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
    }

    public int updateCar(int id, String brand, String model, double price, int year) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MARCA, brand);
        values.put(COLUMN_MODELO, model);
        values.put(COLUMN_PRECIO, price);
        values.put(COLUMN_AÑO, year);

        return db.update(TABLA_COCHE, values, COLUMN_COCHE_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public void deleteCar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_COCHE, COLUMN_COCHE_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }
    public long addClient(String name, String phone, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLIENTE_NOMBRE, name);
        values.put(COLUMN_CLIENTE_TELEFONO, phone);
        values.put(COLUMN_CLIENTE_EMAIL, email);

        long id = db.insert(TABLA_CLIENTE, null, values);
        db.close();
        return id;
    }

    // Obtener todos los clientes
    public Cursor getAllClients() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_CLIENTE_ID + " AS _id, " +
                COLUMN_CLIENTE_NOMBRE + ", " +
                COLUMN_CLIENTE_TELEFONO + ", " +
                COLUMN_CLIENTE_EMAIL +
                " FROM " + TABLA_CLIENTE +
                " ORDER BY " + COLUMN_CLIENTE_NOMBRE + " ASC";

        return db.rawQuery(query, null);
    }

    // Obtener un cliente por su ID
    public Cursor getClientById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLA_CLIENTE, null, COLUMN_CLIENTE_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
    }

    // Editar un cliente existente
    public int updateClient(int id, String name, String phone, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLIENTE_NOMBRE, name);
        values.put(COLUMN_CLIENTE_TELEFONO, phone);
        values.put(COLUMN_CLIENTE_EMAIL, email);

        return db.update(TABLA_CLIENTE, values, COLUMN_CLIENTE_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // Eliminar un cliente
    public void deleteClient(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_CLIENTE, COLUMN_CLIENTE_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Obtener solo los coches disponibles para la venta
    public Cursor getAvailableCars() {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_ESTADO + " = ?";
        String[] selectionArgs = {"Disponible"};
        return db.query(TABLA_COCHE, null, selection, selectionArgs, null, null, COLUMN_MARCA + " ASC");
    }

    // Registrar una nueva venta
    public long addSale(int carId, int clientId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_COCHE_ID, carId);
        values.put(COLUMN_VENTA_CLIENTE_ID, clientId);

        long saleId = db.insert(TABLA_VENTA, null, values);

        if (saleId != -1) {
            // Si la venta se registró, actualizamos el estado del coche
            updateCarStatus(carId, "Vendido");
        }

        db.close();
        return saleId;
    }

    // Método auxiliar para actualizar el estado del coche
    private int updateCarStatus(int carId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ESTADO, newStatus);

        return db.update(TABLA_COCHE, values, COLUMN_COCHE_ID + " = ?", new String[]{String.valueOf(carId)});
    }

    // Obtener TODOS los coches (disponibles y vendidos)
    public Cursor getAllCarsWithStatus() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLA_COCHE, null, null, null, null, null, COLUMN_MARCA + " ASC");
    }

    public Cursor getAllSales() {
        SQLiteDatabase db = this.getReadableDatabase();

        // Esta consulta une las tres tablas para consultar las ventas
        String query = "SELECT " +
                TABLA_VENTA + "." + COLUMN_VENTA_ID + " AS _id, " +
                TABLA_COCHE + "." + COLUMN_MARCA + ", " +
                TABLA_COCHE + "." + COLUMN_MODELO + ", " +
                TABLA_CLIENTE + "." + COLUMN_CLIENTE_NOMBRE + ", " +
                TABLA_VENTA + "." + COLUMN_VENTA_FECHA +
                " FROM " + TABLA_VENTA +
                " INNER JOIN " + TABLA_COCHE + " ON " + TABLA_VENTA + "." + COLUMN_VENTA_COCHE_ID + " = " + TABLA_COCHE + "." + COLUMN_COCHE_ID +
                " INNER JOIN " + TABLA_CLIENTE + " ON " + TABLA_VENTA + "." + COLUMN_VENTA_CLIENTE_ID + " = " + TABLA_CLIENTE + "." + COLUMN_CLIENTE_ID +
                " ORDER BY " + TABLA_VENTA + "." + COLUMN_VENTA_FECHA + " DESC";

        return db.rawQuery(query, null);
    }

}