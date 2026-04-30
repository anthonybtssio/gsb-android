package com.example.gsb_visites.ui.portefeuille;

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

import com.example.gsb_visites.data.model.Visiteur;
import com.example.gsb_visites.databinding.FragmentPortefeuilleBinding;
import com.example.gsb_visites.viewmodel.PortefeuilleViewModel;
import com.example.gsb_visites.viewmodel.VisiteurViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PortefeuilleFragment extends Fragment {

    private FragmentPortefeuilleBinding binding;
    private PortefeuilleViewModel portefeuilleViewModel;
    private PortefeuilleAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentPortefeuilleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        portefeuilleViewModel = new ViewModelProvider(this).get(PortefeuilleViewModel.class);
        VisiteurViewModel visiteurViewModel = new ViewModelProvider(requireActivity()).get(VisiteurViewModel.class);

        adapter = new PortefeuilleAdapter();
        adapter.setOnClickListener(praticien ->
            Navigation.findNavController(requireView()).navigate(
                PortefeuilleFragmentDirections.actionPortefeuilleFragmentToPraticienDetailFragment(praticien)
            )
        );
        binding.recyclerViewPortefeuille.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewPortefeuille.setAdapter(adapter);

        portefeuilleViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading ->
            binding.progressBarPortefeuille.setVisibility(isLoading ? View.VISIBLE : View.GONE)
        );

        portefeuilleViewModel.getPortefeuille().observe(getViewLifecycleOwner(), items ->
            adapter.setItems(items)
        );

        portefeuilleViewModel.getErrorMessage().observe(getViewLifecycleOwner(), message ->
            Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show()
        );

        Visiteur visiteur = visiteurViewModel.getVisiteur().getValue();
        if (visiteur != null && visiteur.getId() != null) {
            portefeuilleViewModel.chargerPortefeuille(visiteur.getId());
        } else {
            visiteurViewModel.getVisiteur().observe(getViewLifecycleOwner(), v -> {
                if (v != null && v.getId() != null) {
                    portefeuilleViewModel.chargerPortefeuille(v.getId());
                }
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
