/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

// By declaring the class as "abstract", we apply the concept of Abstraction.
public abstract class User {
    
    // ENCAPSULATION and INHERITANCE:
    // We use the "protected" access modifier here. 
    // 1. Encapsulation: It hides these variables from being accessed directly or maliciously by unrelated classes.
    // 2. Inheritance: Unlike 'private', 'protected' allows child classes (like your Doctor class)
    // to inherit and interact with these variables directly.

    // Attributes
    protected String UserID,UserName, UserEmail, UserPhoneNum, UserPassword;
    
    // Constructor
    // Default Constructor
    public User (){
        this.UserID = "00";
        this.UserName = null;
        this.UserEmail = null;
        this.UserPhoneNum = null;
        this.UserPassword = null;
    }
    
    // Parametirised Constructor
    public User (String UserID, String UserName, String UserEmail, String UserPhoneNum, String UserPassword){
        this.UserID = UserID;
        this.UserName = UserName;
        this.UserEmail = UserEmail;
        this.UserPhoneNum = UserPhoneNum;
        this.UserPassword = UserPassword;
    }
    
    // POLYMORPHISM:
    // Methods like Authenticate() defined in this parent class can be overridden 
    // by child classes.
    // For example, a Patient might authenticate differently than an Admin. We use the same method name, but the behavior changes 
    // based on the specific object calling it.

    // Class Methods defined.
    public boolean EditPersonalProfile(String newEmail) {
        this.UserEmail = newEmail;
        return true;
    }

    public boolean Authenticate(String inputPassword) {
        // Validation logic for user login.
        return true;
    }
    
    public String getRole() {
        return "User";
    }

    public void Logout() {
        // Terminate the program.
    }
    
    // ENCAPSULATION:
    // Since our data variables at the top are protected/hidden, other parts of the program must use these public "gateways" 
    // (getters to read data, setters to write data).
    // This ensures data is accessed securely and predictably.
    
    // Getter - To read data.
    public String getUserID(){
        return UserID;
    }

    public String getUserName(){
        return UserName;
    }    
    
    public String getUserEmail(){
        return UserEmail;
    }

    public String getUserPhoneNum(){
        return UserPhoneNum;
    }

    public String getUserPassword(){
        return UserPassword;
    }
    
    // Setter - To write data.
    public void setUserID(String UserID){
        this.UserID = UserID;
    }
    
    public void setUserName(String UserName){
        this.UserName = UserName;
    }    
    
    public void setUserEmail(String UserEmail){
        this.UserEmail = UserEmail;
    }    
    
    public void setUserPhoneNum(String UserPhoneNum){
        this.UserPhoneNum = UserPhoneNum;
    }    
 
    public void setUserPassword(String UserPassword){
        this.UserPassword = UserPassword;
    }   
    
}
