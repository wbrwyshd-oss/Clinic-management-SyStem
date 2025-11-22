/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author G.B
 */
// Person.java
public class Person {
    protected String name;
    protected int age;
    protected String phone;

    public Person(String name, int age, String phone) {
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Phone: " + phone);
    }

    public String getName() { return name; }
}
