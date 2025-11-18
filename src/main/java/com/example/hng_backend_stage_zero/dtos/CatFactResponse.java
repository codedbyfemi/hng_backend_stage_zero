package com.example.hng_backend_stage_zero.dtos;

// For parsing the cat fact API response
public class CatFactResponse {
    private String fact;
    private int length;

    public String getFact() { return fact; }
    public void setFact(String fact) { this.fact = fact; }

    public int getLength() { return length; }
    public void setLength(int length) { this.length = length; }
}
