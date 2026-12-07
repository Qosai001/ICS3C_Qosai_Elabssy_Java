package assignments;

import java.util.Scanner;

public class Hurricane {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the hurricane category (1-5): ");
        int category = input.nextInt();

        switch (category) {
            case 1:
                System.out.println("Category 1: 119 - 153 km/h");
                break;
            case 2:
                System.out.println("Category 2: 154 - 177 km/h");
                break;
            case 3:
                System.out.println("Category 3: 178 - 209 km/h");
                break;
            case 4:
                System.out.println("Category 4: 210 - 249 km/h");
                break;
            case 5:
                System.out.println("Category 5: greater than 249 km/h");
                break;
            default:
                System.out.println("Invalid category. Please enter a number from 1 to 5.");
                break;
        }

        input.close();
    }
}