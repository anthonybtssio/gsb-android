package com.example.gsb_visites.data.network;

import com.example.gsb_visites.data.model.ApiListResponse;
import com.example.gsb_visites.data.model.LoginRequest;
import com.example.gsb_visites.data.model.LoginResponse;
import com.example.gsb_visites.data.model.Portefeuille;
import com.example.gsb_visites.data.model.Praticien;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface GsbApi {

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("praticiens")
    Call<ApiListResponse<Praticien>> getPraticiens(@Header("Authorization") String token);

    @GET("portefeuille/visiteur/{visiteurId}")
    Call<ApiListResponse<Portefeuille>> getPortefeuille(@Header("Authorization") String token,
                                                        @Path("visiteurId") String visiteurId);

}
