// Program to calculate area of a rectangle

import java.util.Scanner;

public class AreaOfRectangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Scanner object for input
        
        System.out.print("Enter length: ");
        float length = sc.nextFloat(); // input length
        
        System.out.print("Enter breadth: ");
        float breadth = sc.nextFloat(); // input breadth
        
        float area = length * breadth; // calculating area
        
        System.out.println("Area of Rectangle = " + area); // output result
        
        sc.close();
    }
}
