import java.util.Scanner;
class VehicleService {
    String name;
    String number;
    String vehicleType;
    String serviceType;
    double serviceAmount;
    double labourAmount;
    double totalAmount;
    VehicleService(String name, String number,
            String vehicleType, String serviceType,
            double serviceAmount, double labourAmount) {
        this.name = name;
        this.number = number;
        this.vehicleType = vehicleType;
        this.serviceType = serviceType;
        this.serviceAmount = serviceAmount;
        this.labourAmount = labourAmount;
    }
    void calculateTotal() {
        totalAmount = serviceAmount + labourAmount;
    }
    void displayBill() {
        System.out.println("\nvehicle service bill");
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + number);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Service Type: " + serviceType);
        System.out.println("Service Amount: " + serviceAmount);
        System.out.println("Labour Amount: " + labourAmount);
        System.out.println(" ");
        System.out.println("Total Amount   : " + totalAmount);
        System.out.println(" ");
    }
}
public class Service {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();
        VehicleService[] vehicles = new VehicleService[n];
        double highest = 0;
        int highestIndex = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Customer Details");
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Phone Number: ");
            String number = sc.nextLine();
            System.out.print("Enter Vehicle Type: ");
            String vehicleType = sc.nextLine();
            System.out.println("\n1. Major Service");
            System.out.println("2. Minor Service");
            System.out.print("Select Service: ");
            int choice = sc.nextInt();
            String serviceType;
            if (choice == 1) {
                serviceType = "Major";
            } else if (choice == 2) {
                serviceType = "Minor";
            } else {
                System.out.println("Invalid Service!");
                sc.close();
                return;
            }
            System.out.print("Enter Service Amount: ");
            double serviceAmount = sc.nextDouble();
            System.out.print("Enter Labour Amount: ");
            double labourAmount = sc.nextDouble();
            sc.nextLine();
            vehicles[i] = new VehicleService(
                name, number, vehicleType,
                serviceType, serviceAmount, labourAmount
            );
            vehicles[i].calculateTotal();
            vehicles[i].displayBill();
            if (i == 0 || vehicles[i].totalAmount > highest) {
                highest = vehicles[i].totalAmount;
                highestIndex = i;
            }
        }
        System.out.println("\nHIGHEST VEHICLE SERVICE");
        System.out.println("Customer Name : "+ vehicles[highestIndex].name);
        System.out.println("Vehicle Type  : "+ vehicles[highestIndex].vehicleType);
        System.out.println("Service Type  : "+ vehicles[highestIndex].serviceType);
        System.out.println("Highest Amount: " + highest);
        sc.close();
    }
}