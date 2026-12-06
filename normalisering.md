# Normalisering av filmuthyrningens kalkylblad
Problemet med originaltabellen
Kunduppgifter är ihopklumpade i en cell. Namn, e-post och telefon står i samma kolumn. Det går emot första normalformen,
som säger att varje cell bara ska ha ett värde.
Kunderna upprepas. När samma kund hyr flera gånger, som Anna på rad 101 och 103, skrivs hennes uppgifter in igen. 
Om Anna byter nummer måste man komma ihåg att ändra det på flera ställen.
Filmerna upprepas också. Titel och speltid står om och om igen när en film hyrs flera gånger, som Månjakten
på rad 102 och 103. Speltiden hör till filmen och inte till uthyrningen.

# Lösningen: tre tabeller
kund(kund_id PK, förnamn, efternamn, epost, telefon)
film(film_id PK, titel, speltid_min)
uthyrning(uthyrningsnummer PK, datum, kund_id FK, film_id FK)
Varför det blir så här
Kunduppgifterna får egna kolumner. Då innehåller varje cell bara ett värde.
Kund och film får varsin tabell med ett id som primärnyckel. Ett id är säkrare än namn eller titel, eftersom
två kunder kan heta samma sak och en titel kan stavas om.
Uthyrningsnumret är primärnyckel i uthyrning. Det identifierar redan varje uthyrning unikt.
kund_id och film_id är främmande nycklar i uthyrning. De visar vem som hyrde och vilken film det gällde.
Datum stannar i uthyrning. Det beskriver själva uthyrningen och inte kunden eller filmen.

# Relationen mellan tabellerna
Kund och uthyrning: one to many. kund kan ha flera uthyrningar
film till uthyrning: one to many. film kan hyras ut flera gånger men en film kan hyras ut i en uthyrning
kund till film: many to many. en kund kan hyra många filmer och en film kan hyras ut av flera kunder.


| kund_id | förnamn | efternamn | epost            | telefon     |
|---------|---------|-----------|------------------|-------------|
| 1       | Anna    | Berg      | anna@example.com | 070-1111111 |
| 2       | Erik    | Lind      | erik@example.com | 070-2222222 |

# film

| film_id | titel       | speltid |
|---------|-------------|---------|
| 1       | Stjärnresan | 119     |
| 2       | Månjakten   | 99      |

# resultat

# resultatt

| uthyrningsnummer | datum      | kund_id | film_id |
|------------------|------------|---------|---------|
| 101              | 2026-11-01 | 1       | 1       |
| 102              | 2026-11-02 | 2       | 2       |
| 103              | 2026-11-05 | 1       | 2       |

fesdrgz