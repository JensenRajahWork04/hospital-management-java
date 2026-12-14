/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;


import java.util.ArrayList;

/*
  Owns the master list of patients (Feature 1) and the sorting
  logic required for the reports (Feature 3). Uses an ArrayList
  rather than a fixed array so the register/delete operations
  don't need any manual array-resizing code.
 */
public class PatientManager {
 
    private ArrayList<Patient> patients;
 
    public PatientManager() {
        patients = new ArrayList<>();
    }
 
    public void registerPatient(Patient patient) throws DuplicatePatientException {
        if (findById(patient.getPatientId()) != null) {
            throw new DuplicatePatientException(
                    "Patient ID " + patient.getPatientId() + " already exists.");
        }
        patients.add(patient);
    }
 
    public Patient findById(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }
        return null;
    }
 
    // Same lookup as findById, but throws instead of returning null - handy for update/delete/allocate flows. 
    public Patient getPatientOrThrow(String patientId) throws PatientNotFoundException {
        Patient p = findById(patientId);
        if (p == null) {
            throw new PatientNotFoundException("No patient found with ID " + patientId);
        }
        return p;
    }
 
    public void deletePatient(String patientId) throws PatientNotFoundException {
        Patient p = getPatientOrThrow(patientId);
        patients.remove(p);
    }
 
    public int getPatientCount() {
        return patients.size();
    }
 
    public ArrayList<Patient> getAllPatients() {
        return patients;
    }
 
    public void displayAllPatients() {
        System.out.println("\n--- Registered Patients ---");
        System.out.printf("%-8s %-12s %-12s %-4s %-8s %-20s %-10s%n",
                "ID", "First Name", "Last Name", "Age", "Gender", "Condition", "Category");
        for (Patient p : patients) {
            p.displayDetails();
        }
    }
 
    /*
      Sorts patients by surname using Bubble Sort (LU1 algorithm),
      applied in place on the ArrayList.
     */
    public void sortBySurname() {
        int n = patients.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                String surnameA = patients.get(j).getLastName();
                String surnameB = patients.get(j + 1).getLastName();
                if (surnameA.compareToIgnoreCase(surnameB) > 0) {
                    Patient temp = patients.get(j);
                    patients.set(j, patients.get(j + 1));
                    patients.set(j + 1, temp);
                }
            }
        }
    }
 
    /*
      Sorts patients by Patient ID using Insertion Sort - shown here
      as the second LU1 sorting algorithm, so both are represented
      across the two sort options rather than reusing Bubble Sort twice.
     */
    public void sortByPatientId() {
        int n = patients.size();
        for (int i = 1; i < n; i++) {
            Patient key = patients.get(i);
            int j = i - 1;
            while (j >= 0 && patients.get(j).getPatientId().compareToIgnoreCase(key.getPatientId()) > 0) {
                patients.set(j + 1, patients.get(j));
                j--;
            }
            patients.set(j + 1, key);
        }
    }
}
 