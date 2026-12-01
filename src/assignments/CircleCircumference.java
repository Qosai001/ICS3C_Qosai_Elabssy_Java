package assignments;

import java.util.Scanner;

public class CircleCircumference {
	
    public static void main(String[] args) {
    	
        final double PI = 3.14;
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your radius:");
        int radius1 = input.nextInt();
       
        if (radius1 < 0) {
        	System.out.println("Negative radii are illegal"); 
        } else {
        	double circumference = 2 * PI * radius1;
        	System.out.println("Circumference: " + circumference);
        }

        input.close();
    }    
}





















