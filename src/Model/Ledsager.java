package Model;

import java.util.ArrayList;

public class Ledsager {
    private String navn;
    private final ArrayList<Udflugter> udflugters = new ArrayList<>();

    public Ledsager(String navn) {
        this.navn = navn;
    }

    public void tilføjUdflugt(Udflugter udflugt){
        if (!udflugters.contains(udflugt)){
            udflugters.add(udflugt);
        }
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public ArrayList<Udflugter> getUdflugters() {
        return udflugters;
    }

    public String getNavn() {
        return navn;
    }
}
