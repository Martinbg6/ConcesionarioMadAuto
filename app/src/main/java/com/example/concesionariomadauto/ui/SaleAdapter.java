package com.example.concesionariomadauto.ui;

import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.concesionariomadauto.R;

public class SaleAdapter extends RecyclerView.Adapter<SaleAdapter.SaleViewHolder> {

    private Cursor cursor;

    public SaleAdapter(Cursor cursor) {
        this.cursor = cursor;
    }

    @NonNull
    @Override
    public SaleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sale, parent, false);
        return new SaleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleViewHolder holder, int position) {
        if (cursor != null && cursor.moveToPosition(position)) {
            String brand = cursor.getString(cursor.getColumnIndexOrThrow("marca"));
            String model = cursor.getString(cursor.getColumnIndexOrThrow("modelo"));
            String clientName = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            String saleDate = cursor.getString(cursor.getColumnIndexOrThrow("fecha"));

            holder.tvSaleCarInfo.setText(brand + " " + model);
            holder.tvSaleClientInfo.setText("Vendido a: " + clientName);
            holder.tvSaleDate.setText("Fecha: " + saleDate);
        }
    }

    @Override
    public int getItemCount() {
        return (cursor != null) ? cursor.getCount() : 0;
    }

    public void swapCursor(Cursor newCursor) {
        if (cursor != null) {
            cursor.close();
        }
        cursor = newCursor;
        if (newCursor != null) {
            notifyDataSetChanged();
        }
    }

    static class SaleViewHolder extends RecyclerView.ViewHolder {
        TextView tvSaleCarInfo, tvSaleClientInfo, tvSaleDate;

        SaleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSaleCarInfo = itemView.findViewById(R.id.tvSaleCarInfo);
            tvSaleClientInfo = itemView.findViewById(R.id.tvSaleClientInfo);
            tvSaleDate = itemView.findViewById(R.id.tvSaleDate);
        }
    }
}