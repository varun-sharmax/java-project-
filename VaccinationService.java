package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

import model.Pet;
import model.Vaccine;
import model.VaccinationRecord;
import enums.VaccinationStatus;
import exception.DuplicateIdException;
import exception.RecordNotFoundException;
import exception.InvalidVaccinationException;

public class VaccinationService {
    private ArrayList<VaccinationRecord> recordList;
    private HashMap<String, VaccinationRecord> recordMap;
    private PetService petService;
    private VaccineService vaccineService;

    public VaccinationService(PetService petService, VaccineService vaccineService) {
        this.petService = petService;
        this.vaccineService = vaccineService;
        recordList = new ArrayList<>();
        recordMap = new HashMap<>();
    }

    public void recordVaccination(VaccinationRecord record)
            throws DuplicateIdException, RecordNotFoundException,
                   InvalidVaccinationException {
        validateRecord(record);

        if (recordMap.containsKey(record.getRecordId())) {
            throw new DuplicateIdException("Vaccination record ID already exists.");
        }

        Pet pet = petService.searchPet(record.getPetId());
        Vaccine vaccine = vaccineService.searchVaccine(record.getVaccineId());

        if (pet.getSpecies() != vaccine.getSpecies()) {
            throw new InvalidVaccinationException(
                    "This vaccine is not registered for the selected pet species.");
        }

        // If the user does not enter a next-dose date, calculate it
        // from the interval configured in the vaccine catalogue.
        if (record.getNextDoseDate() == null && vaccine.getIntervalDays() > 0) {
            record.setNextDoseDate(
                    record.getVaccinationDate().plusDays(vaccine.getIntervalDays()));
        }

        recordList.add(record);
        recordMap.put(record.getRecordId(), record);
        System.out.println("Vaccination recorded successfully.");
    }

    private void validateRecord(VaccinationRecord record)
            throws InvalidVaccinationException {
        if (record == null || record.getRecordId() == null
                || record.getRecordId().trim().isEmpty()
                || record.getPetId() == null || record.getPetId().trim().isEmpty()
                || record.getVaccineId() == null || record.getVaccineId().trim().isEmpty()
                || record.getVaccinationDate() == null
                || record.getStatus() == null) {
            throw new InvalidVaccinationException("Required vaccination details are missing.");
        }

        if (record.getVaccinationDate().isAfter(LocalDate.now())) {
            throw new InvalidVaccinationException("Vaccination date cannot be in the future.");
        }

        if (record.getNextDoseDate() != null
                && record.getNextDoseDate().isBefore(record.getVaccinationDate())) {
            throw new InvalidVaccinationException(
                    "Next dose date cannot be earlier than vaccination date.");
        }

        if (record.getStatus() != VaccinationStatus.COMPLETED) {
            throw new InvalidVaccinationException(
                    "CE-1 records vaccinations that have already been completed.");
        }
    }

    public VaccinationRecord searchRecord(String recordId)
            throws RecordNotFoundException {
        VaccinationRecord record = recordMap.get(recordId);
        if (record == null) {
            throw new RecordNotFoundException("Vaccination record not found: " + recordId);
        }
        return record;
    }

    public void displayAllRecords() {
        if (recordList.isEmpty()) {
            System.out.println("No vaccination records available.");
            return;
        }
        for (int i = 0; i < recordList.size(); i++) {
            System.out.println("\n--------------------");
            System.out.println(recordList.get(i));
        }
    }

    public void displayPetHistory(String petId) throws RecordNotFoundException {
        petService.searchPet(petId);
        boolean found = false;

        for (int i = 0; i < recordList.size(); i++) {
            VaccinationRecord record = recordList.get(i);
            if (record.getPetId().equals(petId)) {
                System.out.println("\n--------------------");
                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vaccination history found for this pet.");
        }
    }

    public int getTotalRecords() {
        return recordList.size();
    }

    public boolean isRecordExists(String recordId) {
        return recordMap.containsKey(recordId);
    }
}
