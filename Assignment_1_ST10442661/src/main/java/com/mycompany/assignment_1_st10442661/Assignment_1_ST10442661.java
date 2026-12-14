/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment_1_st10442661;

import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class Assignment_1_ST10442661 {
    
    private static final Scanner kb = new Scanner(System.in);
    private static final PatientManager patientManager = new PatientManager();
    private static final Ward ward = new Ward();

    public static void main(String[] args) {
       
            boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Please Enter your choice: ");
 
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    searchPatient();
                    break;
                case 3:
                    updatePatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    patientManager.displayAllPatients();
                    break;
                case 6:
                    allocateBed();
                    break;
                case 7:
                    releaseBed();
                    break;
                case 8:
                    ward.displayWardLayout();
                    break;
                case 9:
                    ward.displayAvailableBeds();
                    break;
                case 10:
                    ward.displayOccupiedBeds();
                    break;
                case 11:
                    generateReports();
                    break;
                case 12:
                    sortMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
        kb.close();
    }
 
    private static void printMainMenu() {
        
        System.out.println("\n===== MediCare Hospital Ward System =====");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");
        System.out.println("11. Generate Reports");
        System.out.println("12. Sort Patients");
        System.out.println("0. Exit");
        
    }
 
    // ----- Patient Management (Feature 1) -----
 
    private static void registerPatient() {
        try {
            System.out.print("Patient ID: ");
            String id = kb.nextLine();
            System.out.print("First Name: ");
            String firstName = kb.nextLine();
            System.out.print("Last Name: ");
            String lastName = kb.nextLine();
            int age = readInt("Age: ");
            System.out.print("Gender: ");
            String gender = kb.nextLine();
            System.out.print("Medical Condition: ");
            String condition = kb.nextLine();
 
            System.out.println("Category:  1. Inpatient   2. Outpatient   3. Emergency");
            int catChoice = readInt("Choose category: ");
            PatientCategory category = PatientCategory.fromMenuOption(catChoice);
 
            Patient patient;
            if (category.requiresBed()) {
                int wardNumber = readInt("Ward Number: ");
                patient = new Inpatient(id, firstName, lastName, age, gender, condition, wardNumber);
            } else {
                patient = new Patient(id, firstName, lastName, age, gender, condition, category);
            }
 
            patientManager.registerPatient(patient);
            System.out.println("Patient registered successfully.");
 
        } catch (DuplicatePatientException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = kb.nextLine();
        Patient p = patientManager.findById(id);
        if (p == null) {
            System.out.println("No patient found with ID " + id);
        } else {
            p.displayDetails();
        }
    }
 
    private static void updatePatient() {
        try {
            System.out.print("Enter Patient ID to update: ");
            String id = kb.nextLine();
            Patient p = patientManager.getPatientOrThrow(id);
 
            System.out.print("New Medical Condition (leave blank to keep current): ");
            String condition = kb.nextLine();
            if (!condition.isBlank()) {
                p.setMedicalCondition(condition);
            }
 
            System.out.print("New Age (enter 0 to keep current): ");
            int age = Integer.parseInt(kb.nextLine().trim());
            if (age > 0) {
                p.setAge(age);
            }
 
            System.out.println("Patient updated successfully.");
        } catch (PatientNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Age must be a whole number - update cancelled.");
        }
    }
 
    private static void deletePatient() {
        try {
            System.out.print("Enter Patient ID to delete: ");
            String id = kb.nextLine();
            patientManager.deletePatient(id);
            System.out.println("Patient deleted successfully.");
        } catch (PatientNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    //  Bed Management (Feature 2) 
 
    private static void allocateBed() {
        try {
            System.out.print("Enter Patient ID: ");
            String id = kb.nextLine();
            Patient p = patientManager.getPatientOrThrow(id);
 
            if (!(p instanceof Inpatient)) {
                System.out.println("Only Inpatients may be allocated a bed.");
                return;
            }
            Inpatient inpatient = (Inpatient) p;
 
            if (inpatient.getBedNumber() != null) {
                System.out.println("This patient already occupies bed " + inpatient.getBedNumber());
                return;
            }
            if (ward.isFull()) {
                System.out.println("No beds available - the ward is full.");
                return;
            }
 
            String bedId = ward.findFirstAvailableBed();
            ward.allocateBed(bedId, inpatient.getPatientId());
            inpatient.setBedNumber(bedId);
            System.out.println("Bed " + bedId + " allocated to patient " + id);
 
        } catch (PatientNotFoundException | BedNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    private static void releaseBed() {
        try {
            System.out.print("Enter Patient ID: ");
            String id = kb.nextLine();
            Patient p = patientManager.getPatientOrThrow(id);
 
            if (!(p instanceof Inpatient) || ((Inpatient) p).getBedNumber() == null) {
                System.out.println("This patient does not currently occupy a bed.");
                return;
            }
            Inpatient inpatient = (Inpatient) p;
 
            ward.releaseBed(inpatient.getBedNumber());
            inpatient.setBedNumber(null);
            System.out.println("Bed released successfully.");
 
        } catch (PatientNotFoundException | BedNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    //  Reports (Feature 3) 
 
    private static void generateReports() {
        patientManager.displayAllPatients();
        ward.displayAvailableBeds();
        ward.displayOccupiedBeds();
        System.out.println("\n--- Summary ---");
        System.out.println("Total registered patients: " + patientManager.getPatientCount());
        System.out.println("Total occupied beds: " + ward.countOccupiedBeds() + " / " + ward.getTotalBeds());
        System.out.printf("Ward occupancy: %.1f%%%n", ward.occupancyPercentage());
    }
 
    private static void sortMenu() {
        System.out.println("1. Sort by Surname   2. Sort by Patient ID");
        int choice = readInt("Choose: ");
        if (choice == 1) {
            patientManager.sortBySurname();
        } else if (choice == 2) {
            patientManager.sortByPatientId();
        } else {
            System.out.println("Invalid option.");
            return;
        }
        patientManager.displayAllPatients();
    }
 
    //  Input helper 
 
    // Keeps asking until the user types a valid whole number.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(kb.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
