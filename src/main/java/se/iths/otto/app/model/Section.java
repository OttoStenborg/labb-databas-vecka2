package se.iths.otto.app.model;

public class Section {
    private int sectionId;
    private String sectionName;
    private String officeLocation;

    public Section(int sectionId, String sectionName, String officeLocation) {
        this.sectionId = sectionId;
        this.sectionName = sectionName;
        this.officeLocation = officeLocation;
    }

    public int getSectionId() {
        return sectionId;
    }

    public String getSectionName() {
        return sectionName;
    }

    public String getOfficeLocation() {
        return officeLocation;
    }
}
