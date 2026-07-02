package com.shwetha.fhir;

import java.util.List;


import org.hl7.fhir.r4.model.Enumerations.AdministrativeGender;
import org.hl7.fhir.r4.model.Patient;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.client.api.IGenericClient;

public class PatientMigration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * FhirContext ctx = FhirContext.forR4();
		 * 
		 * IGenericClient client = ctx.newRestfulGenericClient(
		 * "https://hapi.fhir.org/baseR4");
		 * 
		 * Patient patient = new Patient();
		 * 
		 * patient.addIdentifier() .setSystem("http://hospital.org/mrn")
		 * .setValue("MRN1001");
		 * 
		 * patient.addName() .setFamily("Smith") .addGiven("John");
		 * 
		 * patient.setGender(AdministrativeGender.MALE);
		 * 
		 * MethodOutcome outcome = client.create() .resource(patient) .execute();
		 * 
		 * System.out.println("Patient Created");
		 * 
		 * System.out.println( outcome.getId().getValue());
		 */
		
		/*
		 * CsvPatientReader reader = new CsvPatientReader();
		 * 
		 * List<PatientRecord> patients = reader.readPatients();
		 * 
		 * for (PatientRecord p : patients) {
		 * 
		 * System.out.println( p.getMrn() + " " + p.getFirstName() + " " +
		 * p.getLastName() + " " + p.getGender()); }
		*/ 
	
		CsvPatientReader reader = new CsvPatientReader();
		PatientMapper mapper = new PatientMapper();
		FHIRPatientService service = new FHIRPatientService();
		
		for (PatientRecord record : reader.readPatients()) {

		    Patient patient = mapper.map(record);
		    
		    System.out.println("Uploading MRN: " + record.getMrn());

		    service.createPatient(patient);
		    
		    
		}
}
}