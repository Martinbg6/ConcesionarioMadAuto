package com.example.concesionariomadauto.ui;

import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.concesionariomadauto.R;
import android.widget.Button;
import android.content.Context;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    private Cursor cursor;
    private OnItemClickListener listener;
    private OnDeleteClickListener deleteListener;
    private Context context;

    public interface OnItemClickListener {
        void onItemClick(int id);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(int id);
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteListener = listener;
    }

    public CarAdapter(Context context,Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        if (cursor != null && cursor.moveToPosition(position)) {
            String brand = cursor.getString(cursor.getColumnIndexOrThrow("marca"));
            String model = cursor.getString(cursor.getColumnIndexOrThrow("modelo"));
            double price = cursor.getDouble(cursor.getColumnIndexOrThrow("precio"));
            int year = cursor.getInt(cursor.getColumnIndexOrThrow("año"));
            String status = cursor.getString(cursor.getColumnIndexOrThrow("estado"));

            holder.tvCarInfo.setText(brand + " " + model);
            holder.tvCarDetails.setText(year + " - €" + String.format("%.2f", price));


            if ("Vendido".equals(status)) {
                holder.tvCarStatus.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
                holder.btnDelete.setEnabled(false);
                holder.btnDelete.setText("Vendido");
            } else {
                holder.tvCarStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
                holder.btnDelete.setEnabled(true);
                holder.btnDelete.setText("Eliminar");
            }

            final int carId = cursor.getInt(cursor.getColumnIndexOrThrow("coche_id"));
            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(carId);
                }
            });

            holder.btnDelete.setOnClickListener(v -> {
                if (deleteListener != null) {
                    deleteListener.onDeleteClick(carId);
                }
            });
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

    static class CarViewHolder extends RecyclerView.ViewHolder {
        TextView tvCarInfo, tvCarDetails,tvCarStatus;
        Button btnDelete;

        CarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCarInfo = itemView.findViewById(R.id.tvCarInfo);
            tvCarDetails = itemView.findViewById(R.id.tvCarDetails);
            tvCarStatus = itemView.findViewById(R.id.tvCarStatus);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}