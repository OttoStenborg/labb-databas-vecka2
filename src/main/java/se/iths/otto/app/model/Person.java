package se.iths.otto.app.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Person {
    private int personId;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfEmployment;

    private Section section;

    private KeyCard keyCard;

    private List<Competence> competences = new ArrayList<>();

    public Person(int personId, String firstName, String lastName, String email,
                  LocalDate dateOfEmployment, Section section, KeyCard keyCard) {
        if (section == null) {
            throw new IllegalArgumentException("En anställd måste ha en avdelning");
        }
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfEmployment = dateOfEmployment;
        this.section = section;
        this.keyCard = keyCard;
    }

    public int getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDateOfEmployment() {
        return dateOfEmployment;
    }

    public Section getSection() {
        return section;
    }

    public KeyCard getKeyCard() {
        return keyCard;
    }

    public List<Competence> getCompetences() {
        return competences;
    }

    public void addCompetence(Competence competence) {
        if (!competences.contains(competence)) {
            competences.add(competence);
        }
    }
}
