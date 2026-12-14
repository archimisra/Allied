import dao.AlliedDao;
import db.DatabaseConnection;
import model.Bed;
import model.BloodRequest;
import threads.EmergencyQueue;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();
        AlliedDao dao = new AlliedDao();
        EmergencyQueue eq = new EmergencyQueue();
        Scanner sc = new Scanner(System.in);

        // Seed initial data if empty
        if (dao.getBeds().isEmpty()) {
            dao.addBed(new Bed(1, "City Trauma Center", "Sector 17", 3, 1.8));
            dao.addBed(new Bed(2, "Lifeline Hospital", "Sector 35", 0, 4.5));
        }

        while (true) {
            System.out.println("\n--- PROJECT ALLIED : EMERGENCY DASHBOARD ---");
            System.out.println("1. Role Login (Security / Admin & User)");
            System.out.println("2. SOS Hero Search (Nearest ICU & Ambulance Dispatch)");
            System.out.println("3. Beds & Oxygen Live Updates (Streams & JDBC)");
            System.out.println("4. Blood Network & Donor Matching");
            System.out.println("5. Medicine Bank (Inspection & Audit Log)");
            System.out.println("6. Exit");
            System.out.print("Select option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String user = sc.nextLine();
                    System.out.print("Enter role (Admin/Citizen): ");
                    String role = sc.nextLine();
                    System.out.println("[Access Granted] Logged in as " + role + " (" + user + ")");
                    break;

                case 2:
                    System.out.print("Enter emergency details for SOS: ");
                    String details = sc.nextLine();
                    try {
                        eq.produce(details);
                        Thread.sleep(300);
                        eq.consume(); // Triggers thread dispatcher
                    } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                    break;

                case 3:
                    List<Bed> sortedBeds = dao.getBeds().stream()
                            .filter(b -> b.getAvailableIcu() > 0)
                            .sorted((b1, b2) -> Double.compare(b1.getDistanceKm(), b2.getDistanceKm()))
                            .collect(Collectors.toList());
                    System.out.println("\n--- Nearest Available Beds (Stream API) ---");
                    sortedBeds.forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Enter required blood group (e.g., O+): ");
                    String bg = sc.nextLine();
                    dao.addBloodRequest(new BloodRequest(bg));
                    System.out.println("[Match Found & Saved] Verified donor request logged for blood group " + bg);
                    break;

                case 5:
                    try (FileWriter fw = new FileWriter("allied_audit_log.txt", true)) {
                        fw.write("Medicine bank audit checked at " + java.time.LocalDateTime.now() + "\n");
                        System.out.println("[File Handling] Medicine audit written to allied_audit_log.txt successfully.");
                    } catch (IOException e) { System.out.println("Logging error."); }
                    break;

                case 6:
                    System.out.println("Exiting Allied. Stay safe.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 6.");
            }
        }
    }
}