package service;

import java.util.ArrayList;
import java.util.HashMap;

import model.Pet;
import enums.PetSpecies;
import enums.Gender;
import exception.DuplicateIdException;
import exception.RecordNotFoundException;
import exception.InvalidPetException;

public class PetService {
    private ArrayList<Pet> petList;
    private HashMap<String, Pet> petMap;
    private OwnerService ownerService;

    public PetService(OwnerService ownerService) {
        this.ownerService = ownerService;
        petList = new ArrayList<>();
        petMap = new HashMap<>();
    }

    public void registerPet(Pet pet)
            throws DuplicateIdException, RecordNotFoundException, InvalidPetException {
        if (pet == null || pet.getPetId() == null || pet.getPetId().trim().isEmpty()
                || pet.getPetName() == null || pet.getPetName().trim().isEmpty()
                || pet.getSpecies() == null || pet.getGender() == null
                || pet.getBreed() == null || pet.getBreed().trim().isEmpty()
                || pet.getOwnerId() == null || pet.getOwnerId().trim().isEmpty()
                || pet.getAge() < 0) {
            throw new InvalidPetException("Invalid pet details. Check all fields and age.");
        }

        if (petMap.containsKey(pet.getPetId())) {
            throw new DuplicateIdException("Pet ID already exists.");
        }

        ownerService.searchOwner(pet.getOwnerId());

        petList.add(pet);
        petMap.put(pet.getPetId(), pet);
        System.out.println("Pet registered successfully.");
    }

    public Pet searchPet(String petId) throws RecordNotFoundException {
        Pet pet = petMap.get(petId);
        if (pet == null) {
            throw new RecordNotFoundException("Pet not found: " + petId);
        }
        return pet;
    }

    public void displayAllPets() {
        if (petList.isEmpty()) {
            System.out.println("No pets registered yet.");
            return;
        }
        for (int i = 0; i < petList.size(); i++) {
            System.out.println("\n--------------------");
            System.out.println(petList.get(i));
        }
    }

    public void displayPetsByOwner(String ownerId) throws RecordNotFoundException {
        ownerService.searchOwner(ownerId);
        boolean found = false;

        for (int i = 0; i < petList.size(); i++) {
            Pet pet = petList.get(i);
            if (pet.getOwnerId().equals(ownerId)) {
                System.out.println("\n--------------------");
                System.out.println(pet);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pets found for this owner.");
        }
    }

    public boolean isPetExists(String petId) {
        return petMap.containsKey(petId);
    }

    public int getTotalPets() {
        return petList.size();
    }
}
