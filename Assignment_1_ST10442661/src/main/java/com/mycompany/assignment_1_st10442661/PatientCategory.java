/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;


/*
  Represents the three categories of patient handled by the ward.
  Demonstrates several enum methods (LU1: "Apply enum methods"):
   - values()   : iterate over every constant
   - ordinal()  : the constant's position (used by fromMenuOption)
   - valueOf()  : shown in PatientCategoryTest as an alternative lookup
   - a custom instance method, requiresBed()
 */

public enum PatientCategory {
    INPATIENT("Inpatient"),
    OUTPATIENT("Outpatient"),
    EMERGENCY("Emergency");
 
    private final String displayName;
 
    PatientCategory(String displayName) {
        this.displayName = displayName;
    }
 
    public String getDisplayName() {
        return displayName;
    }
 
    /**
     * Business rule from the brief: "Only Inpatients may be allocated
     * a hospital bed." Keeping the rule here (not scattered through the
     * menu code) is a small example of good OOP design.
     */
    public boolean requiresBed() {
        return this == INPATIENT;
    }
 
    /**
     * Converts a 1/2/3 menu choice into the matching constant.
     * Uses values() + ordinal() together.
     */
    public static PatientCategory fromMenuOption(int option) {
        PatientCategory[] all = PatientCategory.values();
        int index = option - 1;
        if (index < 0 || index >= all.length) {
            throw new IllegalArgumentException("Invalid category option: " + option);
        }
        return all[index];
    }
}
