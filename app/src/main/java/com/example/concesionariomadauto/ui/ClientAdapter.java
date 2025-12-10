package com.example.concesionariomadauto.ui;

import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.concesionariomadauto.R;

public class ClientAdapter extends RecyclerView.Adapter<ClientAdapter.ClientViewHolder> {

    private Cursor cursor;
    private OnItemClickListener listener;
    private OnDeleteClickListener deleteListener;

    public interface OnItemClickListener {
        void onItemClick(int id);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(int id);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteListener = listener;
    }

    public ClientAdapter(Cursor cursor) {
        this.cursor = cursor;
    }

    @NonNull
    @Override
    public ClientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_client, parent, false);
        return new ClientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClientViewHolder holder, int position) {
        if (cursor != null && cursor.moveToPosition(position)) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow("telefono"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));

            holder.tvClientName.setText(name);
            holder.tvClientDetails.setText(phone + " - " + email);

            final int clientId = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));

            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(clientId);
                }
            });

            holder.btnDeleteClient.setOnClickListener(v -> {
                if (deleteListener != null) {
                    deleteListener.onDeleteClick(clientId);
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

    static class ClientViewHolder extends RecyclerView.ViewHolder {
        TextView tvClientName, tvClientDetails;
        Button btnDeleteClient;

        ClientViewHolder(@NonNull View itemView) {
            super(itemView);
            tvClientName = itemView.findViewById(R.id.tvClientName);
            tvClientDetails = itemView.findViewById(R.id.tvClientDetails);
            btnDeleteClient = itemView.findViewById(R.id.btnDeleteClient);
        }
    }
}