/**
 * UC3_InventoryManagementApp.java
 * 
 * Demonstrates centralized inventory management using HashMap.
 * Shows booking and releasing rooms while maintaining single source of truth.
 * 
 * @author BookMyStay Development Team
 * @version 1.0
 */

public class UC3_InventoryManagementApp {

    public static void main(String[] args) {
        System.out.println("\n========================================");
        System.out.println("  Centralized Inventory Management");
        System.out.println("========================================");

        // Initialize the inventory system
        RoomInventory inventory = new RoomInventory();

        // Display initial inventory state
        System.out.println("\n--- Initial Inventory ---");
        inventory.displayInventory();

        // Perform booking operations
        System.out.println("--- Booking Operations ---");
        System.out.println("Booking 2 Single Rooms...");
        inventory.bookRoom("Single Room");
        inventory.bookRoom("Single Room");
        System.out.println("Booking 3 Double Rooms...");
        inventory.bookRoom("Double Room");
        inventory.bookRoom("Double Room");
        inventory.bookRoom("Double Room");
        System.out.println("Booking 1 Suite Room...");
        inventory.bookRoom("Suite Room");

        // Display inventory after bookings
        System.out.println("\n--- Inventory After Bookings ---");
        inventory.displayInventory();

        // Perform release operations
        System.out.println("--- Release Operations ---");
        System.out.println("Releasing 1 Double Room...");
        inventory.releaseRoom("Double Room");
        System.out.println("Releasing 1 Suite Room...");
        inventory.releaseRoom("Suite Room");

        // Display final inventory state
        System.out.println("\n--- Final Inventory State ---");
        inventory.displayInventory();

        System.out.println("========================================\n");
    }
}