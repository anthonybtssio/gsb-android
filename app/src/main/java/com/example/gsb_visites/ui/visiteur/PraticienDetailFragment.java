package com.example.gsb_visites.ui.visiteur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gsb_visites.data.model.Praticien;
import com.example.gsb_visites.databinding.FragmentPraticienDetailBinding;

public class PraticienDetailFragment extends Fragment {

    private FragmentPraticienDetailBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentPraticienDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        PraticienDetailFragmentArgs args = PraticienDetailFragmentArgs.fromBundle(getArguments());
        Praticien p = args.getPraticien();

        binding.tvDetailNomPrenom.setText(p.getNom() + " " + p.getPrenom());

        binding.tvDetailRue.setText(p.getRue() != null ? p.getRue() : "—");

        String cpVille = "";
        if (p.getCodePostal() != null) cpVille += p.getCodePostal() + " ";
        if (p.getVille() != null) cpVille += p.getVille();
        binding.tvDetailCpVille.setText(cpVille.trim().isEmpty() ? "—" : cpVille.trim());

        binding.tvDetailTel.setText(p.getTel() != null ? p.getTel() : "—");
        binding.tvDetailEmail.setText(p.getEmail() != null ? p.getEmail() : "—");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
