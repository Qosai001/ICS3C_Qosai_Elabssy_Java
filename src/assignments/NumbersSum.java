package assignments;

import java.util.Scanner;

public class NumbersSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int maxNumber = input.nextInt();

        int count = 1;
        int sum = 0;

        while (count <= maxNumber) {
            System.out.println(count);
            sum += count;
            count++;
        }

        System.out.println("Sum: " + sum);

        input.close();
}}