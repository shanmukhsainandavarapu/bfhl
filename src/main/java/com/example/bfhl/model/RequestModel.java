package com.example.bfhl.model;

import java.util.List;

public class RequestModel {
    private List<String> data;   // incoming array of strings

    // Getter
    public List<String> getData() {
        return data;
    }

    // Setter
    public void setData(List<String> data) {
        this.data = data;
    }
}
