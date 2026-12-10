/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;

public class PatientDashboardFrame extends javax.swing.JFrame {

    private Patient patient;

    public PatientDashboardFrame(Patient patient) {
        this.patient = patient;
        initComponents();
        setLocationRelativeTo(null);
        lblDashboardWelcome.setText("Welcome, " + patient.getUserName());
        //refreshSummary();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDashboardHeader = new javax.swing.JPanel();
        lblDashboardWelcome = new javax.swing.JLabel();
        lblDashboardSubtitle = new javax.swing.JLabel();
        pnlDashboardMenu = new javax.swing.JPanel();
        lblDashboardSummary = new javax.swing.JLabel();
        btnAppointments = new javax.swing.JButton();
        btnHistory = new javax.swing.JButton();
        btnPrescriptions = new javax.swing.JButton();
        btnFeedback = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HMS - Patient Dashboard");
        setMinimumSize(new java.awt.Dimension(900, 620));
        setPreferredSize(new java.awt.Dimension(1000, 680));

        pnlDashboardHeader.setBackground(new java.awt.Color(3, 48, 81));
        pnlDashboardHeader.setPreferredSize(new java.awt.Dimension(1000, 90));

        lblDashboardWelcome.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblDashboardWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblDashboardWelcome.setText("Welcome, Patient");

        lblDashboardSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDashboardSubtitle.setForeground(new java.awt.Color(210, 230, 240));
        lblDashboardSubtitle.setText("Patient Portal");

        javax.swing.GroupLayout pnlDashboardHeaderLayout = new javax.swing.GroupLayout(pnlDashboardHeader);
        pnlDashboardHeader.setLayout(pnlDashboardHeaderLayout);
        pnlDashboardHeaderLayout.setHorizontalGroup(
            pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardHeaderLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDashboardWelcome)
                    .addComponent(lblDashboardSubtitle))
                .addContainerGap(790, Short.MAX_VALUE))
        );
        pnlDashboardHeaderLayout.setVerticalGroup(
            pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblDashboardWelcome)
                .addGap(14, 14, 14)
                .addComponent(lblDashboardSubtitle)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        pnlDashboardMenu.setBackground(new java.awt.Color(255, 255, 255));

        lblDashboardSummary.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDashboardSummary.setForeground(new java.awt.Color(3, 48, 81));
        lblDashboardSummary.setText("Upcoming appointments: 0   |   Active prescriptions: 0   |   Consultation records: 0");

        btnAppointments.setBackground(new java.awt.Color(40, 188, 180));
        btnAppointments.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAppointments.setForeground(new java.awt.Color(255, 255, 255));
        btnAppointments.setText("BOOK / MANAGE APPOINTMENTS");
        btnAppointments.setFocusPainted(false);
        btnAppointments.setPreferredSize(new java.awt.Dimension(320, 44));
        btnAppointments.addActionListener(this::btnAppointmentsActionPerformed);

        btnHistory.setBackground(new java.awt.Color(40, 188, 180));
        btnHistory.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHistory.setForeground(new java.awt.Color(255, 255, 255));
        btnHistory.setText("VIEW MEDICAL HISTORY");
        btnHistory.setFocusPainted(false);
        btnHistory.setPreferredSize(new java.awt.Dimension(320, 44));
        btnHistory.addActionListener(this::btnHistoryActionPerformed);

        btnPrescriptions.setBackground(new java.awt.Color(40, 188, 180));
        btnPrescriptions.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPrescriptions.setForeground(new java.awt.Color(255, 255, 255));
        btnPrescriptions.setText("VIEW PRESCRIPTIONS");
        btnPrescriptions.setFocusPainted(false);
        btnPrescriptions.setPreferredSize(new java.awt.Dimension(320, 44));
        btnPrescriptions.addActionListener(this::btnPrescriptionsActionPerformed);

        btnFeedback.setBackground(new java.awt.Color(40, 188, 180));
        btnFeedback.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFeedback.setForeground(new java.awt.Color(255, 255, 255));
        btnFeedback.setText("SUBMIT FEEDBACK");
        btnFeedback.setFocusPainted(false);
        btnFeedback.setPreferredSize(new java.awt.Dimension(320, 44));
        btnFeedback.addActionListener(this::btnFeedbackActionPerformed);

        btnProfile.setBackground(new java.awt.Color(40, 188, 180));
        btnProfile.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnProfile.setForeground(new java.awt.Color(255, 255, 255));
        btnProfile.setText("EDIT PROFILE");
        btnProfile.setFocusPainted(false);
        btnProfile.setPreferredSize(new java.awt.Dimension(320, 44));
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnLogout.setBackground(new java.awt.Color(235, 75, 85));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("LOG OUT");
        btnLogout.setFocusPainted(false);
        btnLogout.setPreferredSize(new java.awt.Dimension(320, 44));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout pnlDashboardMenuLayout = new javax.swing.GroupLayout(pnlDashboardMenu);
        pnlDashboardMenu.setLayout(pnlDashboardMenuLayout);
        pnlDashboardMenuLayout.setHorizontalGroup(
            pnlDashboardMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardMenuLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlDashboardMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDashboardSummary)
                    .addComponent(btnAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlDashboardMenuLayout.setVerticalGroup(
            pnlDashboardMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblDashboardSummary)
                .addGap(14, 14, 14)
                .addComponent(btnAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlDashboardHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDashboardMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlDashboardHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlDashboardMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void btnAppointmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAppointmentsActionPerformed
        openInWindow("Appointments", new AppointmentsPanel(patient));
    }//GEN-LAST:event_btnAppointmentsActionPerformed


    private void btnHistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistoryActionPerformed
        openInWindow("Medical History", new MedicalHistoryPanel(patient));
    }//GEN-LAST:event_btnHistoryActionPerformed


    private void btnPrescriptionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrescriptionsActionPerformed
        openInWindow("Prescriptions", new PrescriptionsPanel(patient));
    }//GEN-LAST:event_btnPrescriptionsActionPerformed


    private void btnFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFeedbackActionPerformed
        openInWindow("Submit Feedback", new FeedbackPanel(patient));
    }//GEN-LAST:event_btnFeedbackActionPerformed


    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        openInWindow("Edit Profile", new EditProfilePanel(patient));
    }//GEN-LAST:event_btnProfileActionPerformed


    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int choice = javax.swing.JOptionPane.showConfirmDialog(
                this, "Are you sure you want to log out?", "Confirm Logout",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            HMS_Main_Menu fp = new HMS_Main_Menu();
            fp.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed


    private void openInWindow(String title, javax.swing.JPanel panel) {
        javax.swing.JFrame frame = new javax.swing.JFrame(title);
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setContentPane(panel);
        frame.pack();
        frame.setLocationRelativeTo(this);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
//            @Override
//            public void windowClosed(java.awt.event.WindowEvent evt) {
//                refreshSummary();
//            }
        });
        frame.setVisible(true);
    }


