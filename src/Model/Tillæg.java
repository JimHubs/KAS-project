package Model;

import java.util.ArrayList;

public class Tillæg {
    private double pris;
    private String navn;
    private final ArrayList<HotelVærelse> hotelVærelses = new ArrayList<>();

    public Tillæg(double pris, String navn) {
        this.pris = pris;
        this.navn = navn;
    }

    public double getPris() {
        return pris;
    }

    public String getNavn() {
        return navn;
    }
}
