package com.bank;

import Entity.Customer;
import Service.BankService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bankService = new BankService();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("   BANK MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Register Customer");
            System.out.println("2. View Customer");
            System.out.println("3. View All Customers");
            System.out.println("4. Update Email");
            System.out.println("5. Update Phone");
            System.out.println("6. Delete Customer");
            System.out.println("7. Search By Email");
            System.out.println("8. Search By Phone");
            System.out.println("9. Total Customers");
            System.out.println("10. Exit");
            System.out.println("======================================");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n----- Register Customer -----");

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone : ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address : ");
                    String address = sc.nextLine();

                    bankService.createCustomer(
                            name,
                            email,
                            phone,
                            address);

                    break;

                case 2:

                    System.out.print("Enter Customer ID : ");

                    Long id = sc.nextLong();

                    Customer customer =
                            bankService.getCustomer(id);

                    if (customer != null) {
                        System.out.println(customer);
                    }

                    break;

                case 3:

                    bankService.viewAllCustomers();

                    break;

                case 4:

                    System.out.print("Enter Customer ID : ");
                    Long updateId = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Enter New Email : ");
                    String newEmail = sc.nextLine();

                    bankService.updateEmail(updateId, newEmail);

                    break;

                case 5:

                    System.out.print("Enter Customer ID : ");
                    Long phoneId = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Enter New Phone : ");
                    String newPhone = sc.nextLine();

                    bankService.updatePhone(phoneId, newPhone);

                    break;

                case 6:

                    System.out.print("Enter Customer ID : ");
                    Long deleteId = sc.nextLong();

                    bankService.deleteCustomer(deleteId);

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Enter Email : ");

                    String searchEmail = sc.nextLine();

                    bankService.searchCustomerByEmail(searchEmail);

                    break;

                case 8:

                    sc.nextLine();

                    System.out.print("Enter Phone : ");

                    String searchPhone = sc.nextLine();

                    bankService.searchCustomerByPhone(searchPhone);

                    break;

                case 9:

                    bankService.totalCustomers();

                    break;

                case 10:

                    System.out.println("\nThank You For Using Our Bank");

                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 10);

        sc.close();
    }
}
