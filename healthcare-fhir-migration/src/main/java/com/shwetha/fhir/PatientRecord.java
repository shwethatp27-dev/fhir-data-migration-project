package com.shwetha.fhir;

public class PatientRecord {

	private String mrn;
    private String firstName;
    private String lastName;
    private String gender;

    public PatientRecord(String mrn,
                         String firstName,
                         String lastName,
                         String gender) {

        this.mrn = mrn;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getMrn() {
        return mrn;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

}
