package Model;

import java.util.ArrayList;

public class Hotel {
    private String navn;
    private String adresse;
    private double enkeltPris;
    private double dobbeltPris;
    private final ArrayList<Tilmelding> tilmeldings = new ArrayList<>();
    private final ArrayList<HotelVærelse> hotelVærelser = new ArrayList<>();

    public Hotel(String navn, String adresse, double enkeltPris, double dobbeltPris) {
        this.navn = navn;
        this.adresse = adresse;
        this.enkeltPris = enkeltPris;
        this.dobbeltPris = dobbeltPris;
    }

    public void tilføjHotelVærelse(HotelVærelse værelse){
        if(!hotelVærelser.contains(værelse)){
            hotelVærelser.add(værelse);
        }
    }

    public void tilføjTilmelding(Tilmelding tilmelding){
        if(!tilmeldings.contains(tilmelding))
            tilmeldings.add(tilmelding);
    }

    public double getVærelsesPris(Værelsetype værelsetype) {
        if (værelsetype == Værelsetype.ENKELTVÆRELSE) {
            return enkeltPris;
        } else if (værelsetype == Værelsetype.DOBBELTVÆRELSE) {
            return dobbeltPris;
        }
        return 0.0;
    }

    public ArrayList<Tilmelding> getTilmeldings() {
        return tilmeldings;
    }

    public ArrayList<HotelVærelse> getHotelVærelser() {
        return hotelVærelser;
    }

    public String getNavn() {
        return navn;
    }

    public String getAdresse() {
        return adresse;
    }

    public double getEnkeltPris() {
        return enkeltPris;
    }

    public double getDobbeltPris() {
        return dobbeltPris;
    }
}
