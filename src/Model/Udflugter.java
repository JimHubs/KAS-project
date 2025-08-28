package Model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Udflugter {
    private String navn;
    private LocalDate dato;
    private double pris;
    private final ArrayList<Ledsager> ledsagers = new ArrayList<>();
    private Konference konference;

    public Udflugter(String navn, LocalDate dato, double pris) {
        this.navn = navn;
        this.dato = dato;
        this.pris = pris;
    }

    public void tilføjLedsager(Ledsager ledsager){
        if(!ledsagers.contains(ledsager)){
            ledsagers.add(ledsager);
        }
    }

    public ArrayList<Ledsager> getLedsagers() {
        return ledsagers;
    }

    public void setKonference(Konference konference) {
        this.konference = konference;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getDato() {
        return dato;
    }

    public double getPris() {
        return pris;
    }
}
