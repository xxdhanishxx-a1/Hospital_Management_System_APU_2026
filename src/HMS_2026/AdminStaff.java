package HMS_2026;

public class AdminStaff extends User {

    public AdminStaff(String userID, String userName, String userEmail,
                       String userPhoneNum, String userPassword) {
        super(userID, userName, userEmail, userPhoneNum, userPassword);
    }

    @Override
    public String getRole() {
        return "Admin Staff";
    }
}






