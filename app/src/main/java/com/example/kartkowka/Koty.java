package com.example.kartkowka;

public class Koty {
    private int obraz;
    private int lpolubien;

    public Koty(int obraz, int lpolubien) {
        this.obraz = obraz;
        this.lpolubien = lpolubien;
    }
    public int getObraz() {
        return obraz;
    }

    public void setObraz(int obraz) {
        this.obraz = obraz;
    }

    public int getLpolubien() {
        return lpolubien;
    }

    public void setLpolubien(int lpolubien) {
        this.lpolubien = lpolubien;
    }
}
