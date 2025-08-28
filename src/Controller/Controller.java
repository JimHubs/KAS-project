package Controller;

import Model.*;
import Storage.storage;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    private static final storage storage = new storage();

    // --------------------- Init ---------------------
    public static void initStorage() {

        // Opretter konferencen "Hav og Himmel"
        Konference havOgHimmel = Controller.opretKonference("Hav og Himmel", LocalDate.of(2025, 5, 28), LocalDate.of(2025, 5, 30), 1500);

        // Opretter hotel "Den Hvide Svane"
        Hotel denHvideSvane = Controller.opretHotel("Den Hvide Svane", "Odense, Danmark", 1050, 1250);

        // Opretter værelser med værelsetype (enum)
        Tillæg wifiTillæg = Controller.opretTillæg(50, "WiFi"); // WiFi tillæg

        // Opretter hotelværelser med værelsetype og tillæg
        HotelVærelse værelseEnkelt = Controller.opretHotelVærelse(Værelsetype.ENKELTVÆRELSE, wifiTillæg, denHvideSvane);
        HotelVærelse værelseDobbelt = Controller.opretHotelVærelse(Værelsetype.DOBBELTVÆRELSE, wifiTillæg, denHvideSvane);

        // Opretter udflugter
        Udflugter egeskov = Controller.opretUdflugt("Egeskov", LocalDate.of(2025, 5, 29), 75, havOgHimmel);
        Udflugter trapholt = Controller.opretUdflugt("Trapholt Museum, Kolding", LocalDate.of(2025, 5, 30), 200, havOgHimmel);
        Udflugter byrundturOdense = Controller.opretUdflugt("Byrundtur, Odense", LocalDate.of(2025, 5, 28), 125, havOgHimmel);

        // Opretter ledsagerne og tilføjer udflugter
        Ledsager mie = Controller.opretLedsager("Mie Sommer");
        mie.tilføjUdflugt(egeskov);
        mie.tilføjUdflugt(trapholt);

        Ledsager jan = Controller.opretLedsager("Jan Madsen");
        jan.tilføjUdflugt(egeskov);
        jan.tilføjUdflugt(byrundturOdense);

        // 1. Finn Madsen (Deltager, uden hotel og ledsager)
        Deltager finn = Controller.opretDeltager("Finn Madsen", "", "", LocalDate.of(2025, 5, 28), LocalDate.of(2025, 5, 30), "", null);
        Tilmelding finnTilmelding = Controller.opretTilmelding(false, finn, null, null, havOgHimmel, false); // Ingen ledsager og hotel
        System.out.println("Finn Madsen samlet pris: " + finnTilmelding.beregnTotalPris()); // Skal være 4500 kr

        // 2. Niels Petersen (Hotel og uden ledsager)
        Deltager niels = Controller.opretDeltager("Niels Petersen", "", "", LocalDate.of(2025, 5, 28), LocalDate.of(2025, 5, 30), "", null);
        Tilmelding nielsTilmelding = Controller.opretTilmelding(false, niels, null, denHvideSvane, havOgHimmel, false); // Hotel uden ledsager
        System.out.println("Niels Petersen samlet pris: " + nielsTilmelding.beregnTotalPris()); // Skal være 6600 kr

        // 3. Peter Sommer og Mie Sommer (Hotel, wifi, udflugter)
        Deltager peter = Controller.opretDeltager("Peter Sommer", "", "", LocalDate.of(2025, 5, 28), LocalDate.of(2025, 5, 30), "", null); // Peter får et værelse med wifi
        Tilmelding peterTilmelding = Controller.opretTilmelding(false, peter, mie, denHvideSvane, havOgHimmel, true); // Peter og Mie har hotel og wifi + udflugter
        System.out.println("Peter Sommer samlet pris: " + peterTilmelding.beregnTotalPris()); // Skal være 7375 kr

        // 4. Lone Jensen og Jan Madsen (Foredragsholder, ledsager, wifi, udflugter)
        Deltager lone = Controller.opretDeltager("Lone Jensen", "", "", LocalDate.of(2025, 5, 28), LocalDate.of(2025, 5, 30), "", null); // Lone får dobbeltværelse med wifi
        Tilmelding loneTilmelding = Controller.opretTilmelding(true, lone, jan, denHvideSvane, havOgHimmel, true); // Lone og Jan har hotel, wifi + udflugter
        System.out.println("Lone Jensen samlet pris: " + loneTilmelding.beregnTotalPris()); // Skal være 2800 kr

    }

    // --------------------- Opret objekter ---------------------
    public static Konference opretKonference(String navn, LocalDate startDato, LocalDate slutDato, double dagspris) {
        Konference konference = new Konference(navn, startDato, slutDato, dagspris);
        storage.addKonference(konference);
        return konference;
    }

    public static Hotel opretHotel(String navn, String adresse, double enkeltPris, double dobbeltPris) {
        Hotel hotel = new Hotel(navn, adresse, enkeltPris, dobbeltPris);
        storage.addHotel(hotel);
        return hotel;
    }

    public static HotelVærelse opretHotelVærelse(Værelsetype type, Tillæg tillæg, Hotel hotel) {
        HotelVærelse værelse = new HotelVærelse(type, tillæg, hotel);
        return værelse;
    }

    public static Tillæg opretTillæg(double pris, String navn) {
        return new Tillæg(pris, navn);
    }

    public static Udflugter opretUdflugt(String navn, LocalDate dato, double pris, Konference konference) {
        Udflugter udflugt = new Udflugter(navn, dato, pris);
        konference.tilføjUdflugter(udflugt);
        return udflugt;
    }

    public static Ledsager opretLedsager(String navn) {
        return new Ledsager(navn);
    }

    public static Firma opretFirma(String navn, String telefonNr) {
        return new Firma(navn, telefonNr);
    }

    public static Deltager opretDeltager(String navn, String adresse, String byLand, LocalDate ankomst, LocalDate afrejse,
                                         String firmaNavn, Firma firma) {
        Deltager deltager = new Deltager(navn, adresse, byLand, ankomst, afrejse, firmaNavn, firma, null);
        storage.addDeltager(deltager);
        return deltager;
    }

    public static Tilmelding opretTilmelding(boolean foredragsholder, Deltager deltager, Ledsager ledsager,
                                             Hotel hotel, Konference konference, boolean tillægValgt) {
        Tilmelding tilmelding = new Tilmelding(foredragsholder, deltager, ledsager, hotel, konference, tillægValgt);
        storage.addTilmelding(tilmelding);
        konference.tilføjTilmelding(tilmelding);
        if (hotel != null) {
            hotel.tilføjTilmelding(tilmelding);
        }
        return tilmelding;
    }

    // --------------------- Get metoder ---------------------
    public static ArrayList<Deltager> getAlleDeltagere() {
        return storage.getDeltagere();
    }

    public static ArrayList<Konference> getAlleKonferencer() {
        return storage.getKonferencer();
    }

    public static ArrayList<Hotel> getAlleHoteller() {
        return storage.getHoteller();
    }

    public static ArrayList<Tilmelding> getAlleTilmeldinger() {
        return storage.getTilmeldinger();
    }
}
