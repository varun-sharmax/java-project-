package model;

import enums.PetSpecies;

public class Vaccine {
    private String vaccineId;
    private String vaccineName;
    private PetSpecies species;
    private int recommendedAge; // months
    private int intervalDays;
    private String description;

    public Vaccine() {
    }

    public Vaccine(String vaccineId, String vaccineName, PetSpecies species,
                   int recommendedAge, int intervalDays, String description) {
        this.vaccineId = vaccineId;
        this.vaccineName = vaccineName;
        this.species = species;
        this.recommendedAge = recommendedAge;
        this.intervalDays = intervalDays;
        this.description = description;
    }

    public String getVaccineId() { return vaccineId; }
    public void setVaccineId(String vaccineId) { this.vaccineId = vaccineId; }

    public String getVaccineName() { return vaccineName; }
    public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }

    public PetSpecies getSpecies() { return species; }
    public void setSpecies(PetSpecies species) { this.species = species; }

    public int getRecommendedAge() { return recommendedAge; }
    public void setRecommendedAge(int recommendedAge) { this.recommendedAge = recommendedAge; }

    public int getIntervalDays() { return intervalDays; }
    public void setIntervalDays(int intervalDays) { this.intervalDays = intervalDays; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Vaccine ID: " + vaccineId
                + "\nVaccine Name: " + vaccineName
                + "\nFor Species: " + species
                + "\nRecommended Age: " + recommendedAge + " months"
                + "\nConfigured Dose Interval: " + intervalDays + " days"
                + "\nDescription: " + description;
    }
}
