/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

import java.util.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class ManageUsersPanel extends javax.swing.JPanel {

    private final List<User> users = new ArrayList<>();
    /**
     * Creates new form ManageUsersPanel
     */
    public ManageUsersPanel() {
        initComponents();
        loadUsersIntoTable();
    }

private void loadUsersIntoTable() {
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblUsers.getModel();
    model.setRowCount(0);

    java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
    for (String[] row : users.values()) {
        // row: UserID, Role, Name, Email, Phone, Password, Age
        model.addRow(new Object[]{ row[0], row[2], row[1] }); // ID, Name, Role
    }
}
    

private void clearUserForm() {

    txtUserId.setText("");
    txtUsername.setText("");
    pwdPassword.setText("");

    cmbRole.setSelectedIndex(0);

    tblUsers.clearSelection();

    txtUserId.setEditable(true);
    txtUserId.requestFocus();
}

private boolean userHasDoctorAssignment(String userId)
        throws IOException {

    Path assignmentsFile =
            Paths.get("doctor_assignments.txt");

    if (!Files.exists(assignmentsFile)) {
        return false;
    }

    List<String> lines = Files.readAllLines(
            assignmentsFile,
            StandardCharsets.UTF_8
    );

    for (String line : lines) {

        if (line.isBlank()) {
            continue;
        }

        String[] parts = line.split(",", -1);

        if (parts.length != 4) {
            continue;
        }

        String doctorId = parts[0].trim();
        String managerId = parts[2].trim();

        if (doctorId.equalsIgnoreCase(userId)
                || managerId.equalsIgnoreCase(userId)) {

            return true;
        }
    }

    return false;
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblManageUsersTitle = new javax.swing.JLabel();
        lblManageUsersSubtitle = new javax.swing.JLabel();
        pnlUserForm = new javax.swing.JPanel();
        lblUserFormTitle = new javax.swing.JLabel();
        lblUserId = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        txtUserId = new javax.swing.JTextField();
        pwdPassword = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        cmbRole = new javax.swing.JComboBox<>();
        btnAddUser = new javax.swing.JButton();
        btnDeleteUser = new javax.swing.JButton();
        btnClearUser = new javax.swing.JButton();
        btnUpdateUser = new javax.swing.JButton();
        pnlUsersTable = new javax.swing.JPanel();
        lblUsersTableTitle = new javax.swing.JLabel();
        txtSearchUsers = new javax.swing.JTextField();
        btnSearchUsers = new javax.swing.JButton();
        scrUsersTable = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 248, 251));
        setPreferredSize(new java.awt.Dimension(1115, 700));

        lblManageUsersTitle.setFont(new java.awt.Font("Segoe UI", 1, 31)); // NOI18N
        lblManageUsersTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblManageUsersTitle.setText("Manage Users");
        lblManageUsersTitle.setPreferredSize(new java.awt.Dimension(450, 45));

        lblManageUsersSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblManageUsersSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblManageUsersSubtitle.setText("Add, update and manage system user accounts");
        lblManageUsersSubtitle.setPreferredSize(new java.awt.Dimension(550, 30));

        pnlUserForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlUserForm.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));
        pnlUserForm.setPreferredSize(new java.awt.Dimension(360, 510));
        pnlUserForm.setRequestFocusEnabled(false);

        lblUserFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblUserFormTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblUserFormTitle.setText("User Information");

        lblUserId.setText("User ID");

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        lblRole.setText("Role");

        txtUserId.setBackground(new java.awt.Color(255, 255, 255));
        txtUserId.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUserId.setPreferredSize(new java.awt.Dimension(310, 38));
        txtUserId.addActionListener(this::txtUserIdActionPerformed);

        pwdPassword.setBackground(new java.awt.Color(255, 255, 255));
        pwdPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pwdPassword.setPreferredSize(new java.awt.Dimension(310, 38));

        txtUsername.setBackground(new java.awt.Color(255, 255, 255));
        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUsername.setPreferredSize(new java.awt.Dimension(310, 38));
        txtUsername.addActionListener(this::txtUsernameActionPerformed);

        cmbRole.setBackground(new java.awt.Color(255, 255, 255));
        cmbRole.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Role", "Admin Staff", "Medical Manager", "Doctor", "Patient" }));
        cmbRole.setPreferredSize(new java.awt.Dimension(310, 38));
        cmbRole.addActionListener(this::cmbRoleActionPerformed);

        btnAddUser.setBackground(new java.awt.Color(40, 188, 180));
        btnAddUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddUser.setForeground(new java.awt.Color(255, 255, 255));
        btnAddUser.setText("ADD");
        btnAddUser.setFocusPainted(false);
        btnAddUser.setPreferredSize(new java.awt.Dimension(70, 40));
        btnAddUser.addActionListener(this::btnAddUserActionPerformed);

        btnDeleteUser.setBackground(new java.awt.Color(205, 55, 65));
        btnDeleteUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeleteUser.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteUser.setText("DELETE");
        btnDeleteUser.setFocusPainted(false);
        btnDeleteUser.setPreferredSize(new java.awt.Dimension(70, 40));
        btnDeleteUser.addActionListener(this::btnDeleteUserActionPerformed);

        btnClearUser.setBackground(new java.awt.Color(225, 230, 235));
        btnClearUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClearUser.setForeground(new java.awt.Color(3, 48, 81));
        btnClearUser.setText("CLEAR");
        btnClearUser.setFocusPainted(false);
        btnClearUser.setPreferredSize(new java.awt.Dimension(70, 40));
        btnClearUser.addActionListener(this::btnClearUserActionPerformed);

        btnUpdateUser.setBackground(new java.awt.Color(3, 48, 81));
        btnUpdateUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUpdateUser.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateUser.setText("UPDATE");
        btnUpdateUser.setFocusPainted(false);
        btnUpdateUser.setPreferredSize(new java.awt.Dimension(70, 40));
        btnUpdateUser.addActionListener(this::btnUpdateUserActionPerformed);

        javax.swing.GroupLayout pnlUserFormLayout = new javax.swing.GroupLayout(pnlUserForm);
        pnlUserForm.setLayout(pnlUserFormLayout);
        pnlUserFormLayout.setHorizontalGroup(
            pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUserFormLayout.createSequentialGroup()
                .addComponent(lblUserFormTitle)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pnlUserFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUserFormLayout.createSequentialGroup()
                        .addComponent(lblUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(txtUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(pnlUserFormLayout.createSequentialGroup()
                            .addComponent(btnAddUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnUpdateUser, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(39, 39, 39)
                            .addComponent(btnDeleteUser, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(37, 37, 37)
                            .addComponent(btnClearUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlUserFormLayout.createSequentialGroup()
                            .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(pnlUserFormLayout.createSequentialGroup()
                                    .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(27, 27, 27))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlUserFormLayout.createSequentialGroup()
                                    .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblUsername, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblRole, javax.swing.GroupLayout.Alignment.LEADING))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                            .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(pwdPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbRole, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        pnlUserFormLayout.setVerticalGroup(
            pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUserFormLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblUserFormTitle)
                .addGap(41, 41, 41)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUserId)
                    .addComponent(txtUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsername))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pwdPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPassword))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRole))
                .addGap(96, 96, 96)
                .addGroup(pnlUserFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnClearUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdateUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(112, 112, 112))
        );

        pnlUsersTable.setBackground(new java.awt.Color(255, 255, 255));
        pnlUsersTable.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));
        pnlUsersTable.setPreferredSize(new java.awt.Dimension(665, 510));

        lblUsersTableTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblUsersTableTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblUsersTableTitle.setText("Registered Users");

        txtSearchUsers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSearchUsers.setPreferredSize(new java.awt.Dimension(450, 38));

        btnSearchUsers.setBackground(new java.awt.Color(3, 48, 81));
        btnSearchUsers.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSearchUsers.setForeground(new java.awt.Color(255, 255, 255));
        btnSearchUsers.setText("SEARCH");
        btnSearchUsers.setFocusPainted(false);
        btnSearchUsers.setPreferredSize(new java.awt.Dimension(140, 38));
        btnSearchUsers.addActionListener(this::btnSearchUsersActionPerformed);

        scrUsersTable.setPreferredSize(new java.awt.Dimension(615, 350));

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "User ID", "Username", "Role"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsersMouseClicked(evt);
            }
        });
        scrUsersTable.setViewportView(tblUsers);

        javax.swing.GroupLayout pnlUsersTableLayout = new javax.swing.GroupLayout(pnlUsersTable);
        pnlUsersTable.setLayout(pnlUsersTableLayout);
        pnlUsersTableLayout.setHorizontalGroup(
            pnlUsersTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsersTableLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlUsersTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUsersTableLayout.createSequentialGroup()
                        .addComponent(lblUsersTableTitle)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUsersTableLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(pnlUsersTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(scrUsersTable, javax.swing.GroupLayout.DEFAULT_SIZE, 541, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlUsersTableLayout.createSequentialGroup()
                                .addComponent(txtSearchUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                                .addGap(26, 26, 26)
                                .addComponent(btnSearchUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(29, 29, 29))))
        );
        pnlUsersTableLayout.setVerticalGroup(
            pnlUsersTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsersTableLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblUsersTableTitle)
                .addGap(74, 74, 74)
                .addGroup(pnlUsersTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearchUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrUsersTable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblManageUsersSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblManageUsersTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlUserForm, javax.swing.GroupLayout.PREFERRED_SIZE, 443, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pnlUsersTable, javax.swing.GroupLayout.DEFAULT_SIZE, 591, Short.MAX_VALUE)))
                .addGap(43, 43, 43))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(lblManageUsersTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblManageUsersSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlUserForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlUsersTable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(60, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtUserIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUserIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserIdActionPerformed

    private void txtUsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsernameActionPerformed

    private void cmbRoleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRoleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbRoleActionPerformed

    private void btnAddUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddUserActionPerformed
        String userId = txtUserId.getText().trim();
        String password = pwdPassword.getText().trim();
        String username = txtUsername.getText().trim();


        if (userId.isEmpty() || username.isEmpty() || password.isEmpty()
                || cmbRole.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please complete all user information.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String role = cmbRole.getSelectedItem().toString();
        if (role.equalsIgnoreCase("Medical Manager")) role = "MedicalManager";

        // Check for a duplicate UserID directly against users.txt
        java.util.Map<String, String[]> existing = fileUtils.loadAllUsers();
        if (existing.containsKey(userId)) {
            JOptionPane.showMessageDialog(this, "This User ID already exists.",
                    "Duplicate User ID", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Build the base users.txt row: UserID,Role,Name,Email,Phone,Password,Age
        String age = role.equalsIgnoreCase("Patient") ? "NA" : "NA"; // simple default for now
        String[] newRow = new String[]{ userId, role, username, "", "", password, age };

        boolean success = fileUtils.addUser(newRow);

        if (!success) {
            JOptionPane.showMessageDialog(this, "Could not save the new user.",
                    "File Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Doctors also need a placeholder row in doctor.txt
        if (role.equalsIgnoreCase("Doctor")) {
            fileUtils.addDoctorDetails(new String[]{ userId, "General Practitioner", "Unassigned", "DEP001" });
        }
        
        loadUsersIntoTable();
        clearUserForm();
        JOptionPane.showMessageDialog(this, "User added successfully.");
    }//GEN-LAST:event_btnAddUserActionPerformed

    private void btnDeleteUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteUserActionPerformed
        String userID = txtUserId.getText().trim();
        if (userID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete first.");
            return;
        }

        File file = new File("users.txt");
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) { lines.add(line); continue; }
                String[] data = line.split(",");
                if (!data[0].trim().equalsIgnoreCase(userID)) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
            return;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
            for (String l : lines) { writer.write(l); writer.newLine(); }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
            return;
        }
        
        JOptionPane.showMessageDialog(this, "User deleted successfully.");
        clearUserForm();
        loadUsersIntoTable(); //Refresh the table after deletion
    }//GEN-LAST:event_btnDeleteUserActionPerformed

    private void btnClearUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearUserActionPerformed
        
     clearUserForm();
    }//GEN-LAST:event_btnClearUserActionPerformed

    private void btnUpdateUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateUserActionPerformed
        int viewRow = tblUsers.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a user from the table first.",
                    "No User Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String userId = txtUserId.getText().trim();
        String name = txtUsername.getText().trim();
        String newPassword = pwdPassword.getText().trim();

        if (name.isEmpty() || cmbRole.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Name and role are required.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String role = cmbRole.getSelectedItem().toString();
        if (role.equalsIgnoreCase("Medical Manager")) role = "MedicalManager"; // normalize to match Login.java

        java.util.Map<String, String[]> allUsers = fileUtils.loadAllUsers();
        String[] originalRow = allUsers.get(userId);
        if (originalRow == null) {
            JOptionPane.showMessageDialog(this, "The selected user could not be found.",
                    "User Not Found", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean isDefaultAdministrator = userId.equalsIgnoreCase("A001");
        if (isDefaultAdministrator && !role.equalsIgnoreCase("Admin Staff") && !role.equalsIgnoreCase("Admin")) {
            JOptionPane.showMessageDialog(this,
                    "The default administrator's role cannot be changed.",
                    "Update Not Allowed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean roleChanged = !role.equalsIgnoreCase(originalRow[1].trim());
        if (roleChanged) {
            try {
                if (userHasDoctorAssignment(userId)) {
                    JOptionPane.showMessageDialog(this,
                            "This user currently has a doctor assignment.\nRemove the assignment before changing the role.",
                            "Update Not Allowed", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Could not check doctor assignments:\n" + ex.getMessage(),
                        "File Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        String password = newPassword.isEmpty() ? originalRow[5] : newPassword;

        // Columns: UserID, Role, Name, Email, Phone, Password, Age
        String[] updatedRow = new String[]{
            userId, role, name, originalRow[3], originalRow[4], password, originalRow[6]
        };

        boolean success = fileUtils.updateUser(userId, updatedRow);

        if (!success) {
            JOptionPane.showMessageDialog(this, "Could not save changes.", "File Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        loadUsersIntoTable();
        clearUserForm();
        JOptionPane.showMessageDialog(this, "User updated and saved successfully.",
                "Update Successful", JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btnUpdateUserActionPerformed

    private void tblUsersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsersMouseClicked

        int viewRow = tblUsers.getSelectedRow();
        if (viewRow == -1) return;

        String userId = tblUsers.getValueAt(viewRow, 0).toString();
        java.util.Map<String, String[]> allUsers = fileUtils.loadAllUsers();
        String[] row = allUsers.get(userId);
        if (row == null) return;

        txtUserId.setText(row[0]);
        txtUsername.setText(row[2]);
        cmbRole.setSelectedItem(row[1]);
        pwdPassword.setText("");

        txtUserId.setEditable(false);
    }//GEN-LAST:event_tblUsersMouseClicked

    private void btnSearchUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchUsersActionPerformed
        String searchText = txtSearchUsers.getText().trim();

javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) tblUsers.getModel();

javax.swing.table.TableRowSorter<
        javax.swing.table.DefaultTableModel> sorter =
        new javax.swing.table.TableRowSorter<>(model);

tblUsers.setRowSorter(sorter);

if (searchText.isEmpty()) {
    sorter.setRowFilter(null);
} else {
    sorter.setRowFilter(
            javax.swing.RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(searchText)
            )
    );
}
    }//GEN-LAST:event_btnSearchUsersActionPerformed


    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddUser;
    private javax.swing.JButton btnClearUser;
    private javax.swing.JButton btnDeleteUser;
    private javax.swing.JButton btnSearchUsers;
    private javax.swing.JButton btnUpdateUser;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblManageUsersSubtitle;
    private javax.swing.JLabel lblManageUsersTitle;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblUserFormTitle;
    private javax.swing.JLabel lblUserId;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblUsersTableTitle;
    private javax.swing.JPanel pnlUserForm;
    private javax.swing.JPanel pnlUsersTable;
    private javax.swing.JTextField pwdPassword;
    private javax.swing.JScrollPane scrUsersTable;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTextField txtSearchUsers;
    private javax.swing.JTextField txtUserId;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables

}


