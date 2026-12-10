/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;

public class Edit_Profile extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Edit_Profile.class.getName());
    
    // ENCAPSULATION and STATE MANAGEMENT:
    // This private variable securely holds the currently logged-in Doctor object
    private Doctor loggedInDoctor;
    
    // Overloaded Constructor
    public Edit_Profile(Doctor doctor) {
        initComponents();
        this.loggedInDoctor = doctor;
        
        // ABSTRACTION:
        // Populate the dropdown list by calling fileUtils.loadSpecialityList().
        // The GUI doesn't care how the departments.txt file is read or parsed; 
        // it just trusts the fileUtils class to return an array of strings.
 
        //Load specialities live from departments.txt.
        specialityCmb.setModel(new javax.swing.DefaultComboBoxModel<>(fileUtils.loadSpecialityList()));
        
        // ENCAPSULATION (Getters):
        // Pre-fill the text fields by using the Getter methods from the Doctor object.
        // Securely accessing the protected/private data of the object. 
        
        // Pre-fill fields with the doctor's current data
        usernameTf.setText(doctor.getUserName());      // Username
        emailTf.setText(doctor.getUserEmail());          // Email
        phoneNumberTxt.setText(doctor.getUserPhoneNum()); // Phone (raw digits as stored)
        specialityCmb.setSelectedItem(doctor.getSpeciality()); // Pre-select their current speciality

        // Password fields intentionally left blank, doctor only fills these in if changing password
        passwordTf.setText("");
        checkPasswordTxt.setText("");
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        userNameLbl = new javax.swing.JLabel();
        passwordLbl = new javax.swing.JLabel();
        specialityCmb = new javax.swing.JComboBox<>();
        clearBtn = new javax.swing.JButton();
        saveBtn = new javax.swing.JButton();
        usernameTf = new javax.swing.JTextField();
        passwordTf = new javax.swing.JTextField();
        specialityLbl = new javax.swing.JLabel();
        exitBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        emailLbl = new javax.swing.JLabel();
        countryCodeCmb = new javax.swing.JComboBox<>();
        emailTf = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        phoneNumberTxt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        checkPasswordTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 255, 255));

        userNameLbl.setText("USERNAME");

        passwordLbl.setText("PASSWORD");

        specialityCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "General Practitioner", "Cardiologist", "Pediatrician", "Orthopedic Surgeon", "Dermatologist", "ENT Specialist", "Gynecologist", "Psychiatrist" }));
        specialityCmb.addActionListener(this::specialityCmbActionPerformed);

        clearBtn.setBackground(new java.awt.Color(51, 204, 255));
        clearBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        clearBtn.setForeground(new java.awt.Color(0, 0, 0));
        clearBtn.setText("CLEAR");
        clearBtn.addActionListener(this::clearBtnActionPerformed);

        saveBtn.setBackground(new java.awt.Color(51, 204, 255));
        saveBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        saveBtn.setForeground(new java.awt.Color(0, 0, 0));
        saveBtn.setText("SAVE");
        saveBtn.addActionListener(this::saveBtnActionPerformed);

        usernameTf.addActionListener(this::usernameTfActionPerformed);

        specialityLbl.setText("SPECIALITY");

        exitBtn.setBackground(new java.awt.Color(51, 204, 255));
        exitBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        exitBtn.setForeground(new java.awt.Color(0, 0, 0));
        exitBtn.setText("EXIT TO DOCTOR MENU");
        exitBtn.addActionListener(this::exitBtnActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("HMS");

        emailLbl.setText("EMAIL");

        countryCodeCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "+60", "+230", "+966" }));

        jLabel2.setText("PHONE NUMBER");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("EDIT PERSONAL PROFILE");

        jLabel4.setText("ENTER PASSWORD AGAIN");

        checkPasswordTxt.addActionListener(this::checkPasswordTxtActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 452, Short.MAX_VALUE)
                        .addComponent(specialityLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(specialityCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addGroup(layout.createSequentialGroup()
                                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel4)
                                                        .addComponent(emailLbl)
                                                        .addComponent(passwordLbl)
                                                        .addComponent(userNameLbl))
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(passwordTf, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                                                        .addComponent(usernameTf, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                                                        .addComponent(emailTf, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                                                        .addComponent(checkPasswordTxt)))
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                    .addComponent(jLabel2)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(phoneNumberTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(153, 153, 153)
                                                .addComponent(countryCodeCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(16, 16, 16))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(exitBtn)
                                        .addGap(18, 18, 18)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(clearBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(saveBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(34, 34, 34))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(userNameLbl)
                    .addComponent(usernameTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(specialityLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(specialityCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passwordTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(passwordLbl))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(checkPasswordTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailLbl))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(countryCodeCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneNumberTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(clearBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(exitBtn)
                    .addComponent(saveBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void usernameTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameTfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameTfActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        Doctor_Sub_Menu sp = new Doctor_Sub_Menu(loggedInDoctor);
        sp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_exitBtnActionPerformed

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        // TODO add your handling code here:
        String username = usernameTf.getText().trim();
        String email = emailTf.getText().trim();
        String phone = phoneNumberTxt.getText().trim();
        
         // DATA ABSTRACTION:
         // Use fileUtils to quickly fetch the user's existing age, so it doesn't 
         // accidentally overwrite it with a blank value when it saves to the file later.
        
        java.util.Map<String, String[]> currentUsers = fileUtils.loadAllUsers();
        String[] currentRow = currentUsers.get(loggedInDoctor.getUserID());
        String existingAge = (currentRow != null && currentRow.length >= 7) ? currentRow[6] : "NA";


        // DATA VALIDATION:
        // Before writing to the text files (or call a Setter), validation is done to allow data integrity.        

        // Validation for username
        if (username.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Username cannot be empty.");
            return;
        }

        // Basic email format check: text@text.text, allows multi-part domains like mail.hms.org.my
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Please enter a valid email address.",
                "Validation Error",
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Phone must be digits only, 7 to 11 characters long
        if (!phone.matches("^[0-9]{7,11}$")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Invalid phone number. Please enter digits only (7 to 11 digits).",
                "Validation Error",
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedSpeciality = (String) specialityCmb.getSelectedItem();

        String newPassword = passwordTf.getText().trim();
        String confirmPassword = checkPasswordTxt.getText().trim();

        // Keep the existing password unless a new one was entered in both fields
        String finalPassword = loggedInDoctor.getUserPassword();
        if (!newPassword.isEmpty() || !confirmPassword.isEmpty()) {
            if (!newPassword.equals(confirmPassword)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Passwords do not match.");
                return;
            }
            finalPassword = newPassword;
        }

        // Look up which department matches the chosen speciality
        String updatedDepID = fileUtils.getDepIDBySpeciality(selectedSpeciality);
        
        // FILE SAVING (Abstraction and  Error Handling):
        // Notice there are no try-catch blocks here. The fileUtils.updateUser method 
        // handles the try-catch internally. It returns a simple 'boolean' (true or false).
        // This allows the GUI to show a success or failure message based on 
        // the result of those hidden system exceptions.
 
        // Save to users.txt - Base account details only
        // Columns: UserID, Role, Name, Email, Phone, Password, Age
        String[] updatedUserRow = new String[]{
            loggedInDoctor.getUserID(),
            "Doctor",
            username,
            email,
            phone,
            finalPassword,
            existingAge   // Carries forward whatever was already there, instead of resetting to NA
        };
        boolean userSuccess = fileUtils.updateUser(loggedInDoctor.getUserID(), updatedUserRow);

        // Save to doctor.txt - Doctor-specific details
        // Columns: UserID, Speciality, ConsultationRoom, DepID
        String[] updatedDoctorRow = new String[]{
            loggedInDoctor.getUserID(),
            selectedSpeciality,
            loggedInDoctor.getConsultationRoom(),  // Not editable on this screen
            updatedDepID
        };
        boolean doctorSuccess = fileUtils.updateDoctor(loggedInDoctor.getUserID(), updatedDoctorRow);

        if (userSuccess && doctorSuccess) {
            javax.swing.JOptionPane.showMessageDialog(this, "Profile updated successfully.");
            
            // ENCAPSULATION (Setters & Object State):
            // Once the text files are successfully updated, an update is done to 
            // 'loggedInDoctor' object in the computer's live memory. The Setter 
            // methods is used to do this securely.
            // If this is not done, the next screen would still show the old data until the
            // user completely logged out and logged back in.
            
            // Keep the in-memory object in sync so other screens show the new details
            loggedInDoctor.setUserName(username);
            loggedInDoctor.setUserEmail(email);
            loggedInDoctor.setUserPhoneNum(phone);
            loggedInDoctor.setUserPassword(finalPassword);
            loggedInDoctor.setSpeciality(selectedSpeciality);
            loggedInDoctor.setDepID(updatedDepID);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to update profile.");
        }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        passwordTf.setText("");           // New Password
        checkPasswordTxt.setText("");     // Confirm Password
        emailTf.setText("");             // Email
        phoneNumberTxt.setText("");       // Phone Number

    }//GEN-LAST:event_clearBtnActionPerformed

    private void specialityCmbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_specialityCmbActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_specialityCmbActionPerformed

    private void checkPasswordTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkPasswordTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_checkPasswordTxtActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField checkPasswordTxt;
    private javax.swing.JButton clearBtn;
    private javax.swing.JComboBox<String> countryCodeCmb;
    private javax.swing.JLabel emailLbl;
    private javax.swing.JTextField emailTf;
    private javax.swing.JButton exitBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel passwordLbl;
    private javax.swing.JTextField passwordTf;
    private javax.swing.JTextField phoneNumberTxt;
    private javax.swing.JButton saveBtn;
    private javax.swing.JComboBox<String> specialityCmb;
    private javax.swing.JLabel specialityLbl;
    private javax.swing.JLabel userNameLbl;
    private javax.swing.JTextField usernameTf;
    // End of variables declaration//GEN-END:variables
}
