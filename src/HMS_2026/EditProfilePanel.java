/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;


public class EditProfilePanel extends javax.swing.JPanel {

    private final Patient patient;

    public EditProfilePanel(Patient patient) {
        this.patient = patient;
        initComponents();
        txtFullName.setText(patient.getUserName());
        txtPassword.setText("");
        txtPhone.setText(patient.getUserPhoneNum());
        txtEmail.setText(patient.getUserEmail());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProfileTitle = new javax.swing.JLabel();
        lblProfileTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblProfileTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblProfileTitle.setText("Edit Profile");
        lblProfileTitle.setPreferredSize(new java.awt.Dimension(400, 40));
        lblProfileSubtitle = new javax.swing.JLabel();
        lblProfileSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblProfileSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblProfileSubtitle.setText("Keep your contact details up to date");
        lblProfileSubtitle.setPreferredSize(new java.awt.Dimension(500, 26));
        lblFullName = new javax.swing.JLabel();
        lblFullName.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblFullName.setText("Full Name");
        txtFullName = new javax.swing.JTextField();
        txtFullName.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtFullName.setPreferredSize(new java.awt.Dimension(400, 34));
        lblPassword = new javax.swing.JLabel();
        lblPassword.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblPassword.setText("Password");
        txtPassword = new javax.swing.JPasswordField();
        txtPassword.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtPassword.setPreferredSize(new java.awt.Dimension(400, 34));
        lblPhone = new javax.swing.JLabel();
        lblPhone.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblPhone.setText("Phone Number");
        txtPhone = new javax.swing.JTextField();
        txtPhone.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtPhone.setPreferredSize(new java.awt.Dimension(400, 34));
        lblEmail = new javax.swing.JLabel();
        lblEmail.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblEmail.setText("Email");
        txtEmail = new javax.swing.JTextField();
        txtEmail.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtEmail.setPreferredSize(new java.awt.Dimension(400, 34));
        btnSaveProfile = new javax.swing.JButton();
        btnSaveProfile.setBackground(new java.awt.Color(40, 188, 180));
        btnSaveProfile.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveProfile.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btnSaveProfile.setText("SAVE CHANGES");
        btnSaveProfile.setPreferredSize(new java.awt.Dimension(400, 42));
        btnSaveProfile.setFocusPainted(false);
        btnSaveProfile.addActionListener(this::btnSaveProfileActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProfileTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblProfileSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSaveProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblProfileTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblProfileSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSaveProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    private void btnSaveProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveProfileActionPerformed
        String fullName = txtFullName.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String newPassword = new String(txtPassword.getPassword()).trim();

        if (fullName.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Full name cannot be empty.");
            return;
        }
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid email address.",
                    "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!phone.matches("^[0-9]{7,11}$")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Invalid phone number. Please enter digits only (7 to 11 digits).",
                    "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Keep the existing password unless the patient typed a new one
        String finalPassword = newPassword.isEmpty() ? patient.getUserPassword() : newPassword;

        // Columns: UserID, Role, Name, Email, Phone, Password, Age
        String[] updatedRow = new String[]{
            patient.getUserID(), "Patient", fullName, email, phone, finalPassword, patient.getAge()
        };
        boolean success = fileUtils.updateUser(patient.getUserID(), updatedRow);

        if (success) {
            patient.setUserName(fullName);
            patient.setUserEmail(email);
            patient.setUserPhoneNum(phone);
            patient.setUserPassword(finalPassword);
            javax.swing.JOptionPane.showMessageDialog(this, "Your profile has been updated.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not save your profile.", "Update Failed",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveProfileActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSaveProfile;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblProfileSubtitle;
    private javax.swing.JLabel lblProfileTitle;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPhone;
    // End of variables declaration//GEN-END:variables
}
