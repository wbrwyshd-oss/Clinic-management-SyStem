/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author G.B
 */
// Doctor.java
public class Doctor extends Person {
    private int doctorID;
    private static int docCounter = 1; // عداد لتوليد أرقام تعريف تلقائي

    // منشئ الفئة
    public Doctor(String name, int age, String phone) {
        super(name, age, phone);  
        this.doctorID = docCounter++; 
    }

    // عرض معلومات الدكتور
    @Override
    public void displayInfo() {
        System.out.println("Doctor ID: " + doctorID + 
                           " | Name: " + name + 
                           " | Phone: " + phone);
    }

    public int getDoctorID() { 
        return doctorID; 
    }
}
