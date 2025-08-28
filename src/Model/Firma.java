package Model;

public class Firma {
    private String navn;
    private String firmaTelefonNr;

    public Firma(String navn, String firmaTelefonNr) {
        this.navn = navn;
        this.firmaTelefonNr = firmaTelefonNr;
    }

    public String getNavn() {
        return navn;
    }

    public String getFirmaTelefonNr() {
        return firmaTelefonNr;
    }

    public void associerDeltagerMedTilmelding(Deltager deltager, Tilmelding tilmelding){
        deltager.setTilmelding(tilmelding);
    }
}
