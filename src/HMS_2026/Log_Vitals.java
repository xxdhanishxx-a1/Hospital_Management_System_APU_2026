/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;
import java.io.*;

public class Log_Vitals extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Log_Vitals.class.getName());
    
    // ENCAPSULATION and STATE MANAGEMENT:
    // Keeping the loggedInDoctor object private. This securely encapsulates the 
    // current session state so this window always knows which doctor is logging the vitals.
    
    private Doctor loggedInDoctor; 

    public Log_Vitals(Doctor doctor) {
        initComponents();
        this.loggedInDoctor = doctor;
        
        // ABSTRACTION:
        // We call fileUtils.loadPatientList() to populate the patient dropdown box. 
        
        patientCmb.setModel(new javax.swing.DefaultComboBoxModel<>(fileUtils.loadPatientList()));
        patientCmb.addActionListener(this::patientCmbActionPerformed); 
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jRadioButton1 = new javax.swing.JRadioButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        patienIdLbl = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        bpTxt = new javax.swing.JTextField();
        tempTxt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        feverCmb = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        patientPastRecordsTbl = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        consultationScrollPaneTxt = new javax.swing.JTextArea();
        saveBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        exitBtn = new javax.swing.JButton();
        patientCmb = new javax.swing.JComboBox<>();
        jComboBox1 = new javax.swing.JComboBox<>();
        dltBtn = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jRadioButton1.setText("jRadioButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("HMS");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("LOG VITALS AND CONSULTATION NOTES");

        patienIdLbl.setText("PATIENT ID");

        jLabel4.setText("PATIENT'S PAST RECORD(S)");

        jLabel5.setText("BLOOD PRESSURE");

        jLabel6.setText("TEMPERATURE");

        jLabel7.setText("PULSE");

        bpTxt.addActionListener(this::bpTxtActionPerformed);

        jLabel3.setText("FEVER");

        feverCmb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "YES", "NO" }));

        jLabel8.setText("CONSULTATION NOTES");

        patientPastRecordsTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Blood Presure", "Temperature (°C)", "Pulse", "Fever", "Consultation Notes", "Patient's Name", "Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(patientPastRecordsTbl);
        if (patientPastRecordsTbl.getColumnModel().getColumnCount() > 0) {
            patientPastRecordsTbl.getColumnModel().getColumn(0).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(1).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(2).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(5).setResizable(false);
            patientPastRecordsTbl.getColumnModel().getColumn(6).setResizable(false);
        }

        consultationScrollPaneTxt.setColumns(20);
        consultationScrollPaneTxt.setRows(5);
        jScrollPane3.setViewportView(consultationScrollPaneTxt);

        saveBtn.setBackground(new java.awt.Color(51, 204, 255));
        saveBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        saveBtn.setForeground(new java.awt.Color(0, 0, 0));
        saveBtn.setText("SAVE");
        saveBtn.addActionListener(this::saveBtnActionPerformed);

        clearBtn.setBackground(new java.awt.Color(51, 204, 255));
        clearBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        clearBtn.setForeground(new java.awt.Color(0, 0, 0));
        clearBtn.setText("CLEAR");
        clearBtn.addActionListener(this::clearBtnActionPerformed);

        exitBtn.setBackground(new java.awt.Color(51, 204, 255));
        exitBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        exitBtn.setForeground(new java.awt.Color(0, 0, 0));
        exitBtn.setText("EXIT TO DOCTOR MENU");
        exitBtn.addActionListener(this::exitBtnActionPerformed);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Below 40 bpm (Very Low)", "40 - 59 bpm (Low / Athletic)", "60 - 100 bpm (Normal Resting Adult)", "101 - 120 bpm (Elevated)", "121 - 150 bpm (High)", "Above 150 bpm (Very High)" }));

        dltBtn.setBackground(new java.awt.Color(51, 204, 255));
        dltBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        dltBtn.setForeground(new java.awt.Color(0, 0, 0));
        dltBtn.setText("DELETE");
        dltBtn.addActionListener(this::dltBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(207, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(852, 852, 852))
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(61, 61, 61)
                        .addComponent(feverCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(exitBtn)
                                .addGap(18, 18, 18)
                                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(patienIdLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(bpTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                                            .addComponent(tempTxt))
                                        .addGap(18, 18, 18)
                                        .addComponent(clearBtn))
                                    .addComponent(patientCmb, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dltBtn))
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 955, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(1366, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(patienIdLbl)
                            .addComponent(patientCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(bpTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(tempTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(clearBtn))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(feverCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(saveBtn)
                            .addComponent(exitBtn))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(dltBtn))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 65, Short.MAX_VALUE)))
                .addGap(1, 1, 1)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bpTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bpTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bpTxtActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        Doctor_Sub_Menu sp = new Doctor_Sub_Menu(loggedInDoctor);
        sp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_exitBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        bpTxt.setText(""); // Blood pressure
        tempTxt.setText(""); // Temperature
        consultationScrollPaneTxt.setText(""); // Consultation notes
        
    }//GEN-LAST:event_clearBtnActionPerformed

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        // TODO add your handling code here:    
        String selectedPatient = (String) patientCmb.getSelectedItem();

        if (selectedPatient == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a patient.");
            return;
        }

        String patientID = selectedPatient.split(" - ")[0];
        String bp = bpTxt.getText().trim();
        String temp = tempTxt.getText().trim();
        String pulse = (String) jComboBox1.getSelectedItem(); // Pulse range,Example:"60 - 100 bpm (Normal Resting Adult)"
        String fever = (String) feverCmb.getSelectedItem();   // YES / NO
        String notes = consultationScrollPaneTxt.getText().trim();
        notes = notes.replace(",", ";"); // Prevents commas from breaking the CSV file structure

        // DATA VALIDATION:
        // Before processing or saving, data integrity is ensured. 

        // Blood pressure must look like "120/80" - two 2-3 digit numbers separated by a slash
        // ! - Negation
        if (!bp.matches("\\d{2,3}/\\d{2,3}")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Blood pressure must be in the format 120/80.");
            return;
        }

        // Temperature must be a realistic human body temperature range in degree Celsius
        try {
            // Converting the value from string into double from the text field.
            double tempValue = Double.parseDouble(temp);
            if (tempValue < 30.0 || tempValue > 45.0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Temperature must be between 30°C and 45°C.");
                return;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Temperature must be a valid number.");
            return;
        }

        if (notes.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter consultation notes.");
            return;
        }

        // Saving the information.
        // DELEGATION (OOP Design Pattern):
        // Notice that the GUI does not handle writing to "medical_records.txt" directly. 
        // It delegates this responsibility to the Doctor object by calling 
        // loggedInDoctor.logConsultation(...).
        // This encapsulates the business logic inside the Doctor class where it belongs.
        
        boolean success = loggedInDoctor.logConsultation(patientID, bp, temp, pulse, fever, notes);

        if (success) {
            javax.swing.JOptionPane.showMessageDialog(this, "Consultation logged successfully.");
            loadPastRecords(patientID); // Refresh table immediately
            clearBtnActionPerformed(null); // Reuse clear logic to reset the form
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to save consultation record.");
        }
    }        
     

    private void patientCmbActionPerformed(java.awt.event.ActionEvent evt) {
        String selected = (String) patientCmb.getSelectedItem();
        if (selected == null) return;
            String patientID = selected.split(" - ")[0];
            loadPastRecords(patientID);
        }

    private void loadPastRecords(String patientID) {
            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) patientPastRecordsTbl.getModel();
            model.setRowCount(0);

            // EXCEPTION HANDLING (Try-Catch and System Exceptions):
            // Java's BufferedReader generates an IOException if "medical_records.txt" is missing or inaccessible.
            // Just need to catch the exception to prevent the program from crashing.

            try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("medical_records.txt"))) {
                String line;
                br.readLine(); // Skip header
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    // Medical_records.txt: RecordID,DoctorID,PatientID,Date,BloodPressure,Temperature,Pulse,Fever,ConsultationNotes
                    if (parts.length >= 9 && parts[2].trim().equals(patientID)) {
                        String patientName = getPatientName(patientID);
                        model.addRow(new Object[]{ parts[4], parts[5], parts[6], parts[7], parts[8], patientName, parts[3] });
                        // Columns: Blood Pressure, Temperature, Pulse, Fever, Notes, Patient's Name, Date
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading medical_records.txt: " + e.getMessage());
            }
        }

    private String getPatientName(String patientID) {
            java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
            String[] user = users.get(patientID);
            return (user != null) ? user[2] : patientID;         
    }//GEN-LAST:event_saveBtnActionPerformed

    
    private void dltBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dltBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = patientPastRecordsTbl.getSelectedRow();

        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to delete.");
            return;
        }

        String selectedPatient = (String) patientCmb.getSelectedItem();
        if (selectedPatient == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "No patient selected.");
            return;
        }
        String patientID = selectedPatient.split(" - ")[0];

        //Columns: Blood Pressure=0, Temperature=1, Pulse=2, Fever=3, Consultation Notes=4, Patient's Name=5, Date=6
        String bp = (String) patientPastRecordsTbl.getValueAt(selectedRow, 0);
        String temp = (String) patientPastRecordsTbl.getValueAt(selectedRow, 1);
        String pulse = (String) patientPastRecordsTbl.getValueAt(selectedRow, 2);
        String fever = (String) patientPastRecordsTbl.getValueAt(selectedRow, 3);
        String notes = (String) patientPastRecordsTbl.getValueAt(selectedRow, 4);
        String date = (String) patientPastRecordsTbl.getValueAt(selectedRow, 6);

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
            "Delete this consultation record?",
            "Confirm Delete",
            javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        
        // DELEGATION FOR DELETION:
        // When saving, the deletion is delegated to the Doctor object 
        // (loggedInDoctor.deleteConsultation).
        // The GUI simply coordinates the UI feedback and confirms the action with the user.
        
        boolean success = loggedInDoctor.deleteConsultation(patientID, date, bp, temp, pulse, fever, notes);

        if (success) {
            javax.swing.JOptionPane.showMessageDialog(this, "Record deleted successfully.");
            loadPastRecords(patientID);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not delete, matching record not found.");
        }
        
    }//GEN-LAST:event_dltBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField bpTxt;
    private javax.swing.JButton clearBtn;
    private javax.swing.JTextArea consultationScrollPaneTxt;
    private javax.swing.JButton dltBtn;
    private javax.swing.JButton exitBtn;
    private javax.swing.JComboBox<String> feverCmb;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel patienIdLbl;
    private javax.swing.JComboBox<String> patientCmb;
    private javax.swing.JTable patientPastRecordsTbl;
    private javax.swing.JButton saveBtn;
    private javax.swing.JTextField tempTxt;
    // End of variables declaration//GEN-END:variables
}
