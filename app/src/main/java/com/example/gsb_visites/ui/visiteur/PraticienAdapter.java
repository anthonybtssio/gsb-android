package com.example.gsb_visites.ui.visiteur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gsb_visites.R;
import com.example.gsb_visites.data.model.Praticien;

import java.util.ArrayList;
import java.util.List;

public class PraticienAdapter extends RecyclerView.Adapter<PraticienAdapter.ViewHolder> {

    public interface OnPraticienClickListener {
        void onPraticienClick(Praticien praticien);
    }

    private List<Praticien> praticiens = new ArrayList<>();
    private OnPraticienClickListener clickListener;

    public void setOnClickListener(OnPraticienClickListener listener) {
        this.clickListener = listener;
    }

    public void setPraticiens(List<Praticien> list) {
        praticiens = list != null ? list : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_praticien, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Praticien p = praticiens.get(position);
        holder.tvNomPrenom.setText(p.getNom() + " " + p.getPrenom());

        String adresse = "";
        if (p.getCodePostal() != null) adresse += p.getCodePostal() + " ";
        if (p.getVille() != null) adresse += p.getVille();
        holder.tvVille.setText(adresse.trim());

        holder.tvTel.setText(p.getTel() != null ? p.getTel() : "");

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onPraticienClick(p);
        });
    }

    @Override
    public int getItemCount() {
        return praticiens.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNomPrenom;
        TextView tvVille;
        TextView tvTel;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNomPrenom = itemView.findViewById(R.id.tvNomPrenom);
            tvVille = itemView.findViewById(R.id.tvVille);
            tvTel = itemView.findViewById(R.id.tvTel);
        }
    }
}
