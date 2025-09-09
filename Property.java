package propertytenant;

public class Property {
    private final int propertyId;
    private String address;
    private String type; // "Apartment" or "House"
    private double rent;
    private String status; // "Available", "Rented"

    public Property(int propertyId, String address, String type, double rent) {
        this.propertyId = propertyId;
        this.address = address;
        this.type = type;
        this.rent = rent;
        this.status = "Available";
    }

    public int getPropertyId() { return propertyId; }
    public String getAddress() { return address; }
    public String getType() { return type; }
    public double getRent() { return rent; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public void listProperty() {
        System.out.printf("Property #%d | %s | %s | Rent: %.2f | Status: %s%n",
                propertyId, address, type, rent, status);
    }

    public boolean leaseProperty() {
        if (status.equals("Available")) {
            status = "Rented";
            return true;
        }
        return false;
    }

    public void terminateLease() {
        status = "Available";
    }
}