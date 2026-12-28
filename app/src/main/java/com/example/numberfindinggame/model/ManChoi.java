package com.example.numberfindinggame.model;

public class ManChoi {
    private int manChoi;
    public ManChoi() {
    }

    @Override
    public String toString() {
        return "ManChoi{" +
                "manChoi=" + manChoi +
                '}';
    }

    public int getManChoi() {
        return manChoi;
    }

    public void setManChoi(int manChoi) {
        this.manChoi = manChoi;
    }

    public ManChoi(int manChoi) {
        this.manChoi = manChoi;
    }
}
