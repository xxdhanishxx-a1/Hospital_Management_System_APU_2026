/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;


public class View_Profile extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(View_Profile.class.getName());
    
    // ENCAPSULATION and STATE MANAGEMENT:
    // This private variable holds the specific Doctor object that was passed from the 
    // previous screen. Keeping it private ensures that no other part of the program can 
    // randomly swap out the profile we are looking at.
    
    private Doctor loggedInDoctor; 

    // Constructor
    public View_Profile(Doctor doctor) {
        initComponents();
        
        // Save the passed object to our private variable
        this.loggedInDoctor = doctor;
        
        // Dynamically update the GUI label using a Getter (Encapsulation)
        welcomeLbl.setText("Hello " + doctor.getUserName());

        // ABSTRACTION:
        // Calling loadProfileDetails() here in the constructor. 
        // The constructor doesn't need to know HOW the text files are read or HOW the 
        // table is built.
        // It just issues the command and the complexity is hidden in the method below.
        loadProfileDetails();
    }
    
    // MODULARITY & REUSE:
    // Pulls together the doctor's Age (from users.txt), Speciality (already on the
    // Doctor object) and their assigned Medical Manager (from doctor_assignments.txt)
    // into a single display row.
    private void loadProfileDetails() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) personalProfileTbl.getModel();
        model.setRowCount(0);
        
        // ABSTRACTION (Using fileUtils):
        // Using fileUtils class since the doctor's age is required, 
        // but we don't have to write try-catch blocks or BufferedReaders here in the GUI. 
        // The abstract fileUtils tool is simply called and it hands the data safely.

        java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
        String[] userRow = users.get(loggedInDoctor.getUserID());
        String age = (userRow != null) ? userRow[6].trim() : "NA"; // Age is index 6 in users.txt

        // Grabbing data directly from our encapsulated Doctor object
        String speciality = loggedInDoctor.getSpeciality();

        String managerName = fileUtils.getManagerNameForDoctor(loggedInDoctor.getUserID());
        if (managerName == null || managerName.isEmpty()) {
            managerName = "Pending"; // No manager assigned yet
        }

        // Add the retrieved data to the GUI table
        model.addRow(new Object[]{ age, speciality, managerName });
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        welcomeLbl = new javax.swing.JLabel();
        exitBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        personalProfileTbl = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        welcomeLbl.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        exitBtn.setBackground(new java.awt.Color(51, 204, 255));
        exitBtn.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        exitBtn.setForeground(new java.awt.Color(0, 0, 0));
        exitBtn.setText("EXIT TO DOCTOR MENU");
        exitBtn.addActionListener(this::exitBtnActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("PERSONAL PROFILE");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("HMS");

        personalProfileTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Age", "Speciality", "Medical Manager Name"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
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
        jScrollPane1.setViewportView(personalProfileTbl);
        if (personalProfileTbl.getColumnModel().getColumnCount() > 0) {
            personalProfileTbl.getColumnModel().getColumn(0).setResizable(false);
            personalProfileTbl.getColumnModel().getColumn(1).setResizable(false);
            personalProfileTbl.getColumnModel().getColumn(2).setResizable(false);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(welcomeLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(297, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(276, 276, 276)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(exitBtn))))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 15, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(welcomeLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(exitBtn))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // MAINTAINING STATE:
    // When the user wants to go back, we don't just open a blank Doctor_Sub_Menu. 
    // We pass our 'loggedInDoctor' object BACK into the menu. This ensures the 
    // program remembers who is logged in no matter how many screens they click through.
    
    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        Doctor_Sub_Menu sp = new Doctor_Sub_Menu(loggedInDoctor);
        sp.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_exitBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton exitBtn;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable personalProfileTbl;
    private javax.swing.JLabel welcomeLbl;
    // End of variables declaration//GEN-END:variables
}
