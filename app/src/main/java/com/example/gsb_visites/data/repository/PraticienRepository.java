package com.example.gsb_visites.data.repository;

import com.example.gsb_visites.data.local.TokenManager;
import com.example.gsb_visites.data.model.ApiListResponse;
import com.example.gsb_visites.data.model.Praticien;
import com.example.gsb_visites.data.network.GsbApi;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class PraticienRepository {
    private final GsbApi api;
    private final TokenManager tokenManager;

    @Inject
    public PraticienRepository(GsbApi api, TokenManager tokenManager) {
        this.api = api;
        this.tokenManager = tokenManager;
    }

    public void getPraticiens(PraticienCallback callback) {
        String authHeader = "Bearer " + tokenManager.getToken();

        api.getPraticiens(authHeader).enqueue(new Callback<ApiListResponse<Praticien>>() {
            @Override
            public void onResponse(Call<ApiListResponse<Praticien>> call,
                                   Response<ApiListResponse<Praticien>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    callback.onSuccess(response.body().getData());
                } else {
                    callback.onError("Erreur serveur : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiListResponse<Praticien>> call, Throwable t) {
                callback.onError("Erreur réseau : " + t.getMessage());
            }
        });
    }

    public interface PraticienCallback {
        void onSuccess(List<Praticien> praticiens);
        void onError(String message);
    }
}
