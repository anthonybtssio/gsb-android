package com.example.gsb_visites.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.gsb_visites.data.model.AuthResult;
import com.example.gsb_visites.data.model.Visiteur;
import com.example.gsb_visites.data.repository.VisiteurRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class VisiteurViewModel extends ViewModel {
    private final VisiteurRepository visiteurRepository;

    private final MutableLiveData<AuthResult> loginResult = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);

    @Inject
    public VisiteurViewModel(VisiteurRepository visiteurRepository) {
        this.visiteurRepository = visiteurRepository;
    }

    public LiveData<AuthResult> getLoginResult() { return loginResult; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }

    public void login(String email, String password) {
        isLoading.setValue(true);
        visiteurRepository.login(email, password, result -> {
            isLoading.postValue(false);
            loginResult.postValue(result);
        });
    }

    public LiveData<Visiteur> getVisiteur() {
        return visiteurRepository.getVisiteur();
    }

    public void logout() {
        visiteurRepository.logout();
    }
}
