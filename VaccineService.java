package service;

import java.util.ArrayList;
import java.util.HashMap;

import model.Vaccine;
import exception.DuplicateIdException;
import exception.RecordNotFoundException;

public class VaccineService {
    private ArrayList<Vaccine> vaccineList;
    private HashMap<String, Vaccine> vaccineMap;

    public VaccineService() {
        vaccineList = new ArrayList<>();
        vaccineMap = new HashMap<>();
    }

    private void validateVaccine(Vaccine vaccine) {
        if (vaccine == null || vaccine.getVaccineId() == null
                || vaccine.getVaccineId().trim().isEmpty()
                || vaccine.getVaccineName() == null
                || vaccine.getVaccineName().trim().isEmpty()
                || vaccine.getSpecies() == null
                || vaccine.getDescription() == null
                || vaccine.getRecommendedAge() < 0
                || vaccine.getIntervalDays() < 0) {
            throw new IllegalArgumentException("Invalid vaccine details.");
        }
    }

    public void addVaccine(Vaccine vaccine) throws DuplicateIdException {
        validateVaccine(vaccine);

        if (vaccineMap.containsKey(vaccine.getVaccineId())) {
            throw new DuplicateIdException("Vaccine ID already exists.");
        }

        vaccineList.add(vaccine);
        vaccineMap.put(vaccine.getVaccineId(), vaccine);
        System.out.println("Vaccine added successfully.");
    }

    public Vaccine searchVaccine(String vaccineId) throws RecordNotFoundException {
        Vaccine vaccine = vaccineMap.get(vaccineId);
        if (vaccine == null) {
            throw new RecordNotFoundException("Vaccine not found: " + vaccineId);
        }
        return vaccine;
    }

    public void displayAllVaccines() {
        if (vaccineList.isEmpty()) {
            System.out.println("No vaccines added yet.");
            return;
        }
        for (int i = 0; i < vaccineList.size(); i++) {
            System.out.println("\n--------------------");
            System.out.println(vaccineList.get(i));
        }
    }

    public void updateVaccine(String vaccineId, Vaccine updated)
            throws RecordNotFoundException {
        Vaccine existing = searchVaccine(vaccineId);
        validateVaccine(updated);

        if (!vaccineId.equals(updated.getVaccineId())) {
            throw new IllegalArgumentException("Vaccine ID cannot be changed.");
        }

        existing.setVaccineName(updated.getVaccineName());
        existing.setSpecies(updated.getSpecies());
        existing.setRecommendedAge(updated.getRecommendedAge());
        existing.setIntervalDays(updated.getIntervalDays());
        existing.setDescription(updated.getDescription());

        System.out.println("Vaccine updated successfully.");
    }

    public boolean isVaccineExists(String vaccineId) {
        return vaccineMap.containsKey(vaccineId);
    }

    public int getTotalVaccines() {
        return vaccineList.size();
    }
}
