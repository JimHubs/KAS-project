package Model;

public class HotelVærelse {
    private Værelsetype værelsetype;
    private Tillæg tillæg;
    private Hotel hotel;

    public HotelVærelse(Værelsetype værelsetype, Tillæg tillæg, Hotel hotel) {
        this.værelsetype = værelsetype;
        this.tillæg = tillæg;
        this.hotel = hotel;
        hotel.tilføjHotelVærelse(this);
    }

    public double getPris() {
        double værelsePris = hotel.getVærelsesPris(værelsetype); // Hent pris fra hotel afhængig af værelsetypen
        if (tillæg != null) {
            værelsePris += tillæg.getPris(); // Hvis der er et tillæg, tilføj det
        }
        return værelsePris;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public Værelsetype getVærelsetype() {
        return værelsetype;
    }

    public Tillæg getTillæg() {
        return tillæg;
    }
}
