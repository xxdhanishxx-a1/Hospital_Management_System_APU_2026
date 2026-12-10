    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

public class MedicalManager extends User {
    private String employeeId;
    
    public MedicalManager(String userID, String userName, String userEmail,
            String userPhoneNum, String userPassword) {
        super(userID, userName, userEmail, userPhoneNum, userPassword);
        this.employeeId = userID; // Uses userID as default employeeId
    }
    

    public MedicalManager(String userID, String userName, String userEmail, String userPhoneNum,String userPassword, String employeeId) {
        super(userID, userName, userEmail, userPhoneNum, userPassword);
        this.employeeId = employeeId;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    @Override
    public String getRole() {
       return "MedicalManager";
    }

    public void showDashboard() {
        System.out.println("Medical Manager Dashboard for: " + getUserName());
    }
}
