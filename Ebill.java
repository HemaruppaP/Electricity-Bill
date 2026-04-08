import java.util.Scanner;

class ElectricityBill {

    private String customerName;
    private int unitsConsumed;
    private double billAmount;

    // Constructor 
    ElectricityBill(String name, int units) {
        customerName = name;
        unitsConsumed = units;
    }

    // Method to calculate bill using tariff slabs
    public void calculateBill() {
        if (unitsConsumed <= 100) {
            billAmount = unitsConsumed * 1.5;
        } 
        else if (unitsConsumed <= 300) {
            billAmount = (100 * 1.5) + (unitsConsumed - 100) * 2.5;
        } 
        else if (unitsConsumed <= 500) {
            billAmount = (100 * 1.5) + (200 * 2.5) + (unitsConsumed - 300) * 4;
        } 
        else {
            billAmount = (100 * 1.5) + (200 * 2.5) + (200 * 4) + (unitsConsumed - 500) * 6;
        }

        // Additional surcharge
        if (billAmount > 1000) {
            billAmount += billAmount * 0.10; // 10% surcharge
        }
    }

    // Display bill details
    public void displayBill() {
        System.out.println("\n------ Electricity Bill ------");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Total Bill    : " + billAmount);
        System.out.println("------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        ElectricityBill bill = new ElectricityBill(name, units);
        bill.calculateBill();
        bill.displayBill();

        sc.close();
    }
}