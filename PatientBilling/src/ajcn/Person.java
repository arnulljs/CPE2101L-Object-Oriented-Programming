/*
============================================================================
FILE : Person.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class to instantiate a person object, along with useful classes.
COPYRIGHT : November 7, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 7, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public class Person{
	
	protected String name;

	 /**
     * Default constructor that initializes the Person with a default name.
     * Sets name to "No name yet".
     */
    public Person() {
        name = "No name yet";
    }

    /**
     * Parameterized constructor that initializes the Person with a specified name.
     * @param initialName the name to set for the person
     */
    public Person(String initialName) {
        name = initialName;
    }

    /**
     * Sets a new name for the person.
     * @param newName the name to set for the person
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Retrieves the name of the person.
     * @return String representing the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Displays the name of the person to the console.
     * Prints in the format "Name: [name]".
     */
    public void writeOutput() {
        System.out.println("Name: " + name);
    }

    /**
     * Checks if this person has the same name as another person.
     * The comparison is case-insensitive.
     * @param otherPerson the person to compare names with
     * @return boolean - true if both persons have the same name, false otherwise
     */
    public boolean hasSameName(Person otherPerson) {
        return this.name.equalsIgnoreCase(otherPerson.name);
    }
}