/*
============================================================================
FILE : RectangleGUI.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : GUI JOptionPane version, Builds rectangle and gives area and perimeter
COPYRIGHT : September 16, 2024 
REVISION HISTORY
Date: 					By: 				Description:
September 16, 2024 		Arnold Najera 		Creation and testing, finalization and addition of comments
============================================================================
*/
package ajcn;
import javax.swing.*;

public class RectangleGUI{
	
	private double width;
	private double height;
	
	/**
	main function with bulk of the code
	@param String[] args
	@return void
	*/ 
	public static void main(String[] args) {
		
		RectangleGUI newRectangleGUI = new RectangleGUI();
		double area, perimeter;
		
		int choice = JOptionPane.showConfirmDialog(null,"Do you want to manually input the details?", "Rectangle", JOptionPane.YES_NO_CANCEL_OPTION);
		
		if (choice == JOptionPane.YES_OPTION) {
			newRectangleGUI.readInput();
			area=newRectangleGUI.getArea();
			perimeter=newRectangleGUI.getPerimeter();
			JOptionPane.showMessageDialog(null, "The Rectangle with:\nWidth: " + newRectangleGUI.width + "\nHeight: " + newRectangleGUI.height + "\n\nhas:\nArea: " + area + "\nPerimeter: " + perimeter, "Rectangle",  
                    JOptionPane.INFORMATION_MESSAGE);

		}else if (choice == JOptionPane.NO_OPTION){
			newRectangleGUI = new RectangleGUI(4, 40);
			area=newRectangleGUI.getArea();
			perimeter=newRectangleGUI.getPerimeter();
			JOptionPane.showMessageDialog(null, "The Rectangle with:\nWidth: " + newRectangleGUI.width + "\nHeight: " + newRectangleGUI.height + "\n\nhas:\nArea: " + area + "\nPerimeter: " + perimeter, "Rectangle",  
                    JOptionPane.INFORMATION_MESSAGE);
			newRectangleGUI = new RectangleGUI(3.5, 35.9);
			area=newRectangleGUI.getArea();
			perimeter=newRectangleGUI.getPerimeter();
			JOptionPane.showMessageDialog(null, "The Rectangle with:\nWidth: " + newRectangleGUI.width + "\nHeight: " + newRectangleGUI.height + "\n\nhas:\nArea: " + area + "\nPerimeter: " + perimeter, "Rectangle",  
                    JOptionPane.INFORMATION_MESSAGE);
		}else {
			JOptionPane.showMessageDialog(null, "Thank you for using my program."); 
		}
		
	}
	
	/**
	Reads input for width and height
	@return void
	*/ 
	public void readInput() {
		width = Double.parseDouble(JOptionPane.showInputDialog("Input width"));	
		height = Double.parseDouble(JOptionPane.showInputDialog("Input height"));	
		new RectangleGUI(width, height);
	}
	
	/**
	Constructor for rectangle with parameters
	@param double width, double height
	@return void
	*/ 
	public RectangleGUI(double width, double height) {
		this.width = width;
		this.height = height;	
	}
	
	/**
	Constructor for rectangle with no parameters
	*/ 
	public RectangleGUI() {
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