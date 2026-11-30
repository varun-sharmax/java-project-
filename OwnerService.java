package service;

import java.util.ArrayList;
import java.util.HashMap;

import model.Owner;
import exception.DuplicateIdException;
import exception.RecordNotFoundException;

public class OwnerService {
    private ArrayList<Owner> ownerList;
    private HashMap<String, Owner> ownerMap;

    public OwnerService() {
        ownerList = new ArrayList<>();
        ownerMap = new HashMap<>();
    }

    public void registerOwner(Owner owner) throws DuplicateIdException {
        if (owner == null || owner.getOwnerId() == null
                || owner.getOwnerId().trim().isEmpty()) {
            throw new IllegalArgumentException("Owner details and ID are required.");
        }
        if (owner.getName() == null || owner.getName().trim().isEmpty()
                || owner.getPhoneNumber() == null
                || owner.getAddress() == null || owner.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("All owner fields are required.");
        }
        if (ownerMap.containsKey(owner.getOwnerId())) {
            throw new DuplicateIdException("Owner ID already exists.");
        }

        ownerList.add(owner);
        ownerMap.put(owner.getOwnerId(), owner);
        System.out.println("Owner registered successfully.");
    }

    public Owner searchOwner(String ownerId) throws RecordNotFoundException {
        Owner owner = ownerMap.get(ownerId);
        if (owner == null) {
            throw new RecordNotFoundException("Owner not found: " + ownerId);
        }
        return owner;
    }

    public void displayAllOwners() {
        if (ownerList.isEmpty()) {
            System.out.println("No owners registered yet.");
            return;
        }
        for (int i = 0; i < ownerList.size(); i++) {
            System.out.println("\n--------------------");
            System.out.println(ownerList.get(i));
        }
    }

    public boolean isOwnerExists(String ownerId) {
        return ownerMap.containsKey(ownerId);
    }

    public int getTotalOwners() {
        return ownerList.size();
    }
}
