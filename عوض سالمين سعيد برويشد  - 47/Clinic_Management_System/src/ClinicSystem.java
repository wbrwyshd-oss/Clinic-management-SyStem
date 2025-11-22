/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author G.B1
 *
 */
// ClinicSystem.java
import java.util.Scanner;

public class ClinicSystem {
    static Scanner input = new Scanner(System.in);

    // Maximum number of patients, doctors, appointments
    static int MAX_PATIENTS = 100;
    static int MAX_DOCTORS = 100;
    static int MAX_APPOINTMENTS = 100;

    static Patient[] patients = new Patient[MAX_PATIENTS];
    static Doctor[] doctors = new Doctor[MAX_DOCTORS];
    static Appointment[] appointments = new Appointment[MAX_APPOINTMENTS];

    static int patientCount = 0;
    static int doctorCount = 0;
    static int appointmentCount = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Clinic Management System =====");
            System.out.println("1. Add New Patient");
            System.out.println("2. Add New Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Show All Patients");
            System.out.println("5. Show All Doctors");
            System.out.println("6. Show All Appointments");
            System.out.println("7. Search by Name");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> addDoctor();
                case 3 -> addAppointment();
                case 4 -> showPatients();
                case 5 -> showDoctors();
                case 6 -> showAppointments();
                case 7 -> searchByName();
                case 8 -> System.out.println("Thank you for using Clinic System!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 8);
    }

    // Add a new patient
    static void addPatient() {
        if (patientCount >= MAX_PATIENTS) {
            System.out.println("Cannot add more patients.");
            return;
        }
        System.out.print("Enter patient name: ");
        String name = input.nextLine();
        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Enter phone: ");
        String phone = input.nextLine();
        System.out.print("Enter disease: ");
        String disease = input.nextLine();

        Patient p = new Patient(name, age, phone, disease);
        patients[patientCount++] = p;
        System.out.println("Patient added successfully!");
    }

    // Add a new doctor
    static void addDoctor() {
        if (doctorCount >= MAX_DOCTORS) {
            System.out.println("Cannot add more doctors.");
            return;
        }
        System.out.print("Enter doctor name: ");
        String name = input.nextLine();
        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Enter phone: ");
        String phone = input.nextLine();

        Doctor d = new Doctor(name, age, phone);
        doctors[doctorCount++] = d;
        System.out.println("Doctor added successfully!");
    }

    // Schedule a new appointment
    static void addAppointment() {
        if (patientCount == 0 || doctorCount == 0) {
            System.out.println("Add patients and doctors first!");
            return;
        }
        if (appointmentCount >= MAX_APPOINTMENTS) {
            System.out.println("Cannot add more appointments.");
            return;
        }

        System.out.print("Enter patient name: ");
        String pname = input.nextLine();
        Patient selectedPatient = null;
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getName().equalsIgnoreCase(pname)) {
                selectedPatient = patients[i];
                break;
            }
        }
        if (selectedPatient == null) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.print("Enter doctor name: ");
        String dname = input.nextLine();
        Doctor selectedDoctor = null;
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].getName().equalsIgnoreCase(dname)) {
                selectedDoctor = doctors[i];
                break;
            }
        }
        if (selectedDoctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter appointment date (yyyy-mm-dd): ");
        String date = input.nextLine();
        System.out.print("Enter appointment time (e.g., 10:00 AM): ");
        String time = input.nextLine();

        // Check for conflicts
        for (int i = 0; i < appointmentCount; i++) {
            Appointment a = appointments[i];
            if (a.getDoctor().equals(selectedDoctor) &&
                a.getDate().equals(date) &&
                a.getTime().equals(time)) {
                System.out.println("Doctor already has an appointment at that time!");
                return;
            }
        }

        Appointment ap = new Appointment(selectedPatient, selectedDoctor, date, time);
        appointments[appointmentCount++] = ap;
        System.out.println("Appointment scheduled successfully!");
    }

    static void showPatients() {
        if (patientCount == 0) System.out.println("No patients found.");
        else {
            for (int i = 0; i < patientCount; i++) patients[i].displayInfo();
        }
    }

    static void showDoctors() {
        if (doctorCount == 0) System.out.println("No doctors found.");
        else {
            for (int i = 0; i < doctorCount; i++) doctors[i].displayInfo();
        }
    }

    static void showAppointments() {
        if (appointmentCount == 0) System.out.println("No appointments found.");
        else {
            for (int i = 0; i < appointmentCount; i++) appointments[i].displayInfo();
        }
    }

    static void searchByName() {
        System.out.print("Enter name to search: ");
        String search = input.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getName().toLowerCase().contains(search)) {
                patients[i].displayInfo();
                found = true;
            }
        }
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].getName().toLowerCase().contains(search)) {
                doctors[i].displayInfo();
                found = true;
            }
        }

        if (!found) System.out.println("No record found for: " + search);
    }
}
