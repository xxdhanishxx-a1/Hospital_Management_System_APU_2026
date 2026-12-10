/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

/**
 *
 * @author S Muath
 */
public class AppointmentsPanel extends javax.swing.JPanel {

    private final Patient patient;
    private final java.nio.file.Path appointmentsFile = java.nio.file.Paths.get("appointments.txt");
    private final javax.swing.table.DefaultTableModel myAppointmentsModel = new javax.swing.table.DefaultTableModel(
            new String[]{"Appt ID", "Doctor", "Date", "Time", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };

    public AppointmentsPanel(Patient patient) {
        this.patient = patient;
        initComponents();
        tblMyAppointments.setModel(myAppointmentsModel);
        loadAppointments();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblAppointmentsTitle = new javax.swing.JLabel();
        lblAppointmentsTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblAppointmentsTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblAppointmentsTitle.setText("Appointments");
        lblAppointmentsTitle.setPreferredSize(new java.awt.Dimension(400, 40));
        lblAppointmentsSubtitle = new javax.swing.JLabel();
        lblAppointmentsSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblAppointmentsSubtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblAppointmentsSubtitle.setText("Book an open slot, or manage a booking you already have");
        lblAppointmentsSubtitle.setPreferredSize(new java.awt.Dimension(500, 26));
        lblBookingFormTitle = new javax.swing.JLabel();
        lblBookingFormTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblBookingFormTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        lblBookingFormTitle.setText("Book a Slot");
        lblSelectSlot = new javax.swing.JLabel();
        lblSelectSlot.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblSelectSlot.setText("Available Slot");
        cmbAvailableSlots = new javax.swing.JComboBox();
        cmbAvailableSlots.setPreferredSize(new java.awt.Dimension(310, 36));
        cmbAvailableSlots.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Slot" }));
        btnBookSlot = new javax.swing.JButton();
        btnBookSlot.setBackground(new java.awt.Color(40, 188, 180));
        btnBookSlot.setForeground(new java.awt.Color(255, 255, 255));
        btnBookSlot.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        btnBookSlot.setText("BOOK");
        btnBookSlot.setPreferredSize(new java.awt.Dimension(310, 38));
        btnBookSlot.setFocusPainted(false);
        btnBookSlot.addActionListener(this::btnBookSlotActionPerformed);
        btnRefreshSlots = new javax.swing.JButton();
        btnRefreshSlots.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        btnRefreshSlots.setText("REFRESH SLOTS");
        btnRefreshSlots.setPreferredSize(new java.awt.Dimension(310, 32));
        btnRefreshSlots.setFocusPainted(false);
        btnRefreshSlots.addActionListener(this::btnRefreshSlotsActionPerformed);
        pnlBookingForm = new javax.swing.JPanel();
        pnlBookingForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlBookingForm.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 220, 230)));
        pnlBookingForm.setPreferredSize(new java.awt.Dimension(360, 300));

        javax.swing.GroupLayout pnlBookingFormLayout = new javax.swing.GroupLayout(pnlBookingForm);
        pnlBookingForm.setLayout(pnlBookingFormLayout);
        pnlBookingFormLayout.setHorizontalGroup(
            pnlBookingFormLayout.createSequentialGroup()
                .addContainerGap(24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlBookingFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBookingFormTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSelectSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbAvailableSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBookSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefreshSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlBookingFormLayout.setVerticalGroup(
            pnlBookingFormLayout.createSequentialGroup()
                .addContainerGap(20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblBookingFormTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSelectSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbAvailableSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBookSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRefreshSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        lblMyAppointmentsTitle = new javax.swing.JLabel();
        lblMyAppointmentsTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblMyAppointmentsTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        lblMyAppointmentsTitle.setText("My Appointments");
        tblMyAppointments = new javax.swing.JTable();
        tblMyAppointments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] { },
            new String [] { "Appt ID", "Doctor", "Date", "Time", "Status" }
        ) {
            public boolean isCellEditable(int row, int column) { return false; }
        });
        tblMyAppointments.getTableHeader().setReorderingAllowed(false);
        scrMyAppointments = new javax.swing.JScrollPane();
        scrMyAppointments.setPreferredSize(new java.awt.Dimension(460, 210));
        scrMyAppointments.setViewportView(tblMyAppointments);
        btnCancelAppointment = new javax.swing.JButton();
        btnCancelAppointment.setBackground(new java.awt.Color(235, 75, 85));
        btnCancelAppointment.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelAppointment.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        btnCancelAppointment.setText("CANCEL");
        btnCancelAppointment.setFocusPainted(false);
        btnCancelAppointment.addActionListener(this::btnCancelAppointmentActionPerformed);
        btnRescheduleAppointment = new javax.swing.JButton();
        btnRescheduleAppointment.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        btnRescheduleAppointment.setText("RESCHEDULE");
        btnRescheduleAppointment.setFocusPainted(false);
        btnRescheduleAppointment.addActionListener(this::btnRescheduleAppointmentActionPerformed);
        pnlMyApptActions = new javax.swing.JPanel();

        javax.swing.GroupLayout pnlMyApptActionsLayout = new javax.swing.GroupLayout(pnlMyApptActions);
        pnlMyApptActions.setLayout(pnlMyApptActionsLayout);
        pnlMyApptActionsLayout.setHorizontalGroup(
            pnlMyApptActionsLayout.createSequentialGroup()
                .addContainerGap(24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnCancelAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRescheduleAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlMyApptActionsLayout.setVerticalGroup(
            pnlMyApptActionsLayout.createSequentialGroup()
                .addContainerGap(20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlMyApptActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRescheduleAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlMyAppointments = new javax.swing.JPanel();
        pnlMyAppointments.setBackground(new java.awt.Color(255, 255, 255));
        pnlMyAppointments.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 220, 230)));
        pnlMyAppointments.setPreferredSize(new java.awt.Dimension(500, 300));

        javax.swing.GroupLayout pnlMyAppointmentsLayout = new javax.swing.GroupLayout(pnlMyAppointments);
        pnlMyAppointments.setLayout(pnlMyAppointmentsLayout);
        pnlMyAppointmentsLayout.setHorizontalGroup(
            pnlMyAppointmentsLayout.createSequentialGroup()
                .addContainerGap(24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlMyAppointmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMyAppointmentsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrMyAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlMyApptActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlMyAppointmentsLayout.setVerticalGroup(
            pnlMyAppointmentsLayout.createSequentialGroup()
                .addContainerGap(20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblMyAppointmentsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrMyAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlMyApptActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlAppointmentsBoth = new javax.swing.JPanel();

        javax.swing.GroupLayout pnlAppointmentsBothLayout = new javax.swing.GroupLayout(pnlAppointmentsBoth);
        pnlAppointmentsBoth.setLayout(pnlAppointmentsBothLayout);
        pnlAppointmentsBothLayout.setHorizontalGroup(
            pnlAppointmentsBothLayout.createSequentialGroup()
                .addContainerGap(24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(pnlBookingForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlMyAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlAppointmentsBothLayout.setVerticalGroup(
            pnlAppointmentsBothLayout.createSequentialGroup()
                .addContainerGap(20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlAppointmentsBothLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pnlBookingForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlMyAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAppointmentsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAppointmentsSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlAppointmentsBoth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addContainerGap(0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblAppointmentsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblAppointmentsSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlAppointmentsBoth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    private static final String APPOINTMENTS_HEADER =
            "AppointmentID,PatientID,DoctorID,Date,Time,Status";

    private java.util.List<String[]> readAllAppointments() {
        java.util.List<String[]> rows = new java.util.ArrayList<>();

        int skippedLines = 0;
        int lineNumber = 0;

        try {
            for (String line : java.nio.file.Files.readAllLines(appointmentsFile, java.nio.charset.StandardCharsets.UTF_8)) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (lineNumber == 1 && line.trim().equalsIgnoreCase(APPOINTMENTS_HEADER)) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length == 6) {
                    rows.add(parts);
                } else {
                    skippedLines++;
                }
            }
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not load appointments: " + ex.getMessage());
        }

        if (skippedLines > 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    skippedLines + " row(s) in appointments.txt were skipped because they do not "
                            + "match the expected 6-field format:\n" + APPOINTMENTS_HEADER,
                    "Appointments Data Format Warning",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }

        return rows;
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


    private void writeAllAppointments(java.util.List<String[]> rows) {
        try {
            StringBuilder data = new StringBuilder();
            data.append(APPOINTMENTS_HEADER).append(System.lineSeparator());
            for (String[] row : rows) {
                data.append(String.join(",", row)).append(System.lineSeparator());
            }
            java.nio.file.Files.write(appointmentsFile,
                    data.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING);
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not save appointments: " + ex.getMessage());
        }
    }


    private void loadAppointments() {
        cmbAvailableSlots.removeAllItems();
        cmbAvailableSlots.addItem("Select Slot");
        myAppointmentsModel.setRowCount(0);
        for (String[] row : readAllAppointments()) {
            // [0]=ApptID [1]=PatientID [2]=DoctorID [3]=Date [4]=Time [5]=Status
            if (row[5].equalsIgnoreCase("AVAILABLE")) {
                cmbAvailableSlots.addItem(row[0] + " - " + lookupDoctorName(row[2]) + " on " + row[3] + " " + row[4]);
            } else if (row[1].equalsIgnoreCase(patient.getUserID())) {
                myAppointmentsModel.addRow(new Object[]{row[0], lookupDoctorName(row[2]), row[3], row[4], row[5]});
            }
        }
    }


    private void btnBookSlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookSlotActionPerformed
        String selected = (String) cmbAvailableSlots.getSelectedItem();
        if (selected == null || selected.equals("Select Slot")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a slot to book first.");
            return;
        }
        String appointmentId = selected.split(" - ")[0];
        java.util.List<String[]> rows = readAllAppointments();
        boolean booked = false;
        for (String[] row : rows) {
            if (row[0].equals(appointmentId) && row[5].equalsIgnoreCase("AVAILABLE")) {
                row[1] = patient.getUserID();
                row[5] = "BOOKED";
                booked = true;
                break;
            }
        }
        if (!booked) {
            javax.swing.JOptionPane.showMessageDialog(this, "That slot is no longer available. Please refresh.");
            return;
        }
        writeAllAppointments(rows);
        loadAppointments();
        javax.swing.JOptionPane.showMessageDialog(this, "Appointment " + appointmentId + " booked.");
    }//GEN-LAST:event_btnBookSlotActionPerformed


    private void btnRefreshSlotsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshSlotsActionPerformed
        loadAppointments();
    }//GEN-LAST:event_btnRefreshSlotsActionPerformed


    private void btnCancelAppointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelAppointmentActionPerformed
        int selectedRow = tblMyAppointments.getSelectedRow();
        if (selectedRow < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select one of your appointments first.");
            return;
        }
        String appointmentId = (String) myAppointmentsModel.getValueAt(selectedRow, 0);
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                "Cancel appointment " + appointmentId + "?", "Confirm Cancellation",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        java.util.List<String[]> rows = readAllAppointments();
        for (String[] row : rows) {
            if (row[0].equals(appointmentId) && row[1].equalsIgnoreCase(patient.getUserID())) {
                row[1] = "";
                row[5] = "AVAILABLE";
                break;
            }
        }
        writeAllAppointments(rows);
        loadAppointments();
        javax.swing.JOptionPane.showMessageDialog(this, "Appointment cancelled. The slot is now open again.");
    }//GEN-LAST:event_btnCancelAppointmentActionPerformed


    private void btnRescheduleAppointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRescheduleAppointmentActionPerformed
        int selectedRow = tblMyAppointments.getSelectedRow();
        if (selectedRow < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select one of your appointments first.");
            return;
        }
        String appointmentId = (String) myAppointmentsModel.getValueAt(selectedRow, 0);
        String newDate = javax.swing.JOptionPane.showInputDialog(this, "New date (dd/MM/yyyy):");
        if (newDate == null || newDate.trim().isEmpty()) {
            return;
        }
        String newTime = javax.swing.JOptionPane.showInputDialog(this, "New time (HH:mm):");
        if (newTime == null || newTime.trim().isEmpty()) {
            return;
        }
        java.util.List<String[]> rows = readAllAppointments();
        boolean updated = false;
        for (String[] row : rows) {
            if (row[0].equals(appointmentId) && row[1].equalsIgnoreCase(patient.getUserID())) {
                row[3] = newDate.trim();
                row[4] = newTime.trim();
                updated = true;
                break;
            }
        }
        if (!updated) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not find that appointment.");
            return;
        }
        writeAllAppointments(rows);
        loadAppointments();
        javax.swing.JOptionPane.showMessageDialog(this, "Appointment rescheduled.");
    }//GEN-LAST:event_btnRescheduleAppointmentActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBookSlot;
    private javax.swing.JButton btnCancelAppointment;
    private javax.swing.JButton btnRefreshSlots;
    private javax.swing.JButton btnRescheduleAppointment;
    private javax.swing.JComboBox cmbAvailableSlots;
    private javax.swing.JLabel lblAppointmentsSubtitle;
    private javax.swing.JLabel lblAppointmentsTitle;
    private javax.swing.JLabel lblBookingFormTitle;
    private javax.swing.JLabel lblMyAppointmentsTitle;
    private javax.swing.JLabel lblSelectSlot;
    private javax.swing.JPanel pnlAppointmentsBoth;
    private javax.swing.JPanel pnlBookingForm;
    private javax.swing.JPanel pnlMyAppointments;
    private javax.swing.JPanel pnlMyApptActions;
    private javax.swing.JScrollPane scrMyAppointments;
    private javax.swing.JTable tblMyAppointments;
    // End of variables declaration//GEN-END:variables
}
