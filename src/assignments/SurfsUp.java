package assignments;

import java.util.Scanner;

public class SurfsUp {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter your wave height : ");
		int waveHeight = input.nextInt();
		
		if (waveHeight >= 6) {
			System.out.println("Great day for surfing!");
		} else {
			System.out.println("Waves are too small today.");
		}
		
		input.close();
	}

}