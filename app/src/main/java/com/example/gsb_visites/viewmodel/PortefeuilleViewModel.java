package com.example.gsb_visites.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.gsb_visites.data.model.Portefeuille;
import com.example.gsb_visites.data.repository.PortefeuilleRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class PortefeuilleViewModel extends ViewModel {
    private final PortefeuilleRepository portefeuilleRepository;

    private final MutableLiveData<List<Portefeuille>> portefeuille = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    @Inject
    public PortefeuilleViewModel(PortefeuilleRepository portefeuilleRepository) {
        this.portefeuilleRepository = portefeuilleRepository;
    }

    public LiveData<List<Portefeuille>> getPortefeuille() { return portefeuille; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }
    public LiveData<String> getErrorMessage() { return errorMessage; }

    public void chargerPortefeuille(String visiteurId) {
        isLoading.setValue(true);
        portefeuilleRepository.getPortefeuille(visiteurId, new PortefeuilleRepository.PortefeuilleCallback() {
            @Override
            public void onSuccess(List<Portefeuille> list) {
                isLoading.postValue(false);
                portefeuille.postValue(list);
            }

            @Override
            public void onError(String message) {
                isLoading.postValue(false);
                errorMessage.postValue(message);
            }
        });
    }
}
