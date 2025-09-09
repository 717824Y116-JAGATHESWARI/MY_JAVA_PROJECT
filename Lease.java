package propertytenant;
import java.time.LocalDate;

public class Lease {
    private final int leaseId;
    private final int propertyId;
    private final int tenantId;
    private final LocalDate startDate;
    private LocalDate endDate;
    private String rentCycle; // Monthly/Yearly
    private String status; // Active/Terminated

    public Lease(int leaseId, int propertyId, int tenantId,
                 LocalDate startDate, LocalDate endDate, String rentCycle) {
        this.leaseId = leaseId;
        this.propertyId = propertyId;
        this.tenantId = tenantId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentCycle = rentCycle;
        this.status = "Active";
    }

    public int getLeaseId() { return leaseId; }
    public int getPropertyId() { return propertyId; }
    public int getTenantId() { return tenantId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getRentCycle() { return rentCycle; }
    public String getStatus() { return status; }

    public void terminateLease() {
        this.status = "Terminated";
        if (this.endDate == null) {
            this.endDate = LocalDate.now();
        }
    }

    @Override
    public String toString() {
        return "Lease{id=" + leaseId +
                ", propertyId=" + propertyId +
                ", tenantId=" + tenantId +
                ", start=" + startDate +
                ", end=" + (endDate == null ? "-" : endDate) +
                ", cycle=" + rentCycle +
                ", status=" + status + "}";
    }
}