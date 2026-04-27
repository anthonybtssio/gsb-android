package com.example.gsb_visites.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Visiteur implements Serializable {

    @SerializedName("id")
    private String id;

    @SerializedName("nom")
    private String nom;

    @SerializedName("prenom")
    private String prenom;

    @SerializedName("email")
    private String email;

    // Stocké localement après login, non présent dans l'objet visiteur de la réponse
    private String token;

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
