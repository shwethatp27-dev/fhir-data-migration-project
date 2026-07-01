# fhir-data-migration-project
Legacy Healthcare Data Migration to FHIR using Java and HAPI FHIR

# Healthcare FHIR ETL Migration

## Overview

This project demonstrates the migration of legacy healthcare patient data from CSV files into HL7 FHIR R4 Patient resources using Java and HAPI FHIR.

## Technologies

- Java 17
- Maven
- HAPI FHIR
- OpenCSV
- HL7 FHIR R4

## Current Features

- Read patient data from CSV
- Transform legacy records into FHIR Patient resources
- Upload Patients to the public HAPI FHIR Server
- Modular ETL architecture

## Architecture

CSV
↓
Java ETL
↓
FHIR Patient
↓
HAPI FHIR Server

## Future Enhancements

- Encounter migration
- Observation migration
- Validation
- Logging
- Error handling
- Bulk migration reporting
