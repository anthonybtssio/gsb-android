package com.example.gsb_visites.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.gsb_visites.data.local.TokenManager;
import com.example.gsb_visites.data.model.AuthResult;
import com.example.gsb_visites.data.model.LoginRequest;
import com.example.gsb_visites.data.model.LoginResponse;
import com.example.gsb_visites.data.model.Visiteur;
import com.example.gsb_visites.data.network.GsbApi;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class VisiteurRepository {
    private final GsbApi api;
    private final TokenManager tokenManager;
    private final MutableLiveData<Visiteur> visiteurLiveData = new MutableLiveData<>(null);

    @Inject
    public VisiteurRepository(GsbApi api, TokenManager tokenManager) {
        this.api = api;
        this.tokenManager = tokenManager;
    }

    public LiveData<Visiteur> getVisiteur() {
        return visiteurLiveData;
    }

    public void login(String email, String password, LoginCallback callback) {
        api.login(new LoginRequest(email, password)).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse body = response.body();
                    tokenManager.saveToken(body.getToken());
                    visiteurLiveData.postValue(body.getVisiteur());
                    callback.onResult(AuthResult.success());
                } else {
                    callback.onResult(AuthResult.failure("Email ou mot de passe incorrect"));
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                callback.onResult(AuthResult.failure("Erreur réseau : " + t.getMessage()));
            }
        });
    }

    public void logout() {
        tokenManager.clearToken();
        visiteurLiveData.setValue(null);
    }

    public boolean isLoggedIn() {
        return tokenManager.hasToken();
    }

    public interface LoginCallback {
        void onResult(AuthResult result);
    }
}
