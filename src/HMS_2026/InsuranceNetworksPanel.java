/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package HMS_2026;

import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class InsuranceNetworksPanel extends javax.swing.JPanel {
    
    private static final Path NETWORKS_FILE =
        Paths.get("insurance_networks.txt");

    /**
     * Creates new form InsuranceNetworksPanel
     */
    public InsuranceNetworksPanel() {
       initComponents();

    cmbPlanType.setModel(
            new javax.swing.DefaultComboBoxModel<>(
                    new String[]{
                        "Select Plan Type",
                        "Basic",
                        "Standard",
                        "Premium",
                        "Corporate",
                        "Government"
                    }
            )
    );

    cmbNetworkStatus.setModel(
            new javax.swing.DefaultComboBoxModel<>(
                    new String[]{
                        "Select Status",
                        "Active",
                        "Inactive"
                    }
            )
    );

    loadNetworks();
    }
    
    private void openInsuranceNetworksWindow() {
    javax.swing.JFrame frame =
            new javax.swing.JFrame("Insurance Networks");

    frame.setDefaultCloseOperation(
            javax.swing.JFrame.DISPOSE_ON_CLOSE
    );

    frame.setContentPane(
            new InsuranceNetworksPanel()
    );

    frame.pack();
    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
}
   private void loadNetworks() {

    DefaultTableModel model =
            (DefaultTableModel) tblNetworks.getModel();

    model.setRowCount(0);

    if (!Files.exists(NETWORKS_FILE)) {
        return;
    }

    try {
        List<String> lines = Files.readAllLines(
                NETWORKS_FILE,
                StandardCharsets.UTF_8
        );

        for (String line : lines) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",", -1);

            // New six-field format
            if (parts.length == 6) {
                model.addRow(new Object[]{
                    parts[0], // Network ID
                    parts[1], // Provider
                    parts[2], // Plan Type
                    parts[3], // Coverage
                    parts[4], // Contact
                    parts[5]  // Status
                });
            }

            // Support old five-field records
            else if (parts.length == 5) {
                model.addRow(new Object[]{
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    "",
                    parts[4]
                });
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Could not load insurance networks:\n"
                        + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
    
   private void clearNetworkForm() {

    txtNetworkId.setText("");
    txtProviderName.setText("");
    txtCoverageDetails.setText("");
    txtContactDetails.setText("");

    cmbPlanType.setSelectedIndex(0);
    cmbNetworkStatus.setSelectedIndex(0);

    tblNetworks.clearSelection();

    txtNetworkId.setEditable(true);
    txtNetworkId.requestFocus();
}
    private void saveAllNetworks() throws IOException {

    Path parentDir = NETWORKS_FILE.getParent();
    if (parentDir != null) {
        Files.createDirectories(parentDir);
    }

    DefaultTableModel model =
            (DefaultTableModel) tblNetworks.getModel();

    StringBuilder data = new StringBuilder();

    for (int row = 0; row < model.getRowCount(); row++) {

        for (int column = 0; column < 6; column++) {

            Object cellValue =
                    model.getValueAt(row, column);

            String value = cellValue == null
                    ? ""
                    : cellValue.toString()
                            .replace(",", " ");

            data.append(value);

            if (column < 5) {
                data.append(",");
            }
        }

        data.append(System.lineSeparator());
    }

    Path temporaryFile = Files.createTempFile(
            NETWORKS_FILE.getParent(),
            "insurance_networks_",
            ".tmp"
    );

    try {
        Files.write(
                temporaryFile,
                data.toString().getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
        );

        try {
            Files.move(
                    temporaryFile,
                    NETWORKS_FILE,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );

        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(
                    temporaryFile,
                    NETWORKS_FILE,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

    } catch (IOException ex) {
        Files.deleteIfExists(temporaryFile);
        throw ex;
    }
}
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNetworksTable = new javax.swing.JPanel();
        lblNetworksTableTitle = new javax.swing.JLabel();
        txtSearchNetworks = new javax.swing.JTextField();
        btnSearchNetworks = new javax.swing.JButton();
        scrNetworks = new javax.swing.JScrollPane();
        tblNetworks = new javax.swing.JTable();
        lblNetworksSubtitle = new javax.swing.JLabel();
        lblNetworksTitle = new javax.swing.JLabel();
        pnlNetworkForm = new javax.swing.JPanel();
        lblNetworkFormTitle = new javax.swing.JLabel();
        lblNetworkId = new javax.swing.JLabel();
        lblProviderName = new javax.swing.JLabel();
        lblPlanType = new javax.swing.JLabel();
        lblCoverageDetails = new javax.swing.JLabel();
        lblNetworkStatus = new javax.swing.JLabel();
        txtNetworkId = new javax.swing.JTextField();
        txtCoverageDetails = new javax.swing.JTextField();
        txtProviderName = new javax.swing.JTextField();
        cmbPlanType = new javax.swing.JComboBox<>();
        btnAddNetwork = new javax.swing.JButton();
        btnDeleteNetwork = new javax.swing.JButton();
        btnClearNetwork = new javax.swing.JButton();
        btnUpdateNetwork = new javax.swing.JButton();
        cmbNetworkStatus = new javax.swing.JComboBox<>();
        lblContactDetails = new javax.swing.JLabel();
        txtContactDetails = new javax.swing.JTextField();

        pnlNetworksTable.setBackground(new java.awt.Color(255, 255, 255));
        pnlNetworksTable.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));
        pnlNetworksTable.setPreferredSize(new java.awt.Dimension(665, 510));

        lblNetworksTableTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblNetworksTableTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblNetworksTableTitle.setText("Registered Networks");

        txtSearchNetworks.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSearchNetworks.setPreferredSize(new java.awt.Dimension(450, 38));
        txtSearchNetworks.addActionListener(this::txtSearchNetworksActionPerformed);

        btnSearchNetworks.setBackground(new java.awt.Color(3, 48, 81));
        btnSearchNetworks.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSearchNetworks.setForeground(new java.awt.Color(255, 255, 255));
        btnSearchNetworks.setText("SEARCH");
        btnSearchNetworks.setFocusPainted(false);
        btnSearchNetworks.setPreferredSize(new java.awt.Dimension(140, 38));
        btnSearchNetworks.addActionListener(this::btnSearchNetworksActionPerformed);

        scrNetworks.setPreferredSize(new java.awt.Dimension(615, 350));

        tblNetworks.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Network ID", "Insurance Provider", "Plan Type", "Coverage Details", "Contact Details", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNetworks.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblNetworks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblNetworksMouseClicked(evt);
            }
        });
        scrNetworks.setViewportView(tblNetworks);
        if (tblNetworks.getColumnModel().getColumnCount() > 0) {
            tblNetworks.getColumnModel().getColumn(0).setPreferredWidth(90);
            tblNetworks.getColumnModel().getColumn(1).setPreferredWidth(170);
            tblNetworks.getColumnModel().getColumn(2).setPreferredWidth(100);
            tblNetworks.getColumnModel().getColumn(3).setPreferredWidth(330);
            tblNetworks.getColumnModel().getColumn(4).setPreferredWidth(85);
        }

        javax.swing.GroupLayout pnlNetworksTableLayout = new javax.swing.GroupLayout(pnlNetworksTable);
        pnlNetworksTable.setLayout(pnlNetworksTableLayout);
        pnlNetworksTableLayout.setHorizontalGroup(
            pnlNetworksTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNetworksTableLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblNetworksTableTitle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(scrNetworks, javax.swing.GroupLayout.DEFAULT_SIZE, 582, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlNetworksTableLayout.createSequentialGroup()
                .addComponent(txtSearchNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(btnSearchNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlNetworksTableLayout.setVerticalGroup(
            pnlNetworksTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNetworksTableLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblNetworksTableTitle)
                .addGap(28, 28, 28)
                .addGroup(pnlNetworksTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearchNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        lblNetworksSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblNetworksSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblNetworksSubtitle.setText("Manage accepted insurance providers and plans");
        lblNetworksSubtitle.setPreferredSize(new java.awt.Dimension(550, 30));

        lblNetworksTitle.setFont(new java.awt.Font("Segoe UI", 1, 31)); // NOI18N
        lblNetworksTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblNetworksTitle.setText("Insurance Networks");
        lblNetworksTitle.setPreferredSize(new java.awt.Dimension(450, 45));

        pnlNetworkForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlNetworkForm.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));
        pnlNetworkForm.setPreferredSize(new java.awt.Dimension(360, 510));
        pnlNetworkForm.setRequestFocusEnabled(false);

        lblNetworkFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblNetworkFormTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblNetworkFormTitle.setText("Network Information");

        lblNetworkId.setText("Network ID");

        lblProviderName.setText("Insurance Provider");

        lblPlanType.setText("Plan Type");

        lblCoverageDetails.setText("Coverage Details");

        lblNetworkStatus.setText("Status");

        txtNetworkId.setBackground(new java.awt.Color(255, 255, 255));
        txtNetworkId.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNetworkId.setPreferredSize(new java.awt.Dimension(310, 38));
        txtNetworkId.addActionListener(this::txtNetworkIdActionPerformed);

        txtCoverageDetails.setBackground(new java.awt.Color(255, 255, 255));
        txtCoverageDetails.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCoverageDetails.setPreferredSize(new java.awt.Dimension(310, 38));
        txtCoverageDetails.addActionListener(this::txtCoverageDetailsActionPerformed);

        txtProviderName.setBackground(new java.awt.Color(255, 255, 255));
        txtProviderName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtProviderName.setPreferredSize(new java.awt.Dimension(310, 38));

        cmbPlanType.setBackground(new java.awt.Color(255, 255, 255));
        cmbPlanType.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbPlanType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Consultation Type", "General Consultation", "Specialist Consultation", "Emergency Consultation", "Follow-up Consultation" }));
        cmbPlanType.setPreferredSize(new java.awt.Dimension(310, 38));
        cmbPlanType.addActionListener(this::cmbPlanTypeActionPerformed);

        btnAddNetwork.setBackground(new java.awt.Color(40, 188, 180));
        btnAddNetwork.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddNetwork.setForeground(new java.awt.Color(255, 255, 255));
        btnAddNetwork.setText("ADD");
        btnAddNetwork.setFocusPainted(false);
        btnAddNetwork.setPreferredSize(new java.awt.Dimension(70, 40));
        btnAddNetwork.addActionListener(this::btnAddNetworkActionPerformed);

        btnDeleteNetwork.setBackground(new java.awt.Color(205, 55, 65));
        btnDeleteNetwork.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeleteNetwork.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteNetwork.setText("DELETE");
        btnDeleteNetwork.setFocusPainted(false);
        btnDeleteNetwork.setPreferredSize(new java.awt.Dimension(70, 40));
        btnDeleteNetwork.addActionListener(this::btnDeleteNetworkActionPerformed);

        btnClearNetwork.setBackground(new java.awt.Color(225, 230, 235));
        btnClearNetwork.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClearNetwork.setForeground(new java.awt.Color(3, 48, 81));
        btnClearNetwork.setText("CLEAR");
        btnClearNetwork.setFocusPainted(false);
        btnClearNetwork.setPreferredSize(new java.awt.Dimension(70, 40));
        btnClearNetwork.addActionListener(this::btnClearNetworkActionPerformed);

        btnUpdateNetwork.setBackground(new java.awt.Color(3, 48, 81));
        btnUpdateNetwork.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUpdateNetwork.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateNetwork.setText("UPDATE");
        btnUpdateNetwork.setFocusPainted(false);
        btnUpdateNetwork.setPreferredSize(new java.awt.Dimension(70, 40));
        btnUpdateNetwork.addActionListener(this::btnUpdateNetworkActionPerformed);

        cmbNetworkStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Status", "Active", "Inactive" }));

        lblContactDetails.setText(" Contact Details");

        txtContactDetails.setPreferredSize(new java.awt.Dimension(310, 38));

        javax.swing.GroupLayout pnlNetworkFormLayout = new javax.swing.GroupLayout(pnlNetworkForm);
        pnlNetworkForm.setLayout(pnlNetworkFormLayout);
        pnlNetworkFormLayout.setHorizontalGroup(
            pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNetworkFormLayout.createSequentialGroup()
                .addComponent(lblNetworkFormTitle)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pnlNetworkFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lblProviderName)
                        .addComponent(lblNetworkId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCoverageDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNetworkStatus)
                    .addComponent(lblPlanType)
                    .addComponent(lblContactDetails)
                    .addComponent(btnAddNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlNetworkFormLayout.createSequentialGroup()
                        .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtContactDetails, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbNetworkStatus, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtProviderName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 326, Short.MAX_VALUE)
                            .addComponent(txtCoverageDetails, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbPlanType, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNetworkId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlNetworkFormLayout.createSequentialGroup()
                        .addComponent(btnUpdateNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(btnDeleteNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnClearNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnlNetworkFormLayout.setVerticalGroup(
            pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNetworkFormLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblNetworkFormTitle)
                .addGap(41, 41, 41)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNetworkId)
                    .addComponent(txtNetworkId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProviderName)
                    .addComponent(txtProviderName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPlanType)
                    .addComponent(cmbPlanType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCoverageDetails)
                    .addComponent(txtCoverageDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblContactDetails)
                    .addComponent(txtContactDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNetworkStatus)
                    .addComponent(cmbNetworkStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(pnlNetworkFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdateNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlNetworkForm, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pnlNetworksTable, javax.swing.GroupLayout.DEFAULT_SIZE, 584, Short.MAX_VALUE))
                    .addComponent(lblNetworksSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNetworksTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(lblNetworksTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNetworksSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlNetworkForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlNetworksTable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchNetworksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchNetworksActionPerformed
       btnSearchNetworks.doClick();
    }//GEN-LAST:event_txtSearchNetworksActionPerformed

    private void btnSearchNetworksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchNetworksActionPerformed
       String searchText =
        txtSearchNetworks.getText().trim();

DefaultTableModel model =
        (DefaultTableModel) tblNetworks.getModel();

TableRowSorter<DefaultTableModel> sorter =
        new TableRowSorter<>(model);

tblNetworks.setRowSorter(sorter);

if (searchText.isEmpty()) {
    sorter.setRowFilter(null);
} else {
    sorter.setRowFilter(
            RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(searchText)
            )
    );
}
    }//GEN-LAST:event_btnSearchNetworksActionPerformed

    private void tblNetworksMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblNetworksMouseClicked
       int viewRow = tblNetworks.getSelectedRow();

    if (viewRow == -1) {
        return;
    }

    int modelRow =
            tblNetworks.convertRowIndexToModel(viewRow);

    DefaultTableModel model =
            (DefaultTableModel) tblNetworks.getModel();

    txtNetworkId.setText(
            model.getValueAt(modelRow, 0).toString()
    );

    txtProviderName.setText(
            model.getValueAt(modelRow, 1).toString()
    );

    cmbPlanType.setSelectedItem(
            model.getValueAt(modelRow, 2).toString()
    );

    txtCoverageDetails.setText(
            model.getValueAt(modelRow, 3).toString()
    );

    txtContactDetails.setText(
            model.getValueAt(modelRow, 4).toString()
    );

    cmbNetworkStatus.setSelectedItem(
            model.getValueAt(modelRow, 5).toString()
    );

    txtNetworkId.setEditable(false);
    }//GEN-LAST:event_tblNetworksMouseClicked

    private void txtNetworkIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNetworkIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNetworkIdActionPerformed

    private void txtCoverageDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCoverageDetailsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCoverageDetailsActionPerformed

    private void cmbPlanTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPlanTypeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbPlanTypeActionPerformed

    private void btnAddNetworkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddNetworkActionPerformed

       String networkId =
            txtNetworkId.getText().trim();

    String providerName =
            txtProviderName.getText().trim();

    String coverageDetails =
            txtCoverageDetails.getText().trim();

    String contactDetails =
            txtContactDetails.getText().trim();

    if (networkId.isEmpty()
            || providerName.isEmpty()
            || coverageDetails.isEmpty()
            || contactDetails.isEmpty()
            || cmbPlanType.getSelectedIndex() <= 0
            || cmbNetworkStatus.getSelectedIndex() <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Please complete all network information.",
                "Validation",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    String planType =
            cmbPlanType.getSelectedItem().toString();

    String status =
            cmbNetworkStatus.getSelectedItem().toString();

    DefaultTableModel model =
            (DefaultTableModel) tblNetworks.getModel();

    for (int row = 0; row < model.getRowCount(); row++) {

        String existingId =
                model.getValueAt(row, 0)
                        .toString()
                        .trim();

        if (existingId.equalsIgnoreCase(networkId)) {
            JOptionPane.showMessageDialog(
                    this,
                    "This Network ID already exists.",
                    "Duplicate Network",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
    }

    model.addRow(new Object[]{
        networkId,
        providerName,
        planType,
        coverageDetails,
        contactDetails,
        status
    });

    int addedRow = model.getRowCount() - 1;

    try {
        saveAllNetworks();
        clearNetworkForm();

        JOptionPane.showMessageDialog(
                this,
                "Insurance network added successfully."
        );

    } catch (IOException ex) {

        if (addedRow >= 0
                && addedRow < model.getRowCount()) {
            model.removeRow(addedRow);
        }

        JOptionPane.showMessageDialog(
                this,
                "Could not save insurance network:\n"
                        + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnAddNetworkActionPerformed

    private void btnDeleteNetworkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteNetworkActionPerformed
       int viewRow = tblNetworks.getSelectedRow();

if (viewRow == -1) {
    JOptionPane.showMessageDialog(
            this,
            "Please select a network to delete."
    );
    return;
}

int answer = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete this network?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
);

if (answer != JOptionPane.YES_OPTION) {
    return;
}

int modelRow =
        tblNetworks.convertRowIndexToModel(viewRow);

DefaultTableModel model =
        (DefaultTableModel) tblNetworks.getModel();

model.removeRow(modelRow);

try {
    saveAllNetworks();
    clearNetworkForm();

    JOptionPane.showMessageDialog(
            this,
            "Insurance network deleted successfully."
    );

} catch (IOException ex) {
    loadNetworks();
    clearNetworkForm();

    JOptionPane.showMessageDialog(
            this,
            "Could not delete network: "
                    + ex.getMessage(),
            "File Error",
            JOptionPane.ERROR_MESSAGE
    );
}
    }//GEN-LAST:event_btnDeleteNetworkActionPerformed

    private void btnClearNetworkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearNetworkActionPerformed
        clearNetworkForm();
    }//GEN-LAST:event_btnClearNetworkActionPerformed

    private void btnUpdateNetworkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateNetworkActionPerformed
      int viewRow = tblNetworks.getSelectedRow();

    if (viewRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a network to update.",
                "No Network Selected",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    int modelRow =
            tblNetworks.convertRowIndexToModel(viewRow);

    DefaultTableModel model =
            (DefaultTableModel) tblNetworks.getModel();

    // Keep the original ID
    String networkId =
            model.getValueAt(modelRow, 0)
                    .toString()
                    .trim();

    String providerName =
            txtProviderName.getText().trim();

    String coverageDetails =
            txtCoverageDetails.getText().trim();

    String contactDetails =
            txtContactDetails.getText().trim();

    if (providerName.isEmpty()
            || coverageDetails.isEmpty()
            || contactDetails.isEmpty()
            || cmbPlanType.getSelectedIndex() <= 0
            || cmbNetworkStatus.getSelectedIndex() <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Please complete all network information.",
                "Validation",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    String planType =
            cmbPlanType.getSelectedItem().toString();

    String status =
            cmbNetworkStatus.getSelectedItem().toString();

    // Store original values in case saving fails
    Object[] originalValues = new Object[6];

    for (int column = 0; column < 6; column++) {
        originalValues[column] =
                model.getValueAt(modelRow, column);
    }

    // Update the table row
    model.setValueAt(networkId, modelRow, 0);
    model.setValueAt(providerName, modelRow, 1);
    model.setValueAt(planType, modelRow, 2);
    model.setValueAt(coverageDetails, modelRow, 3);
    model.setValueAt(contactDetails, modelRow, 4);
    model.setValueAt(status, modelRow, 5);

    try {
        saveAllNetworks();
        clearNetworkForm();

        JOptionPane.showMessageDialog(
                this,
                "Insurance network updated successfully.",
                "Update Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (IOException ex) {

        // Restore original values
        for (int column = 0; column < 6; column++) {
            model.setValueAt(
                    originalValues[column],
                    modelRow,
                    column
            );
        }

        JOptionPane.showMessageDialog(
                this,
                "Could not update insurance network:\n"
                        + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnUpdateNetworkActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddNetwork;
    private javax.swing.JButton btnClearNetwork;
    private javax.swing.JButton btnDeleteNetwork;
    private javax.swing.JButton btnSearchNetworks;
    private javax.swing.JButton btnUpdateNetwork;
    private javax.swing.JComboBox<String> cmbNetworkStatus;
    private javax.swing.JComboBox<String> cmbPlanType;
    private javax.swing.JLabel lblContactDetails;
    private javax.swing.JLabel lblCoverageDetails;
    private javax.swing.JLabel lblNetworkFormTitle;
    private javax.swing.JLabel lblNetworkId;
    private javax.swing.JLabel lblNetworkStatus;
    private javax.swing.JLabel lblNetworksSubtitle;
    private javax.swing.JLabel lblNetworksTableTitle;
    private javax.swing.JLabel lblNetworksTitle;
    private javax.swing.JLabel lblPlanType;
    private javax.swing.JLabel lblProviderName;
    private javax.swing.JPanel pnlNetworkForm;
    private javax.swing.JPanel pnlNetworksTable;
    private javax.swing.JScrollPane scrNetworks;
    private javax.swing.JTable tblNetworks;
    private javax.swing.JTextField txtContactDetails;
    private javax.swing.JTextField txtCoverageDetails;
    private javax.swing.JTextField txtNetworkId;
    private javax.swing.JTextField txtProviderName;
    private javax.swing.JTextField txtSearchNetworks;
    // End of variables declaration//GEN-END:variables
}
