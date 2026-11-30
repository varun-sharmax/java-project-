package model;

public class Owner extends Person {
    private String ownerId;

    public Owner() {
        super();
    }

    public Owner(String ownerId, String name, String phoneNumber, String address) {
        super(name, phoneNumber, address);
        this.ownerId = ownerId;
    }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    @Override
    public String toString() {
        return "Owner ID: " + ownerId + "\n" + super.toString();
    }
}
