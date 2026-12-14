/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;


/*
  An Inpatient is a Patient who additionally occupies a ward bed.
  Demonstrates:
   - extending a class (Feature 4)
   - calling the superclass constructor with super()
   - overriding displayDetails()
 */
public class Inpatient extends Patient {

    private int wardNumber;
    private String bedNumber; // null until a bed is allocated

    public Inpatient(String patientId, String firstName, String lastName, int age,
                      String gender, String medicalCondition, int wardNumber) {
        // Category is always INPATIENT for this subclass - no need to ask for it twice.
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = null;
    }

    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    /**
     * Extends (rather than replaces) the superclass behaviour:
     * it calls Patient's own displayDetails() first, then adds
     * the extra ward/bed line underneath.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        String bedInfo = (bedNumber == null) ? "Not allocated" : bedNumber;
        System.out.printf("         -> Ward: %-4d Bed: %-6s%n", wardNumber, bedInfo);
    }
}
