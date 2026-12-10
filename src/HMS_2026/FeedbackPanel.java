/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

public class FeedbackPanel extends javax.swing.JPanel {

    private final Patient patient;

    public FeedbackPanel(Patient patient) {
        this.patient = patient;
        initComponents();
        loadDoctors();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFeedbackTitle = new javax.swing.JLabel();
        lblFeedbackTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblFeedbackTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblFeedbackTitle.setText("Submit Feedback");
        lblFeedbackTitle.setPreferredSize(new java.awt.Dimension(400, 40));
        lblFeedbackSubtitle = new javax.swing.JLabel();
        lblFeedbackSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblFeedbackSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblFeedbackSubtitle.setText("Rate a consultation and let us know how it went");
        lblFeedbackSubtitle.setPreferredSize(new java.awt.Dimension(500, 26));
        lblFeedbackDoctor = new javax.swing.JLabel();
        lblFeedbackDoctor.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblFeedbackDoctor.setText("Doctor");
        cmbFeedbackDoctor = new javax.swing.JComboBox();
        cmbFeedbackDoctor.setPreferredSize(new java.awt.Dimension(400, 36));
        cmbFeedbackDoctor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Doctor" }));
        lblFeedbackRating = new javax.swing.JLabel();
        lblFeedbackRating.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblFeedbackRating.setText("Rating");
        cmbFeedbackRating = new javax.swing.JComboBox();
        cmbFeedbackRating.setPreferredSize(new java.awt.Dimension(120, 36));
        cmbFeedbackRating.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "5", "4", "3", "2", "1" }));
        lblFeedbackComments = new javax.swing.JLabel();
        lblFeedbackComments.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblFeedbackComments.setText("Comments");
        txtFeedbackComments = new javax.swing.JTextArea();
        txtFeedbackComments.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        txtFeedbackComments.setLineWrap(true);
        txtFeedbackComments.setWrapStyleWord(true);
        scrFeedbackComments = new javax.swing.JScrollPane();
        scrFeedbackComments.setPreferredSize(new java.awt.Dimension(400, 140));
        scrFeedbackComments.setViewportView(txtFeedbackComments);
        btnSubmitFeedback = new javax.swing.JButton();
        btnSubmitFeedback.setBackground(new java.awt.Color(40, 188, 180));
        btnSubmitFeedback.setForeground(new java.awt.Color(255, 255, 255));
        btnSubmitFeedback.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btnSubmitFeedback.setText("SUBMIT FEEDBACK");
        btnSubmitFeedback.setPreferredSize(new java.awt.Dimension(400, 42));
        btnSubmitFeedback.setFocusPainted(false);
        btnSubmitFeedback.addActionListener(this::btnSubmitFeedbackActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFeedbackTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFeedbackSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFeedbackDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbFeedbackDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFeedbackRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbFeedbackRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFeedbackComments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrFeedbackComments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubmitFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblFeedbackTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFeedbackSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFeedbackDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbFeedbackDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFeedbackRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbFeedbackRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFeedbackComments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrFeedbackComments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSubmitFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Populates the doctor combo box directly from users.txt via fileUtils, filtering to Role == "Doctor"
    private void loadDoctors() {
        cmbFeedbackDoctor.removeAllItems();
        cmbFeedbackDoctor.addItem("Select Doctor");
        java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
        for (String[] row : users.values()) {
            if ("Doctor".equalsIgnoreCase(row[1].trim())) {
                cmbFeedbackDoctor.addItem(row[0].trim() + " - " + row[2].trim());
            }
        }
    }


    private static final String FEEDBACK_HEADER =
            "FeedbackID,PatientID,DoctorID,Rating,Comment,Date";

    private void btnSubmitFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitFeedbackActionPerformed
        String selectedDoctor = (String) cmbFeedbackDoctor.getSelectedItem();
        if (selectedDoctor == null || selectedDoctor.equals("Select Doctor")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a doctor.");
            return;
        }
        String comments = txtFeedbackComments.getText().trim();
        if (comments.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please write a short comment before submitting.");
            return;
        }
        String doctorId = selectedDoctor.split(" - ")[0];
        String rating = (String) cmbFeedbackRating.getSelectedItem();
        String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());

        // Commas are the column separator here, so strip them (and any stray newlines) from free text.
        String cleanComment = comments.replace(",", " ").replace("\r", " ").replace("\n", " ").trim();

        java.nio.file.Path file = java.nio.file.Paths.get("feedback.txt");

        try {
            if (!java.nio.file.Files.exists(file)) {
                java.nio.file.Files.write(file,
                        (FEEDBACK_HEADER + System.lineSeparator()).getBytes(java.nio.charset.StandardCharsets.UTF_8),
                        java.nio.file.StandardOpenOption.CREATE);
            }
            String feedbackId = generateNextFeedbackId(file);
            String line = String.join(",", feedbackId, patient.getUserID(), doctorId, rating, cleanComment, today)
                    + System.lineSeparator();
            java.nio.file.Files.write(file, line.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND);
            javax.swing.JOptionPane.showMessageDialog(this, "Thank you, your feedback has been saved.");
            cmbFeedbackDoctor.setSelectedIndex(0);
            cmbFeedbackRating.setSelectedIndex(0);
            txtFeedbackComments.setText("");
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not save your feedback: " + ex.getMessage());
        }
    }

    private String generateNextFeedbackId(java.nio.file.Path file) {
        int highest = 0;
        try {
            int lineNumber = 0;
            for (String line : java.nio.file.Files.readAllLines(file, java.nio.charset.StandardCharsets.UTF_8)) {
                lineNumber++;
                if (line.isBlank() || (lineNumber == 1 && line.trim().equalsIgnoreCase(FEEDBACK_HEADER))) continue;
                String idField = line.split(",", -1)[0].trim();
                if (idField.matches("(?i)FB\\d+")) {
                    int number = Integer.parseInt(idField.substring(2));
                    highest = Math.max(highest, number);
                }
            }
        } catch (java.io.IOException ignored) {
        }
        return String.format("FB%03d", highest + 1);

    }//GEN-LAST:event_btnSubmitFeedbackActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSubmitFeedback;
    private javax.swing.JComboBox cmbFeedbackDoctor;
    private javax.swing.JComboBox cmbFeedbackRating;
    private javax.swing.JLabel lblFeedbackComments;
    private javax.swing.JLabel lblFeedbackDoctor;
    private javax.swing.JLabel lblFeedbackRating;
    private javax.swing.JLabel lblFeedbackSubtitle;
    private javax.swing.JLabel lblFeedbackTitle;
    private javax.swing.JScrollPane scrFeedbackComments;
    private javax.swing.JTextArea txtFeedbackComments;
    // End of variables declaration//GEN-END:variables
}
