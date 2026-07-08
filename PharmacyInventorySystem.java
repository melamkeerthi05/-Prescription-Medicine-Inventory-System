import java.util.*;
import java.io.*;

/* ============================================================
   PRESCRIPTION & MEDICINE INVENTORY MANAGEMENT SYSTEM
   A small console-based Java project demonstrating:
   - Enums
   - Comparable (sorting custom objects)
   - File Handling (saving records to a .txt file)
   - Generics (basic use)
   - Exception handling (IOException)
   ============================================================ */

// ---------- ENUM ----------
// Fixed set of possible medicine categories - safer than plain strings.
enum MedicineCategory {
    TABLET, SYRUP, INJECTION, OINTMENT
}

// ---------- CLASS implementing Comparable ----------
// Comparable lets us sort a list of Medicine objects using Collections.sort().
class Medicine implements Comparable<Medicine> {
    private String name;
    private MedicineCategory category;
    private int stock;
    private double price;

    public Medicine(String name, MedicineCategory category, int stock, double price) {
        this.name = name;
        this.category = category;
        this.stock = stock;
        this.price = price;
    }

    // Defines the "natural order" - here, sorted by stock ascending
    // (so low-stock medicines show up first, useful for reordering).
    @Override
    public int compareTo(Medicine other) {
        return Integer.compare(this.stock, other.stock);
    }

    public boolean isLowStock() {
        return stock < 10;
    }

    @Override
    public String toString() {
        return name + " | " + category + " | Stock: " + stock + " | Price: Rs." + price;
    }

    public String toFileFormat() {
        return name + "," + category + "," + stock + "," + price;
    }
}

// ---------- PRESCRIPTION CLASS ----------
class Prescription {
    private String patientName;
    private List<String> medicinesPrescribed;

    public Prescription(String patientName) {
        this.patientName = patientName;
        this.medicinesPrescribed = new ArrayList<>();
    }

    public void addMedicine(String medicineName) {
        medicinesPrescribed.add(medicineName);
    }

    public void printPrescription() {
        System.out.println("Prescription for " + patientName + ": " + medicinesPrescribed);
    }
}

// ---------- MAIN CLASS ----------
public class PharmacyInventorySystem {

    // Generic method: works for any list of Comparable items, not just Medicine.
    // Demonstrates basic generics usage.
    public static <T extends Comparable<T>> void sortAndPrint(List<T> list) {
        Collections.sort(list);
        for (T item : list) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        List<Medicine> inventory = new ArrayList<>();
        inventory.add(new Medicine("Paracetamol", MedicineCategory.TABLET, 50, 2.5));
        inventory.add(new Medicine("Cough Syrup", MedicineCategory.SYRUP, 5, 60.0));
        inventory.add(new Medicine("Insulin", MedicineCategory.INJECTION, 8, 350.0));
        inventory.add(new Medicine("Antiseptic Cream", MedicineCategory.OINTMENT, 20, 45.0));

        System.out.println("---- Inventory (sorted by stock, low to high) ----");
        sortAndPrint(inventory);

        System.out.println("\n---- Low Stock Alert ----");
        for (Medicine m : inventory) {
            if (m.isLowStock()) {
                System.out.println("LOW STOCK: " + m);
            }
        }

        // Prescription example
        System.out.println("\n---- Prescription ----");
        Prescription pres = new Prescription("Ravi");
        pres.addMedicine("Paracetamol");
        pres.addMedicine("Cough Syrup");
        pres.printPrescription();

        // ---------- FILE HANDLING ----------
        // Saves the inventory to a text file so data isn't lost when the program ends.
        String fileName = "inventory.txt";
        try {
            FileWriter writer = new FileWriter(fileName);
            for (Medicine m : inventory) {
                writer.write(m.toFileFormat() + System.lineSeparator());
            }
            writer.close();
            System.out.println("\nInventory saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

        // Reading it back to prove it was saved correctly.
        System.out.println("\n---- Reading Back From File ----");
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
