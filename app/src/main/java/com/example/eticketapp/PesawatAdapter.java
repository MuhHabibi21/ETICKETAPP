package com.example.eticketapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PesawatAdapter extends RecyclerView.Adapter<PesawatAdapter.ViewHolder> {

    private List<PesawatModel> pesawatList;
    private OnItemClickListener listener;

    public PesawatAdapter(List<PesawatModel> pesawatList, OnItemClickListener listener) {
        this.pesawatList = pesawatList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pesawat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PesawatModel p = pesawatList.get(position);
        holder.tvMaskapai.setText(p.getMaskapai());
        holder.tvRute.setText(p.getAsal() + " - " + p.getTujuan());
        holder.tvHarga.setText("Rp " + p.getHarga());

        holder.btnView.setOnClickListener(v -> listener.onViewClick(position));
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(position));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(position));
        holder.btnBook.setOnClickListener(v -> listener.onBookClick(position));
    }

    @Override
    public int getItemCount() {
        return pesawatList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMaskapai, tvRute, tvHarga;
        Button btnView, btnEdit, btnDelete, btnBook;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMaskapai = itemView.findViewById(R.id.tvMaskapai);
            tvRute = itemView.findViewById(R.id.tvRute);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            btnView = itemView.findViewById(R.id.btnView);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnBook = itemView.findViewById(R.id.btnBook);
        }
    }
}
