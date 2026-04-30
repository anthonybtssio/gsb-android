package com.example.gsb_visites.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Portefeuille implements Serializable {

    @SerializedName("_id")
    private String id;

    @SerializedName("praticien")
    private Praticien praticien;

    @SerializedName("visiteurId")
    private String visiteurId;

    public String getId() { return id; }
    public Praticien getPraticien() { return praticien; }
    public String getVisiteurId() { return visiteurId; }
}
