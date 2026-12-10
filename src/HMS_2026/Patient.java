/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

public class Patient extends User {

    private String age;

    public Patient(String userID, String userName, String userEmail, String userPhoneNum,
                   String userPassword, String age) {
        super(userID, userName, userEmail, userPhoneNum, userPassword);
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }
}