//    private void refreshSummary() {
//        int upcoming = countMatchingLines("appointments.txt",
//                "AppointmentID,PatientID,DoctorID,Date,Time,Status", 1, patient.getUserID());
//        int prescriptions = countMatchingLines("prescriptions.txt",
//                "PrescriptionID,DoctorID,PatientID,Date,Medication,Dosage,Quantity", 2, patient.getUserID());
//        int records = countMatchingLines("medical_records.txt",
//                "RecordID,DoctorID,PatientID,Date,BloodPressure,Temperature,Pulse,Fever,ConsultationNotes", 2, patient.getUserID());
//        lblDashboardSummary.setText("Upcoming appointments: " + upcoming
//                + "   |   Active prescriptions: " + prescriptions
//                + "   |   Consultation records: " + records);
//    }

    private int countMatchingLines(String fileName, String headerRow, int patientColumn, String patientId,
            int statusColumn, String statusValue) {
        java.nio.file.Path file = java.nio.file.Paths.get("data", fileName);
        if (!java.nio.file.Files.exists(file)) {
            return 0;
        }
        try {
            java.util.List<String> lines = java.nio.file.Files.readAllLines(file, java.nio.charset.StandardCharsets.UTF_8);
            int count = 0;
            int lineNumber = 0;
            for (String line : lines) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (lineNumber == 1 && line.trim().equalsIgnoreCase(headerRow)) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length <= patientColumn) {
                    continue;
                }
                boolean patientMatches = parts[patientColumn].equalsIgnoreCase(patientId);
                boolean statusMatches = statusColumn < 0
                        || (parts.length > statusColumn && parts[statusColumn].equalsIgnoreCase(statusValue));
                if (patientMatches && statusMatches) {
                    count++;
                }
            }
            return count;
        } catch (java.io.IOException ex) {
            return 0;
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAppointments;
    private javax.swing.JButton btnFeedback;
    private javax.swing.JButton btnHistory;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPrescriptions;
    private javax.swing.JButton btnProfile;
    private javax.swing.JLabel lblDashboardSubtitle;
    private javax.swing.JLabel lblDashboardSummary;
    private javax.swing.JLabel lblDashboardWelcome;
    private javax.swing.JPanel pnlDashboardHeader;
    private javax.swing.JPanel pnlDashboardMenu;
    // End of variables declaration//GEN-END:variables
}
