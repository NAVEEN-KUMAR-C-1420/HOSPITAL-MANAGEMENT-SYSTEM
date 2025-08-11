import hospital.Doctor;
import hospital.Patient;
import hospital.Storage;

import java.util.*;

public class Hospital {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Hospital Management System!");
        System.out.println("Enter 1 to start:");
        if (sc.nextInt() != 1) {
            System.out.println("Please enter 1 to start! Restart the program.");
            return;
        }

        while (true) {
            System.out.println("\nUSER LOGIN:");
            System.out.println("1. Doctor");
            System.out.println("2. Patient");
            System.out.println("3. Exit");
            System.out.print("Choose your role: ");
            int role = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (role == 1) {
                doctorMenu(sc);
            } else if (role == 2) {
                patientMenu(sc);
            } else if (role == 3) {
                System.out.println("Exiting system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }

    private static void patientMenu(Scanner sc) {
        while (true) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Get All Patient Data");
            System.out.println("3. Get a Particular Patient Data");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    if (Storage.isDataAvailable(contact)) {
                        System.out.println("Patient already exists!");
                        break;
                    }
                    System.out.print("Age: ");
                    String age = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    Patient p = new Patient(name, contact, address, age);
                    if (Storage.addPatient(contact, p)) {
                        System.out.println("Patient added successfully!");
                    }
                    break;

                case 2:
                    if (adminLogin(sc)) {
                        HashMap<String, Patient> patientData = Storage.getPatients();
                        System.out.println("---- Patient Records ----");
                        for (Map.Entry<String, Patient> e : patientData.entrySet()) {
                            System.out.printf("%s | %s | %s\n", e.getValue().name, e.getValue().age, e.getKey());
                        }
                    } else {
                        System.out.println("Access denied!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Patient Contact: ");
                    String id = sc.nextLine();
                    if (Storage.isDataAvailable(id)) {
                        Patient pat = Storage.getPatientData(id);
                        System.out.printf("%s | %s | %s\n", pat.name, pat.age, pat.contact);
                    } else {
                        System.out.println("No data found!");
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void doctorMenu(Scanner sc) {
        while (true) {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. Get All Doctor Data");
            System.out.println("3. Get a Particular Doctor Data");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    if (Storage.isDoctorAvailable(contact)) {
                        System.out.println("Doctor already exists!");
                        break;
                    }
                    System.out.print("Speciality: ");
                    String special = sc.nextLine();
                    System.out.print("Available Time: ");
                    String available = sc.nextLine();
                    Doctor d = new Doctor(name, special, available, contact);
                    if (Storage.addDoctor(contact, d)) {
                        System.out.println("Doctor added successfully!");
                    }
                    break;

                case 2:
                    if (adminLogin(sc)) {
                        HashMap<String, Doctor> doctorData = Storage.getdoctor();
                        System.out.println("---- Doctor Records ----");
                        for (Map.Entry<String, Doctor> e : doctorData.entrySet()) {
                            System.out.printf("%s | %s | %s | %s\n", e.getValue().name, e.getValue().Special, e.getValue().Available, e.getKey());
                        }
                    } else {
                        System.out.println("Access denied!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Doctor Contact: ");
                    String id = sc.nextLine();
                    if (Storage.isDoctorAvailable(id)) {
                        Doctor doc = Storage.getDoctorData(id);
                        System.out.printf("%s | %s | %s | %s\n", doc.name, doc.Special, doc.Available, doc.contact);
                    } else {
                        System.out.println("No data found!");
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static boolean adminLogin(Scanner sc) {
        System.out.print("Enter Admin ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Password: ");
        int pass = sc.nextInt();
        sc.nextLine();
        return id == 7 && pass == 7;
    }
}
