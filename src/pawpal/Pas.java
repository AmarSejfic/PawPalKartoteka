package pawpal;

import org.bson.Document;
import org.bson.types.ObjectId;

public class Pas {

    // Dozvoljene vrijednosti za padajuce popise
    public static final String[] STATUSI = {"U skloništu", "Udomljen", "Na liječenju"};
    public static final String[] VELICINE = {"Mali", "Srednji", "Veliki"};

    private ObjectId id;
    private String ime;
    private int dob;
    private String pasmina;
    private String status;
    private String velicina;

    // Novi pas, jos nema ID (MongoDB ga dodijeli pri upisu)
    public Pas(String ime, int dob, String pasmina, String status, String velicina) {
        this(null, ime, dob, pasmina, status, velicina);
    }

    // Pas ucitan iz baze, ima svoj ID
    public Pas(ObjectId id, String ime, int dob, String pasmina, String status, String velicina) {
        this.id = id;
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
    }

    // Konvertiraj Java objekt u MongoDB dokument
    public Document toDocument() {
        return new Document("ime", ime)
                .append("dob", dob)
                .append("pasmina", pasmina)
                .append("status", status)
                .append("velicina", velicina);
    }

    public ObjectId getId() { return id; }
    public String getIme() { return ime; }
    public int getDob() { return dob; }
    public String getPasmina() { return pasmina; }
    public String getStatus() { return status; }
    public String getVelicina() { return velicina; }
}