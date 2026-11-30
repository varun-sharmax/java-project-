import java.time.LocalDate;
import java.util.Scanner;

import model.Owner;
import model.Pet;
import model.Vaccine;
import model.VaccinationRecord;

import enums.VaccinationStatus;

import service.OwnerService;
import service.PetService;
import service.VaccineService;
import service.VaccinationService;

import util.InputValidator;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        OwnerService ownerService = new OwnerService();
        PetService petService = new PetService(ownerService);
        VaccineService vaccineService = new VaccineService();
        VaccinationService vaccinationService =
                new VaccinationService(petService, vaccineService);
        InputValidator input = new InputValidator(scanner);

        System.out.println("==============================================");
        System.out.println("       PET VACCINATION SCHEDULE TRACKER");
        System.out.println("==============================================");
        System.out.println("CE-1 version - data is stored temporarily in memory.");

        boolean running = true;

        while (running) {
            System.out.println("\n=============== MAIN MENU ===============");
            System.out.println("1. Owner Management");
            System.out.println("2. Pet Management");
            System.out.println("3. Vaccine Management");
            System.out.println("4. Vaccination Management");
            System.out.println("5. Vaccination History");
            System.out.println("6. Project Statistics");
            System.out.println("0. Exit");

            int choice = input.readMenuChoice(0, 6);

            switch (choice) {
                case 1:
                    ownerMenu(input, ownerService);
                    break;
                case 2:
                    petMenu(input, petService, ownerService);
                    break;
                case 3:
                    vaccineMenu(input, vaccineService);
                    break;
                case 4:
                    vaccinationMenu(input, vaccinationService,
                            petService, vaccineService);
                    break;
                case 5:
                    historyMenu(input, vaccinationService);
                    break;
                case 6:
                    showStatistics(ownerService, petService,
                            vaccineService, vaccinationService);
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using Pet Vaccination Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
        System.out.println("Application closed. In-memory data will not be retained.");
    }

    private static void ownerMenu(InputValidator input, OwnerService ownerService) {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== OWNER MANAGEMENT ==========");
            System.out.println("1. Register Owner");
            System.out.println("2. Search Owner");
            System.out.println("3. Display All Owners");
            System.out.println("0. Back");

            int choice = input.readMenuChoice(0, 3);
            try {
                switch (choice) {
                    case 1:
                        Owner owner = new Owner(
                                input.readString("Owner ID: "),
                                input.readString("Owner name: "),
                                input.readPhoneNumber("10-digit phone number: "),
                                input.readString("Address: ")
                        );
                        ownerService.registerOwner(owner);
                        break;
                    case 2:
                        System.out.println(ownerService.searchOwner(
                                input.readString("Enter Owner ID: ")));
                        break;
                    case 3:
                        ownerService.displayAllOwners();
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void petMenu(InputValidator input, PetService petService,
                                OwnerService ownerService) {
        boolean back = false;
        while (!back) {
            System.out.println("\n=========== PET MANAGEMENT ===========");
            System.out.println("1. Register Pet");
            System.out.println("2. Search Pet");
            System.out.println("3. Display All Pets");
            System.out.println("4. Display Pets By Owner");
            System.out.println("0. Back");

            int choice = input.readMenuChoice(0, 4);
            try {
                switch (choice) {
                    case 1:
                        if (ownerService.getTotalOwners() == 0) {
                            System.out.println("Register an owner before registering a pet.");
                            break;
                        }
                        Pet pet = new Pet(
                                input.readString("Pet ID: "),
                                input.readString("Pet name: "),
                                input.readSpecies(),
                                input.readGender(),
                                input.readNonNegativeInt("Age in years: "),
                                input.readString("Breed: "),
                                input.readString("Owner ID: ")
                        );
                        petService.registerPet(pet);
                        break;
                    case 2:
                        System.out.println(petService.searchPet(
                                input.readString("Enter Pet ID: ")));
                        break;
                    case 3:
                        petService.displayAllPets();
                        break;
                    case 4:
                        petService.displayPetsByOwner(
                                input.readString("Enter Owner ID: "));
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void vaccineMenu(InputValidator input, VaccineService vaccineService) {
        boolean back = false;
        while (!back) {
            System.out.println("\n========= VACCINE MANAGEMENT =========");
            System.out.println("1. Add Vaccine");
            System.out.println("2. Search Vaccine");
            System.out.println("3. Display All Vaccines");
            System.out.println("4. Update Vaccine");
            System.out.println("0. Back");

            int choice = input.readMenuChoice(0, 4);
            try {
                switch (choice) {
                    case 1: {
                        Vaccine vaccine = readVaccine(input);
                        vaccineService.addVaccine(vaccine);
                        break;
                    }
                    case 2:
                        System.out.println(vaccineService.searchVaccine(
                                input.readString("Enter Vaccine ID: ")));
                        break;
                    case 3:
                        vaccineService.displayAllVaccines();
                        break;
                    case 4: {
                        String id = input.readString("Enter Vaccine ID to update: ");
                        vaccineService.searchVaccine(id);
                        Vaccine updated = readVaccineWithId(input, id);
                        vaccineService.updateVaccine(id, updated);
                        break;
                    }
                    case 0:
                        back = true;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static Vaccine readVaccine(InputValidator input) {
        return readVaccineWithId(input, input.readString("Vaccine ID: "));
    }

    private static Vaccine readVaccineWithId(InputValidator input, String id) {
        String name = input.readString("Vaccine name: ");
        System.out.println("Species this vaccine is for:");
        return new Vaccine(
                id,
                name,
                input.readSpecies(),
                input.readNonNegativeInt("Recommended age (months): "),
                input.readNonNegativeInt("Configured interval (days, 0 if not set): "),
                input.readString("Description: ")
        );
    }

    private static void vaccinationMenu(InputValidator input,
                                        VaccinationService vaccinationService,
                                        PetService petService,
                                        VaccineService vaccineService) {
        boolean back = false;
        while (!back) {
            System.out.println("\n======= VACCINATION MANAGEMENT =======");
            System.out.println("1. Record Completed Vaccination");
            System.out.println("2. Search Vaccination Record");
            System.out.println("3. Display All Vaccination Records");
            System.out.println("0. Back");

            int choice = input.readMenuChoice(0, 3);
            try {
                switch (choice) {
                    case 1:
                        if (petService.getTotalPets() == 0
                                || vaccineService.getTotalVaccines() == 0) {
                            System.out.println("Add at least one pet and one vaccine first.");
                            break;
                        }
                        String recordId = input.readString("Record ID: ");
                        String petId = input.readString("Pet ID: ");
                        String vaccineId = input.readString("Vaccine ID: ");
                        LocalDate date = input.readDate("Vaccination date");
                        String addNext = input.readString(
                                "Enter next-dose date? (Y/N): ");
                        LocalDate nextDate = null;
                        if (addNext.equalsIgnoreCase("Y")) {
                            nextDate = input.readDate("Next-dose date");
                        }

                        VaccinationRecord record = new VaccinationRecord(
                                recordId, petId, vaccineId, date, nextDate,
                                VaccinationStatus.COMPLETED
                        );
                        vaccinationService.recordVaccination(record);
                        if (record.getNextDoseDate() != null) {
                            System.out.println("Next dose date: " + record.getNextDoseDate());
                        } else {
                            System.out.println("Next dose date was not specified or calculated.");
                        }
                        break;
                    case 2:
                        System.out.println(vaccinationService.searchRecord(
                                input.readString("Enter Record ID: ")));
                        break;
                    case 3:
                        vaccinationService.displayAllRecords();
                        break;
                    case 0:
                        back = true;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void historyMenu(InputValidator input,
                                    VaccinationService vaccinationService) {
        System.out.println("\n========== VACCINATION HISTORY ==========");
        try {
            vaccinationService.displayPetHistory(
                    input.readString("Enter Pet ID: "));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showStatistics(OwnerService ownerService,
                                       PetService petService,
                                       VaccineService vaccineService,
                                       VaccinationService vaccinationService) {
        System.out.println("\n========== PROJECT STATISTICS ==========");
        System.out.println("Total Owners: " + ownerService.getTotalOwners());
        System.out.println("Total Pets: " + petService.getTotalPets());
        System.out.println("Total Vaccines: " + vaccineService.getTotalVaccines());
        System.out.println("Total Vaccination Records: "
                + vaccinationService.getTotalRecords());
        System.out.println("=========================================");
    }
}
