package com.shwetha.fhir;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.client.api.IGenericClient;

import org.hl7.fhir.r4.model.Patient;

public class FHIRPatientService {

    private final IGenericClient client;

    public FHIRPatientService() {

        FhirContext context = FhirContext.forR4();

        client = context.newRestfulGenericClient(
                "https://hapi.fhir.org/baseR4");
    }

    public void createPatient(Patient patient) {

        MethodOutcome outcome =
                client.create()
                      .resource(patient)
                      .execute();

        System.out.println("Created: "
                + outcome.getId().getValue());
    }
}