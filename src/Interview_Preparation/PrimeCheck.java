package Interview_Preparation;

import java.util.Scanner;

import java.util.Scanner;

public class PrimeCheck {
	
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        if (num <= 1) {
            System.out.println(num + " is NOT a prime number.");
            return;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                System.out.println(num + " is NOT a prime number.");
                return;
            }
        }

        System.out.println(num + " is a prime number.");
    }
}

