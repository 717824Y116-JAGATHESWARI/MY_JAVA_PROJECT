package propertytenant;
import java.util.ArrayList;
import java.util.List;

public class Tenant {
    private final int tenantId;
    private String name;
    private String contact;
    private double deposit;
    private List<Integer> activeLeases = new ArrayList<>();

    public Tenant(int tenantId, String name, String contact, double deposit) {
        this.tenantId = tenantId;
        this.name = name;
        this.contact = contact;
        this.deposit = deposit;
    }

    public int getTenantId() { return tenantId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public double getDeposit() { return deposit; }
    public List<Integer> getActiveLeases() { return activeLeases; }

    public void addActiveLease(int leaseId) {
        activeLeases.add(leaseId);
    }

    public void removeActiveLease(int leaseId) {
        activeLeases.remove(Integer.valueOf(leaseId));
    }
}
