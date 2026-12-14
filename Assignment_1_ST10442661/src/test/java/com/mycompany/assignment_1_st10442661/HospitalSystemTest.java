/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
import static org.junit.jupiter.api.Assertions.*;
 
/**
 * Unit tests for the Hospital Patient Admission System (Feature 5).
 * Each of the ten scenarios listed in the assignment brief has its
 * own test method so the mapping to the rubric is obvious.
 */
class HospitalSystemTest {
 
    private PatientManager patientManager;
    private Ward ward;
 
    @BeforeEach
    void setUp() {
        patientManager = new PatientManager();
        ward = new Ward();
    }
 
    // Patient CRUD Functions
 
    @Test
    void registerPatient_addsPatientSuccessfully() throws DuplicatePatientException {
        Patient p = new Patient("P001", "Thandeka", "Mokoena", 34, "Female", "Flu", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
 
        assertEquals(1, patientManager.getPatientCount());
        assertEquals(p, patientManager.findById("P001"));
    }
 
    @Test
    void registerPatient_duplicateId_throwsException() throws DuplicatePatientException {
        Patient p1 = new Patient("P001", "Thandeka", "Mokoena", 34, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Sipho", "Zulu", 40, "Male", "Fracture", PatientCategory.EMERGENCY);
        patientManager.registerPatient(p1);
 
        assertThrows(DuplicatePatientException.class, () -> patientManager.registerPatient(p2));
    }
 
    @Test
    void searchPatient_findsExistingPatient() throws DuplicatePatientException {
        Patient p = new Patient("P002", "Aiden", "Naidoo", 28, "Male", "Migraine", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
 
        assertNotNull(patientManager.findById("P002"));
        assertNull(patientManager.findById("P999")); // unknown ID
    }
 
    @Test
    void updatePatient_changesStoredDetails() throws DuplicatePatientException, PatientNotFoundException {
        Patient p = new Patient("P003", "Lindiwe", "Dube", 45, "Female", "Asthma", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
 
        Patient found = patientManager.getPatientOrThrow("P003");
        found.setMedicalCondition("Controlled Asthma");
 
        assertEquals("Controlled Asthma", patientManager.findById("P003").getMedicalCondition());
    }
 
    @Test
    void deletePatient_removesPatientFromSystem() throws DuplicatePatientException, PatientNotFoundException {
        Patient p = new Patient("P004", "Kyle", "Pillay", 51, "Male", "Hypertension", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
 
        patientManager.deletePatient("P004");
 
        assertEquals(0, patientManager.getPatientCount());
        assertNull(patientManager.findById("P004"));
    }
 
    @Test
    void deletePatient_unknownId_throwsException() {
        assertThrows(PatientNotFoundException.class, () -> patientManager.deletePatient("P999"));
    }
 
    //  Bed Management 
 
    @Test
    void allocateBed_toAvailableBed_succeeds() throws BedNotAvailableException {
        ward.allocateBed("B01", "P001");
        assertFalse(ward.isBedAvailable("B01"));
    }
 
    @Test
    void allocateBed_toOccupiedBed_throwsException() throws BedNotAvailableException {
        ward.allocateBed("B01", "P001");
        assertThrows(BedNotAvailableException.class, () -> ward.allocateBed("B01", "P002"));
    }
 
    @Test
    void releaseBed_freesOccupiedBed() throws BedNotAvailableException {
        ward.allocateBed("B02", "P001");
        ward.releaseBed("B02");
        assertTrue(ward.isBedAvailable("B02"));
    }
 
    @Test
    void allocateBed_whenWardIsFull_throwsException() throws BedNotAvailableException {
        for (int i = 1; i <= 20; i++) {
            ward.allocateBed(String.format("B%02d", i), "P" + i);
        }
        assertTrue(ward.isFull());
        assertNull(ward.findFirstAvailableBed());
        assertThrows(BedNotAvailableException.class, () -> ward.allocateBed("B01", "P999"));
    }
 
    //  Sorting 
 
    @Test
    void sortBySurname_ordersPatientsAlphabetically() throws DuplicatePatientException {
        patientManager.registerPatient(new Patient("P010", "Zola", "Zungu", 30, "Male", "Cold", PatientCategory.OUTPATIENT));
        patientManager.registerPatient(new Patient("P011", "Amy", "Adams", 25, "Female", "Cough", PatientCategory.OUTPATIENT));
        patientManager.registerPatient(new Patient("P012", "Ben", "Botha", 40, "Male", "Fever", PatientCategory.OUTPATIENT));
 
        patientManager.sortBySurname();
 
        assertEquals("Adams", patientManager.getAllPatients().get(0).getLastName());
        assertEquals("Botha", patientManager.getAllPatients().get(1).getLastName());
        assertEquals("Zungu", patientManager.getAllPatients().get(2).getLastName());
    }
 
    @Test
    void sortByPatientId_ordersPatientsById() throws DuplicatePatientException {
        patientManager.registerPatient(new Patient("P020", "A", "A", 20, "M", "X", PatientCategory.OUTPATIENT));
        patientManager.registerPatient(new Patient("P005", "B", "B", 21, "F", "Y", PatientCategory.OUTPATIENT));
 
        patientManager.sortByPatientId();
 
        assertEquals("P005", patientManager.getAllPatients().get(0).getPatientId());
        assertEquals("P020", patientManager.getAllPatients().get(1).getPatientId());
    }
}
 
