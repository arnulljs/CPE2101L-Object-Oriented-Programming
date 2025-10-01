/*
============================================================================
FILE : Billing.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  A GUI-based Billing system that implements the Doctor, Person,
			   and Patient classes.
COPYRIGHT : November 7, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 7, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Billing extends JFrame{
	
	private Patient patient;
	private Doctor doctor;
	private double income;
	private ArrayList<Billing> billing = new ArrayList<>();

	private JTextField doctorField;
	private JTextField specialtyField;
	private JTextField feeField;
	private JTextField patientField;
	private JTextField idField;
	private JLabel incomeLabel;
	private JTextArea write;
	
	/**
    * Default constructor that initializes the GUI interface for the Billing program.
    */
   public Billing() {
       displayGUI();
   }

   /**
    * Parameterized constructor that creates a Billing object with specified
    * Patient and Doctor objects.
    * @param patientInput the Patient object for this billing record
    * @param doctorInput the Doctor object for this billing record
    */
   public Billing(Patient patientInput, Doctor doctorInput) {
       patient = patientInput;
       doctor = doctorInput;
   }

   /**
    * Sets the patient for this billing record.
    * @param patientInput the Patient object to set
    */
   public void setPatient(Patient patientInput) {
       patient = patientInput;
   }

   /**
    * Sets the doctor for this billing record.
    * @param doctorInput the Doctor object to set
    */
   public void setDoctor(Doctor doctorInput) {
       doctor = doctorInput;
   }

   /**
    * Retrieves the patient associated with this billing record.
    * @return Patient - the patient associated with this billing record
    */
   public Patient getPatient() {
       return patient;
   }

   /**
    * Retrieves the doctor associated with this billing record.
    * @return Doctor - the doctor associated with this billing record
    */
   public Doctor getDoctor() {
       return doctor;
   }

   /**
    * Returns the consultation fee of the associated doctor.
    * @return double - the doctor's consultation fee
    */
   public double returnBill() {
       return doctor.getFee();
   }

   /**
    * Initializes and displays the GUI interface for the Billing program.
    * Creates input fields for doctor and patient details, as well as buttons
    * for adding billing records and calculating total income.
    */
   public void displayGUI() {
       setTitle("Welcome to the Patient-Billing Program");
       setSize(1280, 480);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLayout(new BorderLayout());

       // Panel to hold input fields for doctor and patient information
       JPanel inputPanel = new JPanel(new GridLayout(6, 2));
       inputPanel.setBorder(BorderFactory.createTitledBorder("Input Information"));

       doctorField = new JTextField();
       specialtyField = new JTextField();
       feeField = new JTextField();
       patientField = new JTextField();
       idField = new JTextField();

       // Adding labels and fields for doctor and patient info
       inputPanel.add(new JLabel("Doctor's Name: "));
       inputPanel.add(doctorField);
       inputPanel.add(new JLabel("Doctor's Specialty: "));
       inputPanel.add(specialtyField);
       inputPanel.add(new JLabel("Doctor's Fee: "));
       inputPanel.add(feeField);
       inputPanel.add(new JLabel("Patient's Name: "));
       inputPanel.add(patientField);
       inputPanel.add(new JLabel("Patient's ID Number: "));
       inputPanel.add(idField);

       // Buttons for adding billing records and calculating income
       JButton billButton = new JButton("Add Billing Record");
       JButton incomeButton = new JButton("Calculate Doctor's Income");

       // Action listener for adding billing record
       billButton.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               billRecord();
           }
       });

       // Action listener for calculating total income
       incomeButton.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               totalIncome();
           }
       });

       inputPanel.add(billButton);
       inputPanel.add(incomeButton);

       // Text area and label for displaying billing records and income
       write = new JTextArea(20, 30);
       write.setEditable(false);
       write.setBorder(BorderFactory.createTitledBorder("Billing Records"));

       incomeLabel = new JLabel("Doctor's Total Calculated Income: PHP0.00");
       JPanel displayPanel = new JPanel(new BorderLayout());
       displayPanel.add(new JScrollPane(write), BorderLayout.CENTER);
       displayPanel.add(incomeLabel, BorderLayout.SOUTH);

       add(inputPanel, BorderLayout.WEST);
       add(displayPanel, BorderLayout.CENTER);

       setVisible(true);
   }

   /**
    * Creates a new billing record based on input fields in the GUI and
    * appends it to the list of billing records. Displays the record in the GUI.
    * Catches any NumberFormatException if the fee input is not a valid number.
    */
   public void billRecord() {
       try {
           // Retrieve input values for doctor and patient details
           String doctorName = doctorField.getText();
           String specialty = specialtyField.getText();
           double fee = Double.parseDouble(feeField.getText());
           String patientName = patientField.getText();
           String patientID = idField.getText();

           // Create new Doctor and Patient objects with input data
           Doctor newDoctor = new Doctor(doctorName, specialty, fee);
           Patient newPatient = new Patient(patientName, patientID);

           // Create a new billing record and add it to the list
           Billing newBilling = new Billing(newPatient, newDoctor);
           billing.add(newBilling);

           // Append billing record to the text area
           write.append("Doctor: " + doctorName + "\nDoctor's Specialty: " + specialty + "\n");
           write.append("Patient: " + patientName + "\nPatient ID: " + patientID + "\n");
           write.append("Consultation Fee: PHP" + fee + "\n\n");

           // Clear input fields
           flushInputs();

       } catch (NumberFormatException e) {
           JOptionPane.showMessageDialog(this, "Invalid visit fee input! Try again!", "Invalid Input!", JOptionPane.ERROR_MESSAGE);
       }
   }

   /**
    * Calculates the total income by summing the consultation fees from all
    * billing records and updates the income label in the GUI.
    */
   public void totalIncome() {
       income = 0.0;
       for (Billing billing : billing) {
           income += billing.returnBill();
       }
       incomeLabel.setText("Doctor's Total Calculated Income: PHP" + income);
   }

   /**
    * Clears the input fields in the GUI for doctor and patient information.
    */
   private void flushInputs() {
       doctorField.setText("");
       specialtyField.setText("");
       feeField.setText("");
       patientField.setText("");
       idField.setText("");
   }

   /**
    * Main method that initializes and launches the Billing program with the GUI interface.
    * @param args command-line arguments (not used)
    */
   public static void main(String[] args) {
       new Billing();
   }
}