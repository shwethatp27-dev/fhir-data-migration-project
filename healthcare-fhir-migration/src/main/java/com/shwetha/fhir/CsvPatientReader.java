package com.shwetha.fhir;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;

public class CsvPatientReader {

    public List<PatientRecord> readPatients() {

        List<PatientRecord> patients = new ArrayList<>();

        try {

            CSVReader reader = new CSVReader(
                new InputStreamReader(
                    getClass().getClassLoader()
                              .getResourceAsStream("patients.csv")));

            String[] line;

            // Skip header
            reader.readNext();

            while ((line = reader.readNext()) != null) {

                PatientRecord patient =
                    new PatientRecord(
                        line[0],
                        line[1],
                        line[2],
                        line[3]);

                patients.add(patient);
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return patients;
    }
}