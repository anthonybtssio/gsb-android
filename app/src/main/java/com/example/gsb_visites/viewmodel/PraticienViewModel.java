package com.example.gsb_visites.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.gsb_visites.data.model.Praticien;
import com.example.gsb_visites.data.repository.PraticienRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class PraticienViewModel extends ViewModel {
    private final PraticienRepository praticienRepository;

    private final MutableLiveData<List<Praticien>> praticiens = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    @Inject
    public PraticienViewModel(PraticienRepository praticienRepository) {
        this.praticienRepository = praticienRepository;
    }

    public LiveData<List<Praticien>> getPraticiens() { return praticiens; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }
    public LiveData<String> getErrorMessage() { return errorMessage; }

    public void chargerPraticiens() {
        isLoading.setValue(true);
        praticienRepository.getPraticiens(new PraticienRepository.PraticienCallback() {
            @Override
            public void onSuccess(List<Praticien> list) {
                isLoading.postValue(false);
                praticiens.postValue(list);
            }

            @Override
            public void onError(String message) {
                isLoading.postValue(false);
                errorMessage.postValue(message);
            }
        });
    }
}
