package Model;

import java.time.LocalDate;

public class Deltager {
    private String navn;
    private String adresse;
    private String byLand;
    private LocalDate ankomstDato;
    private LocalDate afrejseDato;
    private String firmaNavn;
    private Firma firma;
    private Tilmelding tilmelding;

    public Deltager(String navn, String adresse, String byLand,LocalDate ankomstDato, LocalDate afrejseDato, String firmaNavn, Firma firma, Tilmelding tilmelding){
        this.navn = navn;
        this.adresse = adresse;
        this.byLand = byLand;
        this.ankomstDato = ankomstDato;
        this.afrejseDato = afrejseDato;
        this.firmaNavn = firmaNavn;
        this.firma = firma;
    }

    public Firma getFirma() {
        return firma;
    }

    public String getNavn() {
        return navn;
    }
    
    public Tilmelding getTilmelding() {
        return tilmelding;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getByLand() {
        return byLand;
    }

    public LocalDate getAnkomstDato() {
        return ankomstDato;
    }

    public LocalDate getAfrejseDato() {
        return afrejseDato;
    }

    public String getFirmaNavn() {
        return firmaNavn;
    }

    public void setTilmelding(Tilmelding tilmelding) {
        this.tilmelding = tilmelding;
    }
}
