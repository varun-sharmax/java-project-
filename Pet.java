package model;

import enums.Gender;
import enums.PetSpecies;

public class Pet {
    private String petId;
    private String petName;
    private PetSpecies species;
    private Gender gender;
    private int age;
    private String breed;
    private String ownerId;

    public Pet() {
    }

    public Pet(String petId, String petName, PetSpecies species,
               Gender gender, int age, String breed, String ownerId) {
        this.petId = petId;
        this.petName = petName;
        this.species = species;
        this.gender = gender;
        this.age = age;
        this.breed = breed;
        this.ownerId = ownerId;
    }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }

    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }

    public PetSpecies getSpecies() { return species; }
    public void setSpecies(PetSpecies species) { this.species = species; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    @Override
    public String toString() {
        return "Pet ID: " + petId
                + "\nPet Name: " + petName
                + "\nSpecies: " + species
                + "\nGender: " + gender
                + "\nAge (years): " + age
                + "\nBreed: " + breed
                + "\nOwner ID: " + ownerId;
    }
}
