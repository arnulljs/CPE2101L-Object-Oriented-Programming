package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Person extends Application {
    
    private TextField nameField1;
    private TextField ageField1;
    private TextField nameField2;
    private TextField ageField2;
    private Label resultLabel;
    private int age;
    private String name;
    
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Person Comparison");

        // Create a grid layout for the UI
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(10);
        grid.setHgap(10);

        // Labels and text fields for Person 1
        Label nameLabel1 = new Label("Person 1 Name:");
        grid.add(nameLabel1, 0, 0);
        nameField1 = new TextField();
        grid.add(nameField1, 1, 0);

        Label ageLabel1 = new Label("Person 1 Age:");
        grid.add(ageLabel1, 0, 1);
        ageField1 = new TextField();
        grid.add(ageField1, 1, 1);

        // Labels and text fields for Person 2
        Label nameLabel2 = new Label("Person 2 Name:");
        grid.add(nameLabel2, 0, 2);
        nameField2 = new TextField();
        grid.add(nameField2, 1, 2);

        Label ageLabel2 = new Label("Person 2 Age:");
        grid.add(ageLabel2, 0, 3);
        ageField2 = new TextField();
        grid.add(ageField2, 1, 3);

        // Button to compare persons
        Button compareButton = new Button("Compare");
        grid.add(compareButton, 1, 4);

        // Result label
        resultLabel = new Label();
        grid.add(resultLabel, 0, 5, 2, 1);

        compareButton.setOnAction(e -> comparePersons());

        // Set the scene and show the stage
        Scene scene = new Scene(grid, 400, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void comparePersons() {
        // Get input values
        String name1 = nameField1.getText();
        int age1 = Integer.parseInt(ageField1.getText());
        String name2 = nameField2.getText();
        int age2 = Integer.parseInt(ageField2.getText());

        // Create Person objects
        Person p1 = new Person();
        p1.setName("name1");
        p1.setAge(21);

        Person p2 = new Person();
        p2.setName("name2");
        p2.setAge(20);

        // Build result string based on comparisons
        StringBuilder result = new StringBuilder();

        if (p1.isEqual(p2)) {
            result.append("The two people are equal.\n");
        } else {
            result.append("The two people are not equal.\n");
        }

        if (p1.isNameEqual(p2)) {
            result.append("The two people have the same name.\n");
        } else {
            result.append("The two people do not have the same name.\n");
        }

        if (p1.isAgeEqual(p2)) {
            result.append("The two people have the same age.\n");
        } else {
            result.append("The two people are not the same age.\n");
        }

        if (p1.isOlder(p2)) {
            result.append("Person 1 is older than Person 2.\n");
        } else {
            result.append("Person 2 is older than Person 1.\n");
        }
    }  
        public void setName(String newName) {	
        		name = newName;
        	}
        	
        public void setAge(int newAge) {
        		age = newAge;
        	}
        	
        public String getName() {	
        		return name;
        	}
        	
        public int getAge() {	
        		return age;
        	}
        	
        public boolean isEqual(Person testObj) {
        		if (name == testObj.name && age == testObj.age) {
        			return true;
        		}
        		else {
        			return false;
        		}	
        	}
        	
        	public boolean isNameEqual(Person testObj) {		
        		if (name == testObj.name) {
        			return true;
        		}
        		else {
        			return false;
        		}
        	}
        	
        	public boolean isAgeEqual(Person testObj) {	
        		if (age == testObj.age) {
        			return true;
        		}
        		else {
        			return false;
        		}
        	}
        	
        	public boolean isOlder(Person testObj) {		
        		if (age > testObj.age) {
        			return true;
        		}
        		else {
        			return false;
        		}
        	}
        	
        	public boolean isYounger(Person testObj) {	
        		if (age < testObj.age) {
        			return true;
        		}
        		else {
        			return false;
        		}
        	}
    }


/*package application;



public class Person{
	
	private String name;
	private int age;
	
	public static void main(String[] args) {
		
		Person p1 = new Person();
		Person p2 = new Person();
		
		p1.setName("Arnold");
		p1.setAge(20);
		
		p2.setName("Joseph");
		p2.setAge(21);
		
		if(p1.isEqual(p2)) {
			System.out.println("The two people are equal.");
		}
		else {
			System.out.println("The two people are not equal.");
		}
		if (p1.isNameEqual(p2)) {
			System.out.println("The two people have the same name");
		}
		else {
			System.out.println("The two people do not have the same name.");
		}
		if (p1.isAgeEqual(p2)) {
			System.out.println("The two people have the same age.");
		}
		else {
			System.out.println("The two people are not the same age.");
		}
		if(p1.isOlder(p2)) {
			System.out.println("Person 1 is older than person 2");
		}
		else {
			System.out.println("Person 2 is older than person 1.");
		}
		if(p1.isYounger(p2)) {
			System.out.println("Person 1 is younger than person 2");
		}
		else {
			System.out.println("Person 2 is younger than person 1.");
		}
		
	}
	
	public void readInput() {	
		
	}
	public void setName(String newName) {	
		name = newName;
	}
	
	public void setAge(int newAge) {
		age = newAge;
	}
	
	public String getName() {	
		return name;
	}
	
	public int getAge() {	
		return age;
	}
	
	public boolean isEqual(Person testObj) {
		if (name == testObj.name && age == testObj.age) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public boolean isNameEqual(Person testObj) {		
		if (name == testObj.name) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isAgeEqual(Person testObj) {	
		if (age == testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isOlder(Person testObj) {		
		if (age > testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isYounger(Person testObj) {	
		if (age < testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
}
*/