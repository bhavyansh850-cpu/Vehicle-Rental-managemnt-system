import java.util.*;

public class Main {
    private static final Scanner sc=new Scanner(System.in);
    private static final VehicleManager manager=new VehicleManager();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       VEHICLE MANAGEMENT SYSTEM");
        System.out.println("======================================");
        while(true) {
            menu();
            int choice=readInt("Enter your choice: ");
            switch(choice) {
                case 1 -> addVehicle();
                case 2 -> showVehicles();
                case 3 -> searchVehicle();
                case 4 -> updateVehicle();
                case 5 -> deleteVehicle();
                case 6 -> rentVehicle();
                case 7 -> returnVehicle();
                case 8 -> showRentals();
                case 9 -> { System.out.println("Thank you for using the system!"); return; }
                default -> System.out.println("Invalid choice. Please select 1-9.");
            }
            System.out.println();
        }
    }
    private static void menu() {
        System.out.println("\\n--------------- MAIN MENU ---------------");
        System.out.println("1. Add Vehicle");
        System.out.println("2. View All Vehicles");
        System.out.println("3. Search Vehicle");
        System.out.println("4. Update Vehicle");
        System.out.println("5. Delete Vehicle");
        System.out.println("6. Rent Vehicle");
        System.out.println("7. Return Vehicle");
        System.out.println("8. View Rental Records");
        System.out.println("9. Exit");
        System.out.println("-----------------------------------------");
    }
    private static String read(String prompt) {
        System.out.print(prompt); return sc.nextLine().trim();
    }
    private static int readInt(String prompt) {
        while(true) { try { return Integer.parseInt(read(prompt)); }
            catch(NumberFormatException e){System.out.println("Please enter a valid whole number.");} }
    }
    private static double readDouble(String prompt) {
        while(true) { try { double d=Double.parseDouble(read(prompt)); if(d>0) return d; }
            catch(NumberFormatException ignored){} System.out.println("Enter an amount greater than zero."); }
    }
    private static void addVehicle() {
        System.out.println("\\n--- Add Vehicle ---");
        String id=read("Vehicle ID: ");
        String type=read("Type (Car/Bike/Bus/Truck): ");
        String brand=read("Brand: "), model=read("Model: "), number=read("Registration number: ");
        double rate=readDouble("Daily rental rate (Rs.): ");
        if(manager.addVehicle(new Vehicle(id,type,brand,model,number,rate)))
            System.out.println("Vehicle added successfully.");
        else System.out.println("Vehicle ID or registration number already exists.");
    }
    private static void showVehicles() {
        System.out.println("\\n--- Vehicle List ---");
        if(manager.getVehicles().isEmpty()){System.out.println("No vehicles registered.");return;}
        System.out.println("ID      | TYPE     | BRAND        | MODEL        | REGISTRATION  | DAILY RATE | STATUS");
        for(Vehicle v:manager.getVehicles()) System.out.println(v);
    }
    private static void searchVehicle() {
        String key=read("Enter vehicle ID or registration number: ");
        Vehicle v=manager.findById(key);
        if(v==null) v=manager.findByNumber(key);
        if(v==null) System.out.println("Vehicle not found.");
        else {System.out.println("ID      | TYPE     | BRAND        | MODEL        | REGISTRATION  | DAILY RATE | STATUS");System.out.println(v);}
    }
    private static void updateVehicle() {
        String id=read("Enter vehicle ID to update: ");
        Vehicle v=manager.findById(id);
        if(v==null){System.out.println("Vehicle not found.");return;}
        if(v.isRented()){System.out.println("Return the vehicle before updating it.");return;}
        String type=read("New type: "),brand=read("New brand: "),model=read("New model: ");
        String number=read("New registration number: "); double rate=readDouble("New daily rate (Rs.): ");
        System.out.println(manager.updateVehicle(id,type,brand,model,number,rate)?"Vehicle updated.":"Update failed. Registration number may already exist.");
    }
    private static void deleteVehicle() {
        String id=read("Enter vehicle ID to delete: ");
        System.out.println(manager.deleteVehicle(id)?"Vehicle deleted.":"Cannot delete: vehicle not found or currently rented.");
    }
    private static void rentVehicle() {
        showVehicles();
        String id=read("Enter available vehicle ID: ");
        String customer=read("Customer name: "),phone=read("Customer phone: ");
        int days=readInt("Number of rental days: ");
        Rental r=manager.rentVehicle(id,customer,phone,days);
        if(r==null) System.out.println("Rental failed. Check vehicle ID, availability and rental days.");
        else System.out.printf("Vehicle rented successfully! Rental ID: %s | Estimated charge: Rs.%.2f%n",r.getRentalId(),r.getFinalCharge());
    }
    private static void returnVehicle() {
        String id=read("Enter rental ID (e.g. R1): ");
        Rental r=manager.returnVehicle(id);
        if(r==null) System.out.println("Active rental not found.");
        else System.out.printf("Vehicle returned successfully. Rental charge: Rs.%.2f%n",r.getFinalCharge());
    }
    private static void showRentals() {
        System.out.println("\\n--- Rental Records ---");
        if(manager.getRentals().isEmpty()){System.out.println("No rental records.");return;}
        System.out.println("RENTAL   | VEHICLE | CUSTOMER           | PHONE        | ISSUE DATE | DAYS  | CHARGE    | STATUS");
        for(Rental r:manager.getRentals()) System.out.println(r);
    }
}
