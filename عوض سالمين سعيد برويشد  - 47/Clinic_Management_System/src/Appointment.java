/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author G.B
 */
// Appointment.java
public class Appointment {
    private static int appCounter = 1;
    private int appointmentID;
    private Patient patient;
    private Doctor doctor;
    private String date;
    private String time;

    public Appointment(Patient patient, Doctor doctor, String date, String time) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.appointmentID = appCounter++;
    }

    public void displayInfo() {
        System.out.println("Appointment ID: " + appointmentID + 
                           " | Patient: " + patient.getName() +
                           " | Doctor: " + doctor.getName() +
                           " | Date: " + date +
                           " | Time: " + time);
    }

    public Doctor getDoctor() { return doctor; }
    public String getDate() { return date; }
    public String getTime() { return time; }
}
