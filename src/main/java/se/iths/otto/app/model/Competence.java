package se.iths.otto.app.model;

public class Competence {
    private int competenceId;
    private String competenceName;
    private String competenceDescription;

    public Competence(int competenceId, String competenceName, String competenceDescription) {
        this.competenceId = competenceId;
        this.competenceName = competenceName;
        this.competenceDescription = competenceDescription;
    }

    public int getCompetenceId() {
        return competenceId;
    }

    public String getCompetenceName() {
        return competenceName;
    }

    public String getCompetenceDescription() {
        return competenceDescription;
    }
}
