/*
============================================================================
FILE : RectangleDemo.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Demo version, Builds rectangle and gives area and perimeter
COPYRIGHT : September 16, 2024 
REVISION HISTORY
Date: 					By: 				Description:
September 16, 2024 		Arnold Najera 		Creation and testing, finalization and addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;

public class RectangleDemo{
	
	private double width;
	private double height;
	static Scanner keyboard = new Scanner(System.in);
	
	/**
	main function with bulk of the code
	@param String[] args
	@return void
	*/ 
	public static void main(String[] args) {
		
		RectangleDemo newRectangleDemo = new RectangleDemo();
		int choice;
		double area, perimeter;
		
		do {
			System.out.println("Do you want to manually input the details?\nPress 1 for Yes and 2 for No");
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input!");
				keyboard.next();
			}
			choice=keyboard.nextInt();
		}while(choice > 2 || choice < 1);
		
		if (choice == 1) {
			System.out.println("\n");
			newRectangleDemo.readInput();
			area=newRectangleDemo.getArea();
			perimeter=newRectangleDemo.getPerimeter();
			System.out.println("\nThe Rectangle with:\nWidth: " + newRectangleDemo.width + "\nHeight: " + newRectangleDemo.height + "\n\nhas:\nArea: " + area + "\nPerimeter: "+ perimeter);
		}
		else {
			newRectangleDemo = new RectangleDemo(4, 40);
			area=newRectangleDemo.getArea();
			perimeter=newRectangleDemo.getPerimeter();
			System.out.println("\nThe Rectangle with:\nWidth: " + newRectangleDemo.width + "\nHeight: " + newRectangleDemo.height + "\n\nhas:\nArea: " + area + "\nPerimeter: "+ perimeter + "\n");
			newRectangleDemo = new RectangleDemo(3.5, 35.9);
			area=newRectangleDemo.getArea();
			perimeter=newRectangleDemo.getPerimeter();
			System.out.println("The Rectangle with:\nWidth: " + newRectangleDemo.width + "\nHeight: " + newRectangleDemo.height + "\n\nhas:\nArea: " + area + "\nPerimeter: "+ perimeter);
		}
		
	}
	
	/**
	Reads input for width and height
	@return void
	*/ 
	public void readInput() {
		System.out.print("Input width:");
		keyboard.nextLine(); 
		width=keyboard.nextDouble();
		
		System.out.print("Input height:");
		height=keyboard.nextDouble();	
		
		new RectangleDemo(width, height);
	}
	
	/**
	Constructor for rectangle with parameters
	@param double width, double height
	*/ 
	public RectangleDemo(double width, double height) {
		this.width = width;
		this.height = height;	
	}
	
	/**
	Constructor for rectangle with no parameters
	*/ 
	public RectangleDemo() {
		width = 1.0;
		height = 1.0;
	}
	
	/**
	Method for setting width
	@param double newWidth
	@return void
	*/ 
	public void setWidth(double newWidth) {
		width = newWidth;	
	}
	
	/**
	Method for setting height
	@param double newHeight
	@return void
	*/
	public void setHeight(double newHeight) {
		height = newHeight;		
	}
	
	/**
	Method for getting width
	@return double width
	*/
	public double getWidth() {
		return width;
	}
	
	/**
	Method for getting height
	@return double height
	*/
	public double getHeight() {
		return height;
	}
	
	/**
	Method for getting and calculating area
	@return double area
	*/
	public double getArea() {
		
		return (width*height);
	}
	
	/**
	Method for getting and calculating perimeter
	@return double perimeter
	*/
	public double getPerimeter() {
		
		return (2*(width+height));
	}


}