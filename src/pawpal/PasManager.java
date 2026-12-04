package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;

public class PasManager {
    private final MongoCollection<Document> collection;

    public PasManager() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("psi");
    }

    // Snimi novog psa u bazu podataka
    public void addPas(Pas p) {
        collection.insertOne(p.toDocument());
    }

    // Vrati popis svih pasa pohranjenih u bazi podataka
    public ArrayList<Pas> getAllPsi() {
        ArrayList<Pas> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();
            list.add(new Pas(
                    d.getObjectId("_id"),
                    d.getString("ime"),
                    d.getInteger("dob"),
                    d.getString("pasmina"),
                    d.getString("status"),
                    d.getString("velicina")
            ));
        }
        return list;
    }

    // Azuriraj postojeceg psa prema njegovom ID-u
    public void updatePas(ObjectId id, Pas p) {
        collection.replaceOne(Filters.eq("_id", id), p.toDocument());
    }

    // Obrisi psa iz baze prema njegovom ID-u
    public void deletePas(ObjectId id) {
        collection.deleteOne(Filters.eq("_id", id));
    }

    // Udomi psa: mijenja se samo status, pas ostaje u bazi
    public void udomiPas(ObjectId id) {
        collection.updateOne(Filters.eq("_id", id), Updates.set("status", "Udomljen"));
    }

    // Ukupan broj pasa u bazi
    public long ukupnoPasa() {
        return collection.countDocuments();
    }

    // Broj pasa kojima polje ima zadanu vrijednost, npr. ("status", "Udomljen")
    public long prebroji(String polje, String vrijednost) {
        return collection.countDocuments(Filters.eq(polje, vrijednost));
    }

    // Pri prvom pokretanju (prazna baza) upisi cetiri psa
    public void dodajPocetnePse() {
        if (collection.countDocuments() == 0) {
            addPas(new Pas(null, "Rex", 3, "Mješanac", "U skloništu", "Srednji"));
            addPas(new Pas(null, "Luna", 2, "Labrador", "U skloništu", "Veliki"));
            addPas(new Pas(null, "Boris", 7, "Mješanac", "U skloništu", "Srednji"));
            addPas(new Pas(null, "Zara", 1, "Husky", "U skloništu", "Veliki"));
        }
    }
}