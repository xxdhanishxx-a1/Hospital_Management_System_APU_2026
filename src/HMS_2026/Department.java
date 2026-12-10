/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;
// OBJECT MODELING:
// This class is a Plain Old Java Object.
// It is purely designed to represent a single real-world entity (Department) in the system.

public class Department {
    
    // STRICT ENCAPSULATION:
    // The 'private' - Strict Encapsulation. 
    // Unlike the 'protected' variables in the User class (which needed to be shared 
    // with child classes), a Department doesn't have any child classes in this system. 
    // Therefore, these variables need to be locked down completely.
    // --> No other class can access them directly.

    private String depId;
    private String departmentName;
    private String speciality;

    public Department(String depId, String departmentName, String speciality) {
        this.depId = depId;
        this.departmentName = departmentName;
        this.speciality = speciality;
    }
    

    // ENCAPSULATION (Getters and Setters):
    // Since the data above is private, these public getters and setters act as the 
    // controlled "bridge". If the GUI needs to display the department name, it must 
    // call getDepartmentName().

    public String getDepId() { return depId; }
    public void setDepId(String depId) { this.depId = depId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }

    // POLYMORPHISM (Method Overriding): 
    // In Java, EVERY class automatically inherits from a hidden master class called 'Object'. 
    // The default 'Object' class has a toString() method that prints a messy memory address.
    
    // By "overriding" it here, we change its behavior so that when the system tries to 
    // print a Department object, it outputs a clean, comma-separated string instead.
    
    @Override
    public String toString() {
        return depId + "," + departmentName + "," + speciality;
    }
}