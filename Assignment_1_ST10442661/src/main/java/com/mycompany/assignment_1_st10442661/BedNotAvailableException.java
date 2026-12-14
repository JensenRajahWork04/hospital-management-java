/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment_1_st10442661;


/*
  Thrown when a bed cannot be allocated or released, e.g. it does
  not exist, is already occupied, or is already free.
  Also used, indirectly, when the whole ward is full (every bed
  lookup in that state fails for the same reason).
 */
public class BedNotAvailableException extends Exception {
    public BedNotAvailableException(String message) {
        super(message);
    }
}