package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import enums.Gender;
import enums.PetSpecies;

public class InputValidator {
    private Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public int readNonNegativeInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= 0) {
                    return value;
                }
                System.out.println("Value cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    public int readPositiveInt(String message) {
        while (true) {
            int value = readNonNegativeInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    public String readPhoneNumber(String message) {
        while (true) {
            String phone = readString(message);
            if (phone.matches("[0-9]{10}")) {
                return phone;
            }
            System.out.println("Enter a valid 10-digit phone number.");
        }
    }

    public int readMenuChoice(int min, int max) {
        while (true) {
            System.out.print("Enter your choice: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Choose a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number.");
            }
        }
    }

    public LocalDate readDate(String message) {
        while (true) {
            System.out.print(message + " (YYYY-MM-DD): ");
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Example: 2026-11-29");
            }
        }
    }

    public PetSpecies readSpecies() {
        PetSpecies[] values = PetSpecies.values();
        while (true) {
            System.out.println("Select Species:");
            for (int i = 0; i < values.length; i++) {
                System.out.println((i + 1) + ". " + values[i]);
            }
            int choice = readMenuChoice(1, values.length);
            return values[choice - 1];
        }
    }

    public Gender readGender() {
        Gender[] values = Gender.values();
        while (true) {
            System.out.println("Select Gender:");
            for (int i = 0; i < values.length; i++) {
                System.out.println((i + 1) + ". " + values[i]);
            }
            int choice = readMenuChoice(1, values.length);
            return values[choice - 1];
        }
    }
}
