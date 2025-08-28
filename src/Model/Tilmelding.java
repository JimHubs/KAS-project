package Model;

import java.time.temporal.ChronoUnit;

public class Tilmelding {
    private boolean foredragsholder;
    private Deltager deltager;
    private Hotel hotel;
    private Konference konference;
    private Ledsager ledsager;
    private boolean tillægValgt;

    public Tilmelding(boolean foredragsholder, Deltager deltager, Ledsager ledsager, Hotel hotel, Konference konferrence, boolean tillægValgt) {
        this.foredragsholder = foredragsholder;
        this.konference = konferrence;
        this.hotel = hotel;
        this.deltager = deltager;
        this.ledsager = ledsager;
        this.tillægValgt = tillægValgt;
        if (deltager != null) {
            deltager.setTilmelding(this);
        }
    }

    public boolean isForedragsholder() {
        return foredragsholder;
    }

    public Deltager getDeltager() {
        return deltager;
    }


    public Hotel getHotel() {
        return hotel;
    }

    public Konference getKonferrence() {
        return konference;
    }

    public Ledsager getLedsager() {
        return ledsager;
    }

    public double beregnTotalPris() {
        double totalPris = 0;

        // Beregn antal nætter: Vi trækker 1 fra dage for at få nætterne korrekt
        long nætter = ChronoUnit.DAYS.between(deltager.getAnkomstDato(), deltager.getAfrejseDato());

        // Beregn pris for deltagelse i konferencen (dagpris * antal dage)
        if (!foredragsholder) {
            totalPris += (nætter + 1) * konference.getDagspris(); // Vi bruger +1 her, da konferencen er fra ankomst til afrejse
            System.out.println("Konferencepris for " + (nætter + 1) + " dage: " + ((nætter + 1) * konference.getDagspris()));
        }

        // Hvis hotel er valgt, tilføj hotelpris
        if (hotel != null) {
            // Hotelpris: afhængigt af om der er ledsager, bruges enkelt- eller dobbeltværelse
            double hotelPris;
            if (ledsager != null) {
                // Hvis der er ledsager, brug dobbeltværelse
                hotelPris = nætter * hotel.getDobbeltPris();  // Vi bruger nætter her
            } else {
                // Hvis der ikke er ledsager, brug enkeltværelse
                hotelPris = nætter * hotel.getEnkeltPris();  // Vi bruger nætter her
            }
            totalPris += hotelPris;
            System.out.println("Hotelpris for " + nætter + " nætter: " + hotelPris);

            // Tillæg for hotelværelset (fx Wifi) - Kun én gang, uanset værelse
            if (hotel.getHotelVærelser() != null) {
                for (HotelVærelse v : hotel.getHotelVærelser()) {
                    if (v.getVærelsetype() == Værelsetype.DOBBELTVÆRELSE && v.getTillæg() != null) {
                        totalPris += v.getTillæg().getPris();  // Her lægges tillægget korrekt til
                        System.out.println("Tillæg for værelse: " + v.getTillæg().getPris());
                    } else if (v.getVærelsetype() == Værelsetype.ENKELTVÆRELSE && v.getTillæg() != null) {
                        totalPris += v.getTillæg().getPris();  // Hvis der er WiFi tillæg, læg det til
                        System.out.println("Tillæg for værelse: " + v.getTillæg().getPris());
                    }
                }
            }
        }

        // Hvis der er ledsager, tilføj udflugtspriser
        if (ledsager != null) {
            for (Udflugter u : ledsager.getUdflugters()) {
                totalPris += u.getPris();
                System.out.println("Udflugt " + u.getNavn() + ": " + u.getPris());
            }
        }

        // Udskriv den samlede pris
        System.out.println("Samlet pris: " + totalPris);
        return totalPris;
    }
}
