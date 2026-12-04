# PawPal Kartoteka

Desktop aplikacija za evidenciju pasa u skloništu. Napravljena u Javi (Swing, IntelliJ GUI Designer), a podaci se čuvaju u MongoDB bazi.

## Funkcionalnosti

- prikaz svih pasa u tabeli
- upis novog psa (ime, dob, pasmina, status, veličina)
- ažuriranje odabranog psa po ID-u
- brisanje odabranog psa uz potvrdu
- udomljavanje psa (status postaje "Udomljen", pas ostaje u bazi)
- padajući popisi za status (U skloništu, Udomljen, Na liječenju) i veličinu (Mali, Srednji, Veliki)
- provjera unosa (prazno ime ili pasmina, dob koja nije broj ili je negativna)
- export izvještaja u `izvjestaj.txt` (ukupno pasa, broj po statusu i po veličini)
- početni podaci: pri prvom pokretanju (prazna baza) upisuju se Rex, Luna, Boris i Zara
- dnevnik aktivnosti: svaki upis, ažuriranje, brisanje i udomljavanje zapisuje se u `dnevnik.txt` s datumom i vremenom

## Tehnologije

- Java (Oracle OpenJDK 27)
- Swing, IntelliJ IDEA GUI Designer
- MongoDB (lokalno, `mongodb://localhost:27017`)
- MongoDB Java driver 4.11.3 (`mongodb-driver-sync`, `mongodb-driver-core`, `bson`), jar fajlovi u folderu `lib`

## Struktura projekta

```
src/pawpal/
  Main.java                 pokretanje aplikacije
  MongoDBConnection.java    veza s bazom 
  Pas.java                  model jednog psa
  PasManager.java           rad s bazom (upis, čitanje, izmjena, brisanje, brojanje)
  KartotekaForm.java/.form  prozor aplikacije i šta radi svako dugme
  Dnevnik.java              dnevnik aktivnosti
lib/                        MongoDB driver (3 jar fajla)
```

## Baza podataka

- baza: `pawpalDB`
- kolekcija: `psi`
- svaki pas je jedan dokument:

```
{ _id: ObjectId(...), ime: "Rex", dob: 3, pasmina: "Mješanac", status: "U skloništu", velicina: "Srednji" }
```

## Pokretanje

1. Pokrenuti MongoDB lokalno (port 27017).
2. Otvoriti projekat u IntelliJ IDEA i pokrenuti `Main.java`.

Baza i kolekcija se prave same pri prvom pokretanju.

## Način korištenja

- **Upis:** popuniti polja (ime, dob, pasmina, status, veličina) i kliknuti "Upiši psa".
- **Ažuriranje:** kliknuti psa u tabeli (podaci se učitaju u polja), izmijeniti podatke i kliknuti "Ažuriraj".
- **Brisanje:** kliknuti psa u tabeli, kliknuti "Briši" i potvrditi.
- **Udomljavanje:** kliknuti psa u tabeli, kliknuti "Udomi psa" i potvrditi.
- **Export:** kliknuti "Export". Izvještaj se sprema u `izvjestaj.txt` u folderu projekta.
- **Dnevnik:** sve radnje se automatski zapisuju u `dnevnik.txt` u folderu projekta.

## Autor

Amar Sejfić