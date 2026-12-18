
import java.util.ArrayList;
import java.util.Scanner;

class Medicine {
    int id;
    String name;
    double price;
    int quantity;

    Medicine(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println(id + " | " + name + " | Rs."
                + price + " | Stock: " + quantity);
    }
}

public class PharmacyManagementSystem {

    static ArrayList<Medicine> medicines = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addMedicines() {
        medicines.add(new Medicine(101, "Paracetamol", 20, 50));
        medicines.add(new Medicine(102, "Vitamin C", 40, 30));
        medicines.add(new Medicine(103, "Cough Syrup", 80, 20));
        medicines.add(new Medicine(104, "Antacid", 35, 25));
    }

    static void displayMedicines() {
        System.out.println("\nAvailable Medicines:");

        for (Medicine m : medicines) {
            m.display();
        }
    }

    static void addStock() {
        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();

        for (Medicine m : medicines) {
            if (m.id == id) {
                System.out.print("Enter Quantity to Add: ");
                int qty = sc.nextInt();

                if (qty <= 0) {
                    System.out.println("Invalid Quantity!");
                    return;
                }

                m.quantity += qty;
                System.out.println("Stock Updated Successfully!");
                return;
            }
        }

        System.out.println("Medicine Not Found!");
    }

    static void sellMedicine() {
        displayMedicines();

        System.out.print("\nEnter Medicine ID: ");
        int id = sc.nextInt();

        for (Medicine m : medicines) {
            if (m.id == id) {
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                if (qty <= 0) {
                    System.out.println("Invalid Quantity!");
                    return;
                }

                if (qty <= m.quantity) {
                    double total = qty * m.price;
                    m.quantity -= qty;

                    System.out.println("Sale Successful!");
                    System.out.println("Total Bill: Rs." + total);
                } else {
                    System.out.println("Insufficient Stock!");
                }

                return;
            }
        }

        System.out.println("Medicine Not Found!");
    }

    public static void main(String[] args) {

        addMedicines();

        int choice;

        do {
            System.out.println("\n===== PHARMACY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Medicines");
            System.out.println("2. Add Medicine Stock");
            System.out.println("3. Sell Medicine");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMedicines();
                    break;

                case 2:
                    addStock();
                    break;

                case 3:
                    sellMedicine();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
