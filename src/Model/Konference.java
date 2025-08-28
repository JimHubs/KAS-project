package Model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Konference {
    private String navn;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double dagspris;
    private final ArrayList<Udflugter> udflugters = new ArrayList<>();
    private final ArrayList<Hotel> hotels = new ArrayList<>();
    private final ArrayList<Tilmelding> tilmeldings = new ArrayList<>();


    public Konference(String navn, LocalDate startDato, LocalDate slutDato, double dagspris) {
        this.navn = navn;
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.dagspris = dagspris;
    }

    public void tilføjUdflugter(Udflugter udflugter){
        if (!udflugters.contains(udflugter)){
            udflugters.add(udflugter);
            udflugter.setKonference(this);
        }
    }

    public void tilføjTilmelding(Tilmelding tilmelding){
        if (!tilmeldings.contains(tilmelding))
            tilmeldings.add(tilmelding);
    }

    public ArrayList<Udflugter> getUdflugters() {
        return udflugters;
    }

    public ArrayList<Hotel> getHotels() {
        return hotels;
    }

    public ArrayList<Tilmelding> getTilmeldings() {
        return tilmeldings;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getStartDato() {
        return startDato;
    }

    public LocalDate getSlutDato() {
        return slutDato;
    }

    public double getDagspris() {
        return dagspris;
    }
}
