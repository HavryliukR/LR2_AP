package ui;

import java.util.Scanner;

import model.Car;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Car[] cars = createCars(scanner);

        int choice;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Print cars by model");
            System.out.println("2. Print cars by model older than N years");
            System.out.println("3. Print cars by year with price greater than given");
            System.out.println("4. Print all cars");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next(); 
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter model: ");
                    String model = scanner.nextLine();
                    printByModel(cars, model);
                    break;
                case 2:
                    System.out.print("Enter model: ");
                    String model2 = scanner.nextLine();
                    System.out.print("Enter number of years: ");
                    int years = scanner.nextInt();
                    scanner.nextLine();
                    printModelByYear(cars, model2, years);
                    break;
                case 3:
                    System.out.print("Enter year: ");
                    int year = scanner.nextInt();
                    System.out.print("Enter minimum price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    printYearByPrice(cars, year, price);
                    break;
                case 4:
                    for (Car car : cars) {
                        System.out.println(car);
                        System.out.println("\n");
                    }
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    public static Car[] createCars(Scanner scanner) {
    System.out.print("How many cars do you want to add? ");
    int n = 0;

    while (true) {
        try {
            n = scanner.nextInt();
            scanner.nextLine(); 
            break;
        } catch (Exception e) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.nextLine(); 
        }
    }

    Car[] cars = new Car[n];

    for (int i = 0; i < n; i++) {
        System.out.println("\nEnter data for car #" + (i + 1));

        int id = 0;
        while (true) {
            try {
                System.out.print("Id: ");
                id = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.nextLine();
            }
        }

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Registration number: ");
        String regNum = scanner.nextLine();

        int year = 0;
        while (true) {
            try {
                System.out.print("Release year: ");
                year = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. Enter an integer year.");
                scanner.nextLine();
            }
        }

        double price = 0;
        while (true) {
            try {
                System.out.print("Price: ");
                price = scanner.nextDouble();
                scanner.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number (price).");
                scanner.nextLine();
            }
        }

        cars[i] = new Car(id, model, regNum, year, price);
    }

    return cars;
}


    public static void printByModel(Car[] arr, String modelToPrint) {
        for (Car car : arr) {
            if (car.getModel().equalsIgnoreCase(modelToPrint) ) {
                System.out.println(car);
            }
        }

    }

    public static void printYearByPrice(Car[] arr, int yearToPrint, double priceToPrint) {

        for (Car car : arr) {
            if (car.getYear() == yearToPrint) {
                if (car.getPrice() > priceToPrint) {
                    System.out.println(car);
                }
            }
        }

    }

    public static void printModelByYear(Car[] arr, String modelToPrint, int numOfYears) {
        for (Car car : arr) {
            if (car.getModel().equals(modelToPrint) ) {
                if (2025 - car.getYear() > numOfYears) {
                    System.out.println(car);
                }
            }
        }

    }

}