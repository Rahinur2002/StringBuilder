package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your full name: ");
        String name = scanner.nextLine();

        System.out.println("Billing Address: ");
        String billingAddress = scanner.nextLine();

        System.out.println("Billing city: ");
        String billingCity = scanner.nextLine();

        System.out.println("Billing state: ");
        String billingState = scanner.nextLine();

        System.out.println("Billing zip: ");
        String billingZip = scanner.nextLine();

        System.out.println("Shipping street: ");
        String shippingStreet = scanner.nextLine();

        System.out.println("Shipping state");
        String shippingState = scanner.nextLine();

        System.out.println("Shipping city");
        String shippingCity = scanner.nextLine();

        System.out.println("Shipping zip");
        String shippingZip = scanner.nextLine();

        StringBuilder addressString = new StringBuilder();
        addressString.append(name).append("\n\n");

    }
}
