package com.example.gsb_visites.data.model;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    @SerializedName("message")
    private String message;

    @SerializedName("token")
    private String token;

    @SerializedName("visiteur")
    private Visiteur visiteur;

    public String getMessage() { return message; }
    public String getToken() { return token; }
    public Visiteur getVisiteur() { return visiteur; }
}
