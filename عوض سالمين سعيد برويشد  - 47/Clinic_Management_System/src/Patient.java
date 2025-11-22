/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author G.B
 */
// Patient.java
public class Patient extends Person {
    private int patientID;  
    private String disease;  
    private static int idCounter = 100; // عداد لتوليد أرقام تعريف تلقائي

    // منشئ الفئة
    public Patient(String name, int age, String phone, String disease) {
        super(name, age, phone);  
        this.disease = disease;  
        this.patientID = idCounter++; 
    }

    // عرض معلومات المريض
    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + patientID + 
                           " | Name: " + name + 
                           " | Age: " + age + 
                           " | Phone: " + phone + 
                           " | Disease: " + disease);
    }

    public int getPatientID() { 
        return patientID; 
    }
}
