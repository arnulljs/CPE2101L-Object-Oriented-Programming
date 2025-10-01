/*
============================================================================
FILE : Patient.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class to instantiate a patient object, along with useful classes.
COPYRIGHT : November 7, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 7, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public class Patient extends Person{
	
	private String idNum;
	
	/**
     * Default constructor that initializes a Patient object with an empty ID.
     * Calls the superclass constructor to initialize the name attribute.
     */
    public Patient() {
        super();
        idNum = "";
    }

    /**
     * Parameterized constructor that initializes a Patient object with the specified
     * name and ID number.
     * @param nameInput the name of the patient
     * @param idInput the ID number of the patient
     */
    public Patient(String nameInput, String idInput) {
        super(nameInput);
        idNum = idInput;
    }

    /**
     * Sets the ID number for the patient.
     * @param idInput the ID number to set for the patient
     */
    public void setID(String idInput) {
        idNum = idInput;
    }

    /**
     * Retrieves the ID number of the patient.
     * @return String representing the patient's ID number
     */
    public String getID() {
        return idNum;
    }

    /**
     * Checks if this patient has the same name as another patient.
     * The comparison is case-insensitive.
     * @param otherPatient the patient to compare names with
     * @return boolean - true if both patients have the same name, false otherwise
     */
    public boolean hasSameName(Patient otherPatient) {
        return this.name.equalsIgnoreCase(otherPatient.name);
    }
}