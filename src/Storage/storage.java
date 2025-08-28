package Storage;

import Model.*;

import java.util.ArrayList;

public class storage {
    private final ArrayList<Deltager> deltagere = new ArrayList<>();
    private final ArrayList<Konference> konferencer = new ArrayList<>();
    private final ArrayList<Hotel> hoteller = new ArrayList<>();
    private final ArrayList<Tilmelding> tilmeldings = new ArrayList<>();
    private final ArrayList<HotelVærelse> hotelVærelses = new ArrayList<>();

    public void addDeltager(Deltager d) {
        deltagere.add(d);
    }

    public ArrayList<Deltager> getDeltagere() {
        return deltagere;
    }

    public void addKonference(Konference k) {
        konferencer.add(k);
    }

    public ArrayList<Konference> getKonferencer() {
        return konferencer;
    }

    public void addHotel(Hotel h) {
        hoteller.add(h);
    }

    public ArrayList<Hotel> getHoteller() {
        return hoteller;
    }

    public void addTilmelding(Tilmelding t) {
        tilmeldings.add(t);
    }

    public ArrayList<Tilmelding> getTilmeldinger() {
        return tilmeldings;
    }

    public void addHotelVærelse(HotelVærelse v){
        hotelVærelses.add(v);
    }

    public ArrayList<HotelVærelse> getHotelVærelser(){
        return hotelVærelses;
    }
}
