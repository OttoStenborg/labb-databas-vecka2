package se.iths.otto.app;

import se.iths.otto.app.model.Competence;
import se.iths.otto.app.model.KeyCard;
import se.iths.otto.app.model.Person;
import se.iths.otto.app.model.Section;

import java.time.LocalDate;
import java.util.List;

public class Main {
    static void main() {
        Section it = new Section(1, "IT", "Stockholm");
        Section hr = new Section(2, "HR", "Göteborg");
        Section finance = new Section(3, "Finance", "Malmö");
        Section empty = new Section(4, "tomavdelning", "Uppsala");

        KeyCard card1 = new KeyCard(1, "KC12345", LocalDate.of(2024, 1, 10), LocalDate.of(2027, 1, 10));
        KeyCard card2 = new KeyCard(2, "KC67890", LocalDate.of(2024, 3, 5), LocalDate.of(2027, 3, 5));
        KeyCard card3 = new KeyCard(3, "KC54321", LocalDate.of(2025, 6, 1), LocalDate.of(2028, 6, 1));

        Competence java = new Competence(1, "Java", "Programmering och utveckling av applikationer i Java.");
        Competence sql = new Competence(2, "SQL", "Skapa frågor och hantera data i relationsdatabaser.");
        Competence recruitment = new Competence(3, "Recruitment", "Planera och genomföra rekryteringsprocesser.");
        Competence communication = new Competence(4, "Communication", "Kommunicera tydligt med kollegor och intressenter.");
        Competence accounting = new Competence(5, "Accounting", "Arbeta med bokföring och ekonomisk uppföljning.");
        Competence excel = new Competence(6, "Excel", "Organisera, analysera och presentera data i Excel.");
        Competence networking = new Competence(7, "Network", "Konfigurera och felsöka nätverk.");
        Competence security = new Competence(8, "Security", "Arbeta med informationssäkerhet och skydd av system.");
        Competence projectManagement = new Competence(9, "Project management", "Planera och leda projekt.");

        Person anna = new Person(1, "Anna", "Andersson", "anna.andersson@hotmail.com",
                LocalDate.of(2020, 1, 15), it, card1);
        Person bo = new Person(2, "Bo", "Bengtsson", "bo.bengtsson@hotmail.com",
                LocalDate.of(2019, 3, 22), hr, card2);
        Person cecilia = new Person(3, "Cecilia", "Carlsson", "cecilia.carlsson@hotmail.com",
                LocalDate.of(2021, 7, 10), finance, card3);
        Person gunnar = new Person(4, "Gunnar", "Gustafsson", "gunnar.gustafsson@hotmail.com",
                LocalDate.of(2018, 5, 30), it, null);
        Person david = new Person(5, "David", "Dahl", "david.dahl@hotmail.com",
                LocalDate.of(2022, 2, 1), hr, null);
        Person elin = new Person(6, "Elin", "Ek", "elin.ek@hotmail.com",
                LocalDate.of(2023, 9, 15), finance, null);
        Person fredrik = new Person(7, "Fredrik", "Fors", "fredrik.fors@hotmail.com",
                LocalDate.of(2024, 4, 8), it, null);

        anna.addCompetence(java);
        anna.addCompetence(sql);
        bo.addCompetence(recruitment);
        bo.addCompetence(communication);
        cecilia.addCompetence(accounting);
        cecilia.addCompetence(excel);
        gunnar.addCompetence(networking);
        gunnar.addCompetence(security);
        fredrik.addCompetence(java);

        List<Section> sections = List.of(it, hr, finance, empty);
        List<Person> persons = List.of(anna, bo, cecilia, gunnar, david, elin, fredrik);
        List<Competence> competences = List.of(java, sql, recruitment, communication,
                accounting, excel, networking, security, projectManagement);

        IO.println("--- Anställda ---");
        for (Person person : persons) {
            String card = "inget kort";
            if (person.getKeyCard() != null) {
                card = person.getKeyCard().getKeycardNumber();
            }
            IO.println(person.getFirstName() + " " + person.getLastName()
                    + ", avdelning: " + person.getSection().getSectionName()
                    + ", passerkort: " + card);
        }

        IO.println();
        IO.println("--- Avdelningar ---");
        for (Section section : sections) {
            IO.println(section.getSectionName() + ":");
            boolean hasPersons = false;
            for (Person person : persons) {
                if (person.getSection() == section) {
                    IO.println("  " + person.getFirstName() + " " + person.getLastName());
                    hasPersons = true;
                }
            }
            if (!hasPersons) {
                IO.println("  inga anställda");
            }
        }

        IO.println();
        IO.println("--- En anställd med alla uppgifter ---");
        printPerson(anna);

        IO.println();
        IO.println("--- En anställd utan kompetenser ---");
        printPerson(david);

        IO.println();
        IO.println("--- Kompetenser och vem som har dem ---");
        for (Competence competence : competences) {
            IO.println(competence.getCompetenceName() + ":");
            boolean someoneHasIt = false;
            for (Person person : persons) {
                if (person.getCompetences().contains(competence)) {
                    IO.println("  " + person.getFirstName() + " " + person.getLastName());
                    someoneHasIt = true;
                }
            }
            if (!someoneHasIt) {
                IO.println("  ingen anställd har denna kompetens");
            }
        }

        IO.println();
        anna.addCompetence(java);
        IO.println("Anna har " + anna.getCompetences().size() + " kompetenser efter att Java lagts till igen");
    }

    static void printPerson(Person person) {
        IO.println("Id: " + person.getPersonId());
        IO.println("Namn: " + person.getFirstName() + " " + person.getLastName());
        IO.println("E-post: " + person.getEmail());
        IO.println("Anställd sedan: " + person.getDateOfEmployment());
        IO.println("Avdelning: " + person.getSection().getSectionName()
                + " (id " + person.getSection().getSectionId() + ")"
                + ", kontor: " + person.getSection().getOfficeLocation());

        KeyCard card = person.getKeyCard();
        if (card == null) {
            IO.println("Passerkort: inget kort");
        } else {
            IO.println("Passerkort: " + card.getKeycardNumber() + " (id " + card.getKeycardId() + ")"
                    + ", från " + card.getIssueDate() + " till " + card.getExpiryDate());
        }

        IO.println("Kompetenser:");
        if (person.getCompetences().isEmpty()) {
            IO.println("  inga kompetenser");
        }
        for (Competence competence : person.getCompetences()) {
            IO.println("  " + competence.getCompetenceName() + " - " + competence.getCompetenceDescription());
        }
    }
}
