/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;
import java.io.*;

// INHERITANCE: Keyword extends.
public class Issue_Prescription extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Issue_Prescription.class.getName());
    
    // ENCAPSULATION and STATE:
    // By keeping the loggedInDoctor private, we encapsulate the session state.
    // No other window can accidentally change this doctor object.
    
    private Doctor loggedInDoctor; 

    public Issue_Prescription(Doctor doctor) {
        initComponents();
        this.loggedInDoctor = doctor;
        
        // ABSTRACTION:
        // Calling fileUtils.loadPatientList() here.
        // To load the patient's name and id into the combo box.
        patientCmb.setModel(new javax.swing.DefaultComboBoxModel<>(fileUtils.loadPatientList()));
        
        medicationNameCmb.addActionListener(this::medicationNameCmbActionPerformed);
        medicationNameCmbActionPerformed(null); // Trigger once immediately so Dosage/Quantity aren't empty on load
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        patientIdLbl = new javax.swing.JLabel();
        medicationNameLbl = new javax.swing.JLabel();
        medicationNameCmb = new javax.swing.JComboBox<>();
        dosageFieldLbl = new javax.swing.JLabel();
        dosageFieldCmb = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        patientPastRecordsTbl = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        quantityCmb = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        saveBtn = new javax.swing.JButton();
        exitBtn = new javax.swing.JButton();
        patientCmb = new javax.swing.JComboBox<>();
        dltBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("ISSUE PRESCRIPTION");

        patientIdLbl.setText("PATIENT ID");

        medicationNameLbl.setText("MEDICATION NAME");

        medicationNameCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Paracetamol", "Ibuprofen", "Amoxicillin", "Aspirin", "Salbutamol Inhaler", "Paracetamol Syrup", "Amoxicillin Syrup", "Hydrocortisone Cream", "Betamethasone Cream" }));
        medicationNameCmb.addActionListener(this::medicationNameCmbActionPerformed);

        dosageFieldLbl.setText("DOSAGE FIELD");

        dosageFieldCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1000mg - Twice daily", "500mg - Once daily", "500mg - Twice daily", "250mg - Once daily", "10mg - Once daily", "2-6 puffs - As needed", "2 puffs - Twice daily", "5ml - Twice daily", "10ml - Twice daily", "Apply thinly - Once daily", "Apply thinly - Twice daily" }));

        jLabel5.setText("PATIENT'S PAST RECORD(S)");

        patientPastRecordsTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Date", "Patient's Name", "Medication Name", "Dosage Field", "Quantity"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(patientPastRecordsTbl);
        if (patientPastRecordsTbl.getColumnModel().getColumnCount() > 0) {
            patientPastRecordsTbl.getColumnModel().getColumn(0).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(1).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(2).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(3).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(4).setResizable(false);
        }

        jLabel2.setText("QUANTITY");

        quantityCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 tablet", "2 tablets", "3 tablets", "1 bottle (100ml)", "2 bottles (200ml)", "1 tube", "1 inhaler" }));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("HMS");

        saveBtn.setBackground(new java.awt.Color(51, 204, 255));
        saveBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        saveBtn.setForeground(new java.awt.Color(51, 51, 51));
        saveBtn.setText("SAVE");
        saveBtn.addActionListener(this::saveBtnActionPerformed);

        exitBtn.setBackground(new java.awt.Color(51, 204, 255));
        exitBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        exitBtn.setForeground(new java.awt.Color(51, 51, 51));
        exitBtn.setText("EXIT TO DOCTOR MENU");
        exitBtn.addActionListener(this::exitBtnActionPerformed);

        patientCmb.addActionListener(this::patientCmbActionPerformed);

        dltBtn.setBackground(new java.awt.Color(51, 204, 255));
        dltBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        dltBtn.setForeground(new java.awt.Color(0, 0, 0));
        dltBtn.setText("DELETE PATIENT'S RECORD");
        dltBtn.addActionListener(this::dltBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(medicationNameLbl)
                                            .addComponent(jLabel2)
                                            .addComponent(quantityCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(medicationNameCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(26, 26, 26)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(dosageFieldLbl)
                                            .addComponent(dosageFieldCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(patientIdLbl)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(patientCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 778, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(3, 3, 3)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(dltBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(saveBtn)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(exitBtn)))))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(21, 21, 21))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(patientIdLbl)
                            .addComponent(patientCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(medicationNameLbl)
                            .addComponent(dosageFieldLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(dosageFieldCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(medicationNameCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(quantityCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 145, Short.MAX_VALUE)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(saveBtn)
                            .addComponent(exitBtn))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(dltBtn)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
            // TODO add your handling code here:
        String selectedPatient = (String) patientCmb.getSelectedItem();

        if (selectedPatient == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a patient.");
            return;
        }

        String patientID = selectedPatient.split(" - ")[0];
        String medication = (String) medicationNameCmb.getSelectedItem();
        String dosage = (String) dosageFieldCmb.getSelectedItem();
        String quantity = (String) quantityCmb.getSelectedItem();

        String prescriptionID = "RX" + System.currentTimeMillis();
        
        // DELEGATION (OOP Design):
        // The GUI does not write to the text file. 
        // It simply gathers the strings from the dropdowns and gives the work 
        // to the Doctor object.
        // loggedInDoctor.issuePrescription(...).
        
        // The "behavior" of issuing a prescription is correctly encapsulated 
        // inside the Doctor class, not the GUI.

        boolean success = loggedInDoctor.issuePrescription(prescriptionID, patientID, medication, dosage, quantity);

        if (success) {
            javax.swing.JOptionPane.showMessageDialog(this, "Prescription issued successfully.");
            loadPastRecords(patientID);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to save prescription.");
        }
        
    }//GEN-LAST:event_saveBtnActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        Doctor_Sub_Menu sp = new Doctor_Sub_Menu(loggedInDoctor);
        sp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_exitBtnActionPerformed

    private void patientCmbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_patientCmbActionPerformed
        // TODO add your handling code here:
        String selectedPatient = (String) patientCmb.getSelectedItem();
        if (selectedPatient != null && !selectedPatient.isEmpty()) {
            String patientID = selectedPatient.split(" - ")[0].trim();
            loadPastRecords(patientID);
        }
    }

    private void loadPastRecords(String patientID){
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) patientPastRecordsTbl.getModel();
        model.setRowCount(0);

        // try and catch block to prevent program from crashing in case the file is not created yet or deleted.
        try (BufferedReader reader = new BufferedReader(new FileReader("prescriptions.txt"))) {
            String line = reader.readLine(); //Skip header line

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] tokens = line.split(",");
                if (tokens.length >= 7) {
                    String recordPatientID = tokens[2].trim();

                    if (recordPatientID.equalsIgnoreCase(patientID)) {
                        String date = tokens[3].trim();
                        String medication = tokens[4].trim();
                        String dosage = tokens[5].trim();
                        String quantity = tokens[6].trim();
                        
                        // Fetch patient name if formatted as "ID - Name"
                        String patientName = getPatientName(patientID);

                        // 5 elements to match the 5 table columns
                        model.addRow(new Object[]{date, patientName, medication, dosage, quantity});
                    }
                }
            }
        } catch (IOException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error reading prescriptions file", ex);
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading patient past records.", "File Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getPatientName(String patientID) {
        /*
         * PRESENTATION NOTE - ABSTRACTION:
         * Reusing our fileUtils tool again to quickly grab the patient's name without 
         * writing duplicate file-reading code.
         */
        java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
        String[] user = users.get(patientID);
        return (user != null) ? user[2] : patientID; 
        
    }//GEN-LAST:event_patientCmbActionPerformed

    private void dltBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dltBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = patientPastRecordsTbl.getSelectedRow();

        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a prescription record from the table to delete.");
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this prescription record?",
            "Confirm Deletion",
            javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            String selectedPatient = (String) patientCmb.getSelectedItem();
            if (selectedPatient == null) return;

            String patientID = selectedPatient.split(" - ")[0].trim();

            //Columns: Date=0, Patient's Name=1, Medication=2, Dosage=3, Quantity=4
            String date = (String) patientPastRecordsTbl.getValueAt(selectedRow, 0);
            String medication = (String) patientPastRecordsTbl.getValueAt(selectedRow, 2);
            String dosage = (String) patientPastRecordsTbl.getValueAt(selectedRow, 3);
            String quantity = (String) patientPastRecordsTbl.getValueAt(selectedRow, 4);

            boolean success = loggedInDoctor.deletePrescription(patientID, date, medication, dosage, quantity);

            if (success) {
                javax.swing.JOptionPane.showMessageDialog(this, "Prescription deleted successfully.");
                loadPastRecords(patientID);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Failed to delete prescription.");
            }
        }   
    }//GEN-LAST:event_dltBtnActionPerformed

    // DYNAMIC UI LOGIC:
    // When the user changes the medication, 
    // the system automatically wipes and refills the dosage and quantity combo boxes 
    // based on whether it is a Syrup, Cream, Inhaler, or Tablet.
    
    private void medicationNameCmbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medicationNameCmbActionPerformed
        // TODO add your handling code here:
        String selectedMed = (String) medicationNameCmb.getSelectedItem();
        if (selectedMed == null) return;

        dosageFieldCmb.removeAllItems();
        quantityCmb.removeAllItems();

        if (selectedMed.contains("Syrup")) {
            dosageFieldCmb.addItem("5ml - Once daily");
            dosageFieldCmb.addItem("5ml - Twice daily");
            dosageFieldCmb.addItem("10ml - Twice daily");
            quantityCmb.addItem("1 bottle (100ml)");
            quantityCmb.addItem("2 bottles (200ml)");

        } else if (selectedMed.contains("Cream")) {
            dosageFieldCmb.addItem("Apply thinly - Once daily");
            dosageFieldCmb.addItem("Apply thinly - Twice daily");
            quantityCmb.addItem("1 tube");

        } else if (selectedMed.contains("Inhaler")) {
            dosageFieldCmb.addItem("2 puffs - As needed");
            dosageFieldCmb.addItem("2 puffs - Twice daily");
            quantityCmb.addItem("1 inhaler");

        } else {
            // Tablet-based medications: Paracetamol, Ibuprofen, Amoxicillin, Aspirin
            dosageFieldCmb.addItem("1000mg - Once daily");
            dosageFieldCmb.addItem("1000mg - Twice daily");
            dosageFieldCmb.addItem("500mg - Once daily");
            dosageFieldCmb.addItem("500mg - Twice daily");
            dosageFieldCmb.addItem("500mg - Three times daily");
            dosageFieldCmb.addItem("250mg - Once daily");
            dosageFieldCmb.addItem("250mg - Twice daily");
            dosageFieldCmb.addItem("10mg - Once daily");
            quantityCmb.addItem("1 tablet");
            quantityCmb.addItem("2 tablets");
            quantityCmb.addItem("3 tablets");
        }
    }//GEN-LAST:event_medicationNameCmbActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dltBtn;
    private javax.swing.JComboBox<String> dosageFieldCmb;
    private javax.swing.JLabel dosageFieldLbl;
    private javax.swing.JButton exitBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> medicationNameCmb;
    private javax.swing.JLabel medicationNameLbl;
    private javax.swing.JComboBox<String> patientCmb;
    private javax.swing.JLabel patientIdLbl;
    private javax.swing.JTable patientPastRecordsTbl;
    private javax.swing.JComboBox<String> quantityCmb;
    private javax.swing.JButton saveBtn;
    // End of variables declaration//GEN-END:variables
}
