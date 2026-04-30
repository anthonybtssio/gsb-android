package com.example.gsb_visites.ui.portefeuille;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gsb_visites.R;
import com.example.gsb_visites.data.model.Portefeuille;
import com.example.gsb_visites.data.model.Praticien;

import java.util.ArrayList;
import java.util.List;

public class PortefeuilleAdapter extends RecyclerView.Adapter<PortefeuilleAdapter.ViewHolder> {

    public interface OnPraticienClickListener {
        void onPraticienClick(Praticien praticien);
    }

    private List<Portefeuille> items = new ArrayList<>();
    private OnPraticienClickListener clickListener;

    public void setOnClickListener(OnPraticienClickListener listener) {
        this.clickListener = listener;
    }

    public void setItems(List<Portefeuille> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_portefeuille, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Portefeuille entry = items.get(position);
        Praticien p = entry.getPraticien();
        if (p == null) return;

        holder.tvNomPrenom.setText(p.getNom() + " " + p.getPrenom());
        holder.tvVille.setText(p.getCodePostal() + " " + p.getVille());
        holder.tvTel.setText(p.getTel());

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onPraticienClick(p);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNomPrenom, tvVille, tvTel;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNomPrenom = itemView.findViewById(R.id.tvNomPrenom);
            tvVille = itemView.findViewById(R.id.tvVille);
            tvTel = itemView.findViewById(R.id.tvTel);
        }
    }
}
