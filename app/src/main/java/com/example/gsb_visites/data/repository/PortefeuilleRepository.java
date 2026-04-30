package com.example.gsb_visites.data.repository;

import com.example.gsb_visites.data.local.TokenManager;
import com.example.gsb_visites.data.model.ApiListResponse;
import com.example.gsb_visites.data.model.Portefeuille;
import com.example.gsb_visites.data.network.GsbApi;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class PortefeuilleRepository {
    private final GsbApi api;
    private final TokenManager tokenManager;

    @Inject
    public PortefeuilleRepository(GsbApi api, TokenManager tokenManager) {
        this.api = api;
        this.tokenManager = tokenManager;
    }

    public void getPortefeuille(String visiteurId, PortefeuilleCallback callback) {
        String authHeader = "Bearer " + tokenManager.getToken();

        api.getPortefeuille(authHeader, visiteurId).enqueue(new Callback<ApiListResponse<Portefeuille>>() {
            @Override
            public void onResponse(Call<ApiListResponse<Portefeuille>> call,
                                   Response<ApiListResponse<Portefeuille>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    callback.onSuccess(response.body().getData());
                } else {
                    callback.onError("Erreur serveur : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiListResponse<Portefeuille>> call, Throwable t) {
                callback.onError("Erreur réseau : " + t.getMessage());
            }
        });
    }

    public interface PortefeuilleCallback {
        void onSuccess(List<Portefeuille> portefeuille);
        void onError(String message);
    }
}
