import java.util.*;
import java.io.*;


public class EmergencyRoomSystem {

    static Scanner sc = new Scanner(System.in);

    static PriorityQueue<Patient> emergencyQueue =
            new PriorityQueue<>((a, b) -> b.severity - a.severity);

    static Queue<Patient> normalQueue = new LinkedList<>();
    static ArrayList<Patient> history = new ArrayList<>();
    static Stack<Patient> undoStack = new Stack<>();

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 8) {

            System.out.println("\n Emergency Room Patient Priority  System ");
            System.out.println("1. Add Patient");
            System.out.println("2. Treat Emergency Patient");
            System.out.println("3. Treat Normal Patient");
            System.out.println("4. Display Waiting Patients");
            System.out.println("5. Search Patient by ID");
            System.out.println("6. Display Treatment History");
            System.out.println("7. Undo Last Patient Entry");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    treatEmergency();
                    break;

                case 3:
                    treatNormal();
                    break;

                case 4:
                    displayWaiting();
                    break;

                case 5:
                    searchPatient();
                    break;

                case 6:
                    displayHistory();
                    break;

                case 7:
                    undoLast();
                    break;

                case 8:
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addPatient() {

        System.out.print("Enter patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter severity level (1-10): ");
        int severity = sc.nextInt();
        sc.nextLine();

        Patient p = new Patient(id, name, severity);

        if (severity >= 7) {
            emergencyQueue.add(p);
            System.out.println("Emergency patient added.");
            saveLog("Emergency patient added: " + p);
        } else {
            normalQueue.add(p);
            System.out.println("Normal patient added.");
            saveLog("Normal patient added: " + p);
        }

        undoStack.push(p);
    }

    static void treatEmergency() {

        if (emergencyQueue.isEmpty()) {
            System.out.println("No emergency patient waiting.");
        } else {
            Patient p = emergencyQueue.poll();
            history.add(p);

            System.out.println("Emergency patient treated: " + p);
            saveLog("Emergency patient treated: " + p);
        }
    }

    static void treatNormal() {

        if (normalQueue.isEmpty()) {
            System.out.println("No normal patient waiting.");
        } else {
            Patient p = normalQueue.poll();
            history.add(p);

            System.out.println("Normal patient treated: " + p);
            saveLog("Normal patient treated: " + p);
        }
    }

    static void displayWaiting() {

        System.out.println("\nEmergency Patients:");
        if (emergencyQueue.isEmpty()) {
            System.out.println("No emergency patients.");
        } else {
            for (Patient p : emergencyQueue) {
                System.out.println(p);
            }
        }

        System.out.println("\nNormal Patients:");
        if (normalQueue.isEmpty()) {
            System.out.println("No normal patients.");
        } else {
            for (Patient p : normalQueue) {
                System.out.println(p);
            }
        }
    }

    static void searchPatient() {

        System.out.print("Enter patient ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Patient p : emergencyQueue) {
            if (p.id == id) {
                System.out.println("Patient found in emergency queue: " + p);
                found = true;
            }
        }

        for (Patient p : normalQueue) {
            if (p.id == id) {
                System.out.println("Patient found in normal queue: " + p);
                found = true;
            }
        }

        for (Patient p : history) {
            if (p.id == id) {
                System.out.println("Patient found in treatment history: " + p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Patient not found.");
        }
    }

    static void displayHistory() {

        if (history.isEmpty()) {
            System.out.println("No treatment history available.");
        } else {
            System.out.println("\nTreatment History:");
            for (Patient p : history) {
                System.out.println(p);
            }
        }
    }

    static void undoLast() {

        if (undoStack.isEmpty()) {
            System.out.println("No patient entry to undo.");
        } else {
            Patient p = undoStack.pop();

            emergencyQueue.remove(p);
            normalQueue.remove(p);

            System.out.println("Last patient entry removed: " + p);
            saveLog("Undo last patient entry: " + p);
        }
    }

    static void saveLog(String text) {

        try {
            FileWriter fw = new FileWriter("hospital_log.txt", true);
            fw.write(text + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File error.");
        }
    }
}