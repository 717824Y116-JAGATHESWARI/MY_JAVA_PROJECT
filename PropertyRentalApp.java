package propertytenant;
import java.time.LocalDate;
import java.util.Scanner;

public class PropertyRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        while (true) {
            System.out.println("\n--- Property Rental System ---");
            System.out.println("1. Add Property");
            System.out.println("2. Add Tenant");
            System.out.println("3. Create Lease");
            System.out.println("4. List Properties");
            System.out.println("5. List Tenants");
            System.out.println("6. List Leases");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter address: ");
                    String addr = sc.nextLine();
                    System.out.print("Enter type (Apartment/House): ");
                    String type = sc.nextLine();
                    System.out.print("Enter rent: ");
                    double rent = sc.nextDouble();
                    service.addProperty(addr, type, rent);
                    System.out.println("Property added!");
                    break;

                case 2:
                    System.out.print("Enter tenant name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter contact: ");
                    String contact = sc.nextLine();
                    System.out.print("Enter deposit: ");
                    double deposit = sc.nextDouble();
                    service.addTenant(name, contact, deposit);
                    System.out.println("Tenant added!");
                    break;

                case 3:
                    System.out.print("Enter propertyId: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter tenantId: ");
                    int tid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter start date (yyyy-mm-dd): ");
                    LocalDate start = LocalDate.parse(sc.nextLine());
                    System.out.print("Enter end date (yyyy-mm-dd): ");
                    LocalDate end = LocalDate.parse(sc.nextLine());
                    System.out.print("Enter rent cycle (Monthly/Yearly): ");
                    String cycle = sc.nextLine();
                    service.createLease(pid, tid, start, end, cycle);
                    System.out.println("Lease created!");
                    break;

                case 4:
                    service.listProperties();
                    break;
                case 5:
                    service.listTenants();
                    break;
                case 6:
                    service.listLeases();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
