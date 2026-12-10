/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

public class MedicalHistoryPanel extends javax.swing.JPanel {

    private final Patient patient;

    public MedicalHistoryPanel(Patient patient) {
        this.patient = patient;
        initComponents();
        loadHistory();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblHistoryTitle = new javax.swing.JLabel();
        lblHistoryTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblHistoryTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblHistoryTitle.setText("Medical History");
        lblHistoryTitle.setPreferredSize(new java.awt.Dimension(400, 40));
        lblHistorySubtitle = new javax.swing.JLabel();
        lblHistorySubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblHistorySubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblHistorySubtitle.setText("Consultation notes and vitals recorded by your doctors");
        lblHistorySubtitle.setPreferredSize(new java.awt.Dimension(500, 26));
        txtHistory = new javax.swing.JTextArea();
        txtHistory.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 13));
        txtHistory.setEditable(false);
        txtHistory.setLineWrap(true);
        txtHistory.setWrapStyleWord(true);
        scrHistory = new javax.swing.JScrollPane();
        scrHistory.setPreferredSize(new java.awt.Dimension(700, 380));
        scrHistory.setViewportView(txtHistory);
        btnRefreshHistory = new javax.swing.JButton();
        btnRefreshHistory.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        btnRefreshHistory.setText("REFRESH");
        btnRefreshHistory.setFocusPainted(false);
        btnRefreshHistory.addActionListener(this::btnRefreshHistoryActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHistoryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHistorySubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefreshHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblHistoryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblHistorySubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRefreshHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    private static final String MEDICAL_RECORDS_HEADER =
            "RecordID,DoctorID,PatientID,Date,BloodPressure,Temperature,Pulse,Fever,ConsultationNotes";

    private void loadHistory() {
        java.nio.file.Path file = java.nio.file.Paths.get("medical_records.txt");
        if (!java.nio.file.Files.exists(file)) {
            txtHistory.setText("data/medical_records.txt was not found, so no history can be shown.");
            return;
        }
        StringBuilder display = new StringBuilder();
        int skippedLines = 0;
        int lineNumber = 0;
        try {
            for (String line : java.nio.file.Files.readAllLines(file, java.nio.charset.StandardCharsets.UTF_8)) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (lineNumber == 1 && line.trim().equalsIgnoreCase(MEDICAL_RECORDS_HEADER)) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 9) {
                    skippedLines++;
                    continue;
                }
                // [0]=RecordID [1]=DoctorID [2]=PatientID [3]=Date [4]=BP [5]=Temp [6]=Pulse [7]=Fever [8]=Notes
                if (!parts[2].equalsIgnoreCase(patient.getUserID())) {
                    continue;
                }
                display.append("Date: ").append(parts[3]).append('\n');
                display.append("Doctor: ").append(lookupDoctorName(parts[1])).append(" (").append(parts[1]).append(")\n");
                display.append("Vitals: BP ").append(parts[4])
                        .append(", Temp ").append(parts[5])
                        .append("C, Pulse ").append(parts[6])
                        .append(" bpm, Fever: ").append(parts[7]).append('\n');
                display.append("Notes: ").append(parts[8]).append('\n');
                display.append("--------------------------------------------------\n");
            }
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not load your medical history: " + ex.getMessage());
            return;
        }
        if (skippedLines > 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    skippedLines + " row(s) in medical_records.txt were skipped because they do not "
                            + "match the expected 9-field format:\n" + MEDICAL_RECORDS_HEADER,
                    "Medical History Data Format Warning",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }
        txtHistory.setText(display.length() == 0 ? "No consultation records found yet." : display.toString());
        txtHistory.setCaretPosition(0);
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


    private void btnRefreshHistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshHistoryActionPerformed
        loadHistory();
    }//GEN-LAST:event_btnRefreshHistoryActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefreshHistory;
    private javax.swing.JLabel lblHistorySubtitle;
    private javax.swing.JLabel lblHistoryTitle;
    private javax.swing.JScrollPane scrHistory;
    private javax.swing.JTextArea txtHistory;
    // End of variables declaration//GEN-END:variables
}
