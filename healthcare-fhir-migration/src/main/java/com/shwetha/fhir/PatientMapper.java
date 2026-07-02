package com.shwetha.fhir;

import org.hl7.fhir.r4.model.Enumerations.AdministrativeGender;
import org.hl7.fhir.r4.model.Patient;

public class PatientMapper {

    public Patient map(PatientRecord record) {

        Patient patient = new Patient();

        patient.addIdentifier()
                .setSystem("http://hospital.org/mrn")
                .setValue(record.getMrn());

        patient.addName()
                .setFamily(record.getLastName())
                .addGiven(record.getFirstName());

        if (record.getGender().equalsIgnoreCase("male")) {
            patient.setGender(AdministrativeGender.MALE);
        } else if (record.getGender().equalsIgnoreCase("female")) {
            patient.setGender(AdministrativeGender.FEMALE);
        } else {
            patient.setGender(AdministrativeGender.UNKNOWN);
        }

        return patient;
    }
}