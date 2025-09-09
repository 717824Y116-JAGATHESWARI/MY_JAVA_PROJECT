package propertytenant;

import java.time.LocalDate;
import java.util.*;

public class RentalService {
    private int propertySeq = 1000;
    private int tenantSeq = 2000;
    private int leaseSeq = 3000;

    private Map<Integer, Property> properties = new LinkedHashMap<>();
    private Map<Integer, Tenant> tenants = new LinkedHashMap<>();
    private Map<Integer, Lease> leases = new LinkedHashMap<>();

    public Property addProperty(String address, String type, double rent) {
        int id = ++propertySeq;
        Property p = new Property(id, address, type, rent);
        properties.put(id, p);
        return p;
    }

    public Tenant addTenant(String name, String contact, double deposit) {
        int id = ++tenantSeq;
        Tenant t = new Tenant(id, name, contact, deposit);
        tenants.put(id, t);
        return t;
    }

    public Lease createLease(int propertyId, int tenantId,
                             LocalDate start, LocalDate end, String cycle) {
        Property p = properties.get(propertyId);
        Tenant t = tenants.get(tenantId);

        if (p == null || t == null) {
            throw new IllegalArgumentException("Invalid property or tenant ID");
        }

        if (!p.leaseProperty()) {
            throw new IllegalStateException("Property not available");
        }

        int id = ++leaseSeq;
        Lease l = new Lease(id, propertyId, tenantId, start, end, cycle);
        leases.put(id, l);
        t.addActiveLease(id);
        return l;
    }

    public void listProperties() {
        System.out.println("=== Properties ===");
        for (Property p : properties.values()) {
            p.listProperty();
        }
    }

    public void listTenants() {
        System.out.println("=== Tenants ===");
        for (Tenant t : tenants.values()) {
            System.out.printf("Tenant #%d | %s | Contact: %s | Deposit: %.2f%n",
                    t.getTenantId(), t.getName(), t.getContact(), t.getDeposit());
        }
    }

    public void listLeases() {
        System.out.println("=== Leases ===");
        for (Lease l : leases.values()) {
            System.out.println(l);
        }
    }
}