/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

/**
 *
 * @author S Muath
 */
public class PrescriptionsPanel extends javax.swing.JPanel {

    private final Patient patient;
    private final javax.swing.table.DefaultTableModel prescriptionsModel = new javax.swing.table.DefaultTableModel(
            new String[]{"Presc. ID", "Doctor", "Medication", "Dosage", "Date Issued"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };

    public PrescriptionsPanel(Patient patient) {
        this.patient = patient;
        initComponents();
        tblPrescriptions.setModel(prescriptionsModel);
        loadPrescriptions();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblPrescriptionsTitle = new javax.swing.JLabel();
        lblPrescriptionsTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblPrescriptionsTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblPrescriptionsTitle.setText("Prescriptions");
        lblPrescriptionsTitle.setPreferredSize(new java.awt.Dimension(400, 40));
        lblPrescriptionsSubtitle = new javax.swing.JLabel();
        lblPrescriptionsSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblPrescriptionsSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblPrescriptionsSubtitle.setText("Medication and dosage instructions from your doctors");
        lblPrescriptionsSubtitle.setPreferredSize(new java.awt.Dimension(500, 26));
        tblPrescriptions = new javax.swing.JTable();
        tblPrescriptions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] { },
            new String [] { "Presc. ID", "Doctor", "Medication", "Dosage", "Date Issued" }
        ) {
            public boolean isCellEditable(int row, int column) { return false; }
        });
        tblPrescriptions.getTableHeader().setReorderingAllowed(false);
        scrPrescriptions = new javax.swing.JScrollPane();
        scrPrescriptions.setPreferredSize(new java.awt.Dimension(700, 340));
        scrPrescriptions.setViewportView(tblPrescriptions);
        btnRefreshPrescriptions = new javax.swing.JButton();
        btnRefreshPrescriptions.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        btnRefreshPrescriptions.setText("REFRESH");
        btnRefreshPrescriptions.setFocusPainted(false);
        btnRefreshPrescriptions.addActionListener(this::btnRefreshPrescriptionsActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPrescriptionsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrescriptionsSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefreshPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblPrescriptionsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPrescriptionsSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRefreshPrescriptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    private static final String PRESCRIPTIONS_HEADER =
            "PrescriptionID,DoctorID,PatientID,Date,Medication,Dosage,Quantity";

    private void loadPrescriptions() {
        prescriptionsModel.setRowCount(0);
        java.nio.file.Path file = java.nio.file.Paths.get("prescriptions.txt");
        if (!java.nio.file.Files.exists(file)) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "prescriptions.txt was not found, so no prescriptions can be shown.",
                    "Prescriptions Data Missing",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int skippedLines = 0;
        int lineNumber = 0;
        try {
            for (String line : java.nio.file.Files.readAllLines(file, java.nio.charset.StandardCharsets.UTF_8)) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (lineNumber == 1 && line.trim().equalsIgnoreCase(PRESCRIPTIONS_HEADER)) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 7) {
                    skippedLines++;
                    continue;
                }
                // [0]=PrescriptionID [1]=DoctorID [2]=PatientID [3]=Date [4]=Medication [5]=Dosage [6]=Quantity
                if (parts[2].equalsIgnoreCase(patient.getUserID())) {
                    prescriptionsModel.addRow(new Object[]{parts[0], lookupDoctorName(parts[1]), parts[4], parts[5], parts[3]});
                }
            }
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not load your prescriptions: " + ex.getMessage());
            return;
        }
        if (skippedLines > 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    skippedLines + " row(s) in prescriptions.txt were skipped because they do not "
                            + "match the expected 7-field format:\n" + PRESCRIPTIONS_HEADER,
                    "Prescriptions Data Format Warning",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }
    }


    /**
     * Looks up a doctor's display name from users.txt using their UserID.
     * Falls back to the ID itself if the lookup fails.
     */
    private String lookupDoctorName(String doctorId) {
        java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
        String[] row = users.get(doctorId);
        return (row != null) ? row[2].trim() : doctorId;
    }


    private void btnRefreshPrescriptionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshPrescriptionsActionPerformed
        loadPrescriptions();
    }//GEN-LAST:event_btnRefreshPrescriptionsActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefreshPrescriptions;
    private javax.swing.JLabel lblPrescriptionsSubtitle;
    private javax.swing.JLabel lblPrescriptionsTitle;
    private javax.swing.JScrollPane scrPrescriptions;
    private javax.swing.JTable tblPrescriptions;
    // End of variables declaration//GEN-END:variables
}
