package com.example.gsb_visites.ui.visiteur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.gsb_visites.R;
import com.example.gsb_visites.databinding.FragmentHomeVisiteurBinding;
import com.example.gsb_visites.viewmodel.PraticienViewModel;
import com.example.gsb_visites.viewmodel.VisiteurViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeVisiteurFragment extends Fragment {

    private FragmentHomeVisiteurBinding binding;
    private VisiteurViewModel visiteurViewModel;
    private PraticienViewModel praticienViewModel;
    private PraticienAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeVisiteurBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        visiteurViewModel = new ViewModelProvider(requireActivity()).get(VisiteurViewModel.class);
        praticienViewModel = new ViewModelProvider(this).get(PraticienViewModel.class);

        adapter = new PraticienAdapter();
        adapter.setOnClickListener(praticien ->
            Navigation.findNavController(requireView()).navigate(
                HomeVisiteurFragmentDirections.actionHomeVisiteurFragmentToPraticienDetailFragment(praticien)
            )
        );
        binding.recyclerViewPraticien.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewPraticien.setAdapter(adapter);

        visiteurViewModel.getVisiteur().observe(getViewLifecycleOwner(), visiteur -> {
            if (visiteur != null) {
                binding.tvBonjour.setText("Bonjour " + visiteur.getPrenom() + " " + visiteur.getNom());
            }
        });

        praticienViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading ->
            binding.progressBarPraticiens.setVisibility(isLoading ? View.VISIBLE : View.GONE)
        );

        praticienViewModel.getPraticiens().observe(getViewLifecycleOwner(), praticiens ->
            adapter.setPraticiens(praticiens)
        );

        praticienViewModel.getErrorMessage().observe(getViewLifecycleOwner(), message ->
            Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show()
        );

        praticienViewModel.chargerPraticiens();

        binding.btnCreerPraticien.setOnClickListener(v ->
            Toast.makeText(getContext(), "Création de praticien à implémenter", Toast.LENGTH_SHORT).show()
        );

        binding.btnPortefeuille.setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_homeVisiteurFragment_to_portefeuilleFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
