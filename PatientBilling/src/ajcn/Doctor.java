/*
============================================================================
FILE : Doctor.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class to instantiate a doctor object, along with useful classes.
COPYRIGHT : November 7, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 7, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public class Doctor extends Person{
	
	private String specialty;
    private double fee;

    /**
     * Default constructor that initializes a Doctor object with empty specialty
     * and a fee of 0.00. Calls the superclass constructor to initialize the name attribute.
     */
    public Doctor() {
        super();
        specialty = "";
        fee = 0.00;
    }

    /**
     * Parameterized constructor that initializes a Doctor object with the specified
     * name, specialty, and fee.
     * @param nameInput the name of the doctor
     * @param specialtyInput the specialty of the doctor
     * @param feeInput the consultation fee of the doctor
     */
    public Doctor(String nameInput, String specialtyInput, double feeInput) {
        super(nameInput);
        specialty = specialtyInput;
        fee = feeInput;
    }

    /**
     * Sets the specialty of the doctor.
     * @param specialtyInput the specialty to set for the doctor
     */
    public void setSpecialty(String specialtyInput) {
        specialty = specialtyInput;
    }

    /**
     * Sets the consultation fee for the doctor.
     * @param feeInput the fee to set for the doctor
     */
    public void setFee(double feeInput) {
        fee = feeInput;
    }

    /**
     * Retrieves the specialty of the doctor.
     * @return String representing the doctor's specialty
     */
    public String getSpecialty() {
        return specialty;
    }

    /**
     * Retrieves the consultation fee of the doctor.
     * @return double representing the doctor's consultation fee
     */
    public double getFee() {
        return fee;
    }

    /**
     * Checks if this doctor has the same name as another doctor.
     * The comparison is case-insensitive.
     * @param otherDoctor the doctor to compare names with
     * @return boolean - true if both doctors have the same name, false otherwise
     */
    public boolean hasSameName(Doctor otherDoctor) {
        return this.name.equalsIgnoreCase(otherDoctor.name);
    }
}