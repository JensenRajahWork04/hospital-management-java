/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;

import java.util.Arrays;

/*
  Manages the ward's 20 beds as a 4 x 5 two-dimensional array
  (Feature 2). Each cell stores either null (free) or the Patient ID
  of the Inpatient currently occupying that bed.
 
  Bed labels B01..B20 are generated from the row/column position,
  matching the layout given in the brief:
    B01 B02 B03 B04 B05
    B06 B07 B08 B09 B10
    ...
 */
public class Ward {
 
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BEDS = ROWS * COLS;
 
    private String[][] beds;
 
    public Ward() {
        beds = new String[ROWS][COLS];
        // Explicitly populate every row with "no patient" (null).
        // Demonstrates use of the Arrays class (LU1) even though the
        // default value would already be null.
        for (String[] row : beds) {
            Arrays.fill(row, null);
        }
    }
 
    /** Converts a (row, col) position into its bed label, e.g. (0,0) -> "B01". */
    private String bedLabel(int row, int col) {
        int number = row * COLS + col + 1;
        return String.format("B%02d", number);
    }
 
    /** Finds the [row, col] for a bed label, or null if it doesn't exist. */
    private int[] locateBed(String bedId) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (bedLabel(r, c).equalsIgnoreCase(bedId)) {
                    return new int[] { r, c };
                }
            }
        }
        return null;
    }
 
    public boolean isBedAvailable(String bedId) {
        int[] pos = locateBed(bedId);
        return pos != null && beds[pos[0]][pos[1]] == null;
    }
 
    public void allocateBed(String bedId, String patientId) throws BedNotAvailableException {
        int[] pos = locateBed(bedId);
        if (pos == null) {
            throw new BedNotAvailableException("Bed " + bedId + " does not exist.");
        }
        if (beds[pos[0]][pos[1]] != null) {
            throw new BedNotAvailableException("Bed " + bedId + " is already occupied.");
        }
        beds[pos[0]][pos[1]] = patientId;
    }
 
    public void releaseBed(String bedId) throws BedNotAvailableException {
        int[] pos = locateBed(bedId);
        if (pos == null || beds[pos[0]][pos[1]] == null) {
            throw new BedNotAvailableException("Bed " + bedId + " is not currently occupied.");
        }
        beds[pos[0]][pos[1]] = null;
    }
 
    /** Returns the first free bed's label, or null if the ward is full. */
    public String findFirstAvailableBed() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] == null) {
                    return bedLabel(r, c);
                }
            }
        }
        return null;
    }
 
    public boolean isFull() {
        return findFirstAvailableBed() == null;
    }
 
    public int getTotalBeds() {
        return TOTAL_BEDS;
    }
 
    /** Accumulates a total by scanning the two-dimensional array. */
    public int countOccupiedBeds() {
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null) {
                    count++;
                }
            }
        }
        return count;
    }
 
    public double occupancyPercentage() {
        return (countOccupiedBeds() * 100.0) / TOTAL_BEDS;
    }
 
    public void displayWardLayout() {
        System.out.println("\n--- Ward Layout (O = Occupied, . = Available) ---");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                String marker = (beds[r][c] == null) ? "." : "O";
                System.out.print(bedLabel(r, c) + "[" + marker + "] ");
            }
            System.out.println();
        }
    }
 
    public void displayAvailableBeds() {
        System.out.println("\n--- Available Beds ---");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] == null) {
                    System.out.print(bedLabel(r, c) + "  ");
                }
            }
        }
        System.out.println();
    }
 
    public void displayOccupiedBeds() {
        System.out.println("\n--- Occupied Beds ---");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null) {
                    System.out.println(bedLabel(r, c) + " -> Patient " + beds[r][c]);
                }
            }
        }
    }
}
 