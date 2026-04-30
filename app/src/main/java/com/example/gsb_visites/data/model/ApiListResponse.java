package com.example.gsb_visites.data.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ApiListResponse<T> {

    @SerializedName("success")
    private boolean success;

    @SerializedName("count")
    private int count;

    @SerializedName("data")
    private List<T> data;

    public boolean isSuccess() { return success; }
    public int getCount() { return count; }
    public List<T> getData() { return data; }
}
