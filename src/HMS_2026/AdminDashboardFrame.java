/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package HMS_2026;
import javax.swing.JOptionPane;
import java.util.*;
import java.io.*;

public class AdminDashboardFrame extends javax.swing.JFrame {
    
    
private void loadUserStatistics() {
    java.util.Map<String, String[]> users = fileUtils.loadAllUsers();
    int totalUsers = users.size();
    int doctors = 0;
    int medicalManagers = 0;

    for (String[] row : users.values()) {
        String role = row[1].trim();
        if (role.equalsIgnoreCase("Doctor")) doctors++;
        if (role.equalsIgnoreCase("MedicalManager") || role.equalsIgnoreCase("Medical Manager")) medicalManagers++;
    }
    // Total Users
    jLabel4.setText(String.valueOf(totalUsers));
    // Doctors
    jLabel7.setText(String.valueOf(doctors));
    // Medical Managers
    lblManagersValue.setText(
            String.valueOf(medicalManagers)
    );
}



private void loadAssetStatistics() {

    int activeAssets = 0;
    int availableAssets = 0;

    try {
        List<HospitalAsset> assets =
                HospitalAssetFileManager.loadAssets();

        for (HospitalAsset asset : assets) {

            String status = asset.getStatus();

            if (status == null) {
                continue;
            }

            status = status.trim();

            // Active Assets includes everything except
            // Inactive and Retired
            if (!status.equalsIgnoreCase("Inactive")
                    && !status.equalsIgnoreCase("Retired")) {

                activeAssets++;
            }

            // Available Assets counts only Available status
            if (status.equalsIgnoreCase("Available")) {
                availableAssets++;
            }
        }

        lblAssetsValue.setText(
                String.valueOf(activeAssets)
        );

        lblRatesCount2.setText(
                String.valueOf(availableAssets)
        );

    } catch (IOException ex) {

        lblAssetsValue.setText("0");
        lblRatesCount2.setText("0");

        JOptionPane.showMessageDialog(
                this,
                "Could not load asset statistics:\n"
                        + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

private void openManageUsersWindow() {
    javax.swing.JFrame frame =
            new javax.swing.JFrame("Manage Users");

    frame.setDefaultCloseOperation(
            javax.swing.JFrame.DISPOSE_ON_CLOSE
    );

    frame.setContentPane(new ManageUsersPanel());
    frame.pack();
    frame.setLocationRelativeTo(this);

    frame.addWindowListener(
            new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(
                        java.awt.event.WindowEvent evt) {

                    // Refresh dashboard after Manage Users closes
                    loadUserStatistics();
                }
            }
    );

    frame.setVisible(true);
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


private void loadRateStatistics() {
    java.nio.file.Path file =
            java.nio.file.Paths.get("consultation_rates.txt");

    long rateCount = 0;

    if (java.nio.file.Files.exists(file)) {
        try {
            java.util.List<String> lines =
                    java.nio.file.Files.readAllLines(
                            file,
                            java.nio.charset.StandardCharsets.UTF_8
                    );

            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split(",", -1);

                    if (parts.length == 5) {
                        rateCount++;
                    }
                }
            }

        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not count consultation rates: "
                            + ex.getMessage(),
                    "File Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    lblRatesCount.setText(String.valueOf(rateCount));
}

private void loadAssignmentStatistics() {
    java.nio.file.Path file =
            java.nio.file.Paths.get("doctor_assignments.txt");

    if (!java.nio.file.Files.exists(file)) {
        lblSummaryAssignmentsCount.setText("0");
        return;
    }

    try {
        long assignmentCount =
                java.nio.file.Files.readAllLines(
                        file,
                        java.nio.charset.StandardCharsets.UTF_8
                )
                .stream()
                .filter(line -> !line.trim().isEmpty())
                .count();

        lblSummaryAssignmentsCount.setText(
                String.valueOf(assignmentCount)
        );

    } catch (java.io.IOException ex) {
        lblSummaryAssignmentsCount.setText("0");

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not count assignments: "
                        + ex.getMessage(),
                "File Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}
private void openConsultationRatesWindow() {
    javax.swing.JFrame frame =
            new javax.swing.JFrame("Consultation Rates");

    frame.setDefaultCloseOperation(
            javax.swing.JFrame.DISPOSE_ON_CLOSE
    );

    frame.setContentPane(
            new ConsultationRatesPanel()
    );

    frame.pack();
    frame.setLocationRelativeTo(this);

    frame.addWindowListener(
            new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(
                        java.awt.event.WindowEvent evt) {

                    loadRateStatistics();
                }
            }
    );

    frame.setVisible(true);
}


    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminDashboardFrame.class.getName());

    /**
     * Creates new form AdminDashboardFrame
     */
    public AdminDashboardFrame() {
         initComponents();

    loadUserStatistics();
    loadAssignmentStatistics();
    loadRateStatistics();
    loadAssetStatistics();
         
    }
    private void openDoctorAssignmentsWindow() {
    javax.swing.JFrame frame =
            new javax.swing.JFrame("Doctor Assignments");

    frame.setDefaultCloseOperation(
            javax.swing.JFrame.DISPOSE_ON_CLOSE
    );

    frame.setContentPane(new DoctorAssignmentsPanel());
    frame.pack();
    frame.setLocationRelativeTo(this);

    frame.addWindowListener(
            new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(
                        java.awt.event.WindowEvent evt) {

                    loadAssignmentStatistics();
                }
            }
    );

    frame.setVisible(true);
}
    
   private void openHospitalAssetsWindow() {
    javax.swing.JFrame frame =
            new javax.swing.JFrame("Hospital Assets");

    frame.setDefaultCloseOperation(
            javax.swing.JFrame.DISPOSE_ON_CLOSE
    );

    frame.setContentPane(new HospitalAssetsPanel());
    frame.pack();
    frame.setLocationRelativeTo(this);

    frame.addWindowListener(
            new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(
                        java.awt.event.WindowEvent evt) {

                    loadAssetStatistics();
                }
            }
    );

    frame.setVisible(true);
}
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDashboardHeader = new javax.swing.JPanel();
        lblDashboardLogo = new javax.swing.JLabel();
        lblDashboardSystemTitle = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        btnOverview = new javax.swing.JPanel();
        lblSidebarBadge = new javax.swing.JLabel();
        lblSidebarAdminName = new javax.swing.JLabel();
        lblSidebarAdminRole = new javax.swing.JLabel();
        btnInsuranceNetworks = new javax.swing.JButton();
        btnConsultationRates = new javax.swing.JButton();
        btnHospitalAssets = new javax.swing.JButton();
        btnDoctorAssignments = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        btnManageUsers = new javax.swing.JButton();
        pnlDashboardContent = new javax.swing.JPanel();
        lblOverviewTitle = new javax.swing.JLabel();
        lblOverviewSubtitle = new javax.swing.JLabel();
        pnlStatistics = new javax.swing.JPanel();
        lblTotalUsersValue = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        pnlDoctorsCard = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        pnlManagersCard = new javax.swing.JPanel();
        pnlManagersAccent = new javax.swing.JPanel();
        lblManagersText = new javax.swing.JLabel();
        lblManagersValue = new javax.swing.JLabel();
        pnlAssetsCard = new javax.swing.JPanel();
        pnlAssetsAccent = new javax.swing.JPanel();
        lblAssetsText = new javax.swing.JLabel();
        lblAssetsValue = new javax.swing.JLabel();
        pnlOverviewLower = new javax.swing.JPanel();
        pnlQuickActionsCard = new javax.swing.JPanel();
        lblQuickActionsTitle = new javax.swing.JLabel();
        btnQuickAddUser = new javax.swing.JButton();
        btnQuickAssignDoctor = new javax.swing.JButton();
        btnQuickRegisterAsset = new javax.swing.JButton();
        pnlSystemSummaryCard = new javax.swing.JPanel();
        lblSystemSummaryTitle = new javax.swing.JLabel();
        lblRatesSummary = new javax.swing.JLabel();
        lblAssignmentsSummary = new javax.swing.JLabel();
        lblAvailableAssetsSummary = new javax.swing.JLabel();
        lblRatesCount = new javax.swing.JLabel();
        lblSummaryAssignmentsCount = new javax.swing.JLabel();
        lblRatesCount2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HMS - Admin Staff Dashboard");
        setBackground(new java.awt.Color(244, 248, 251));
        setMinimumSize(new java.awt.Dimension(1100, 700));
        setPreferredSize(new java.awt.Dimension(1400, 850));

        pnlDashboardHeader.setBackground(new java.awt.Color(3, 48, 81));
        pnlDashboardHeader.setMaximumSize(new java.awt.Dimension(32767, 100));
        pnlDashboardHeader.setMinimumSize(new java.awt.Dimension(0, 100));
        pnlDashboardHeader.setPreferredSize(new java.awt.Dimension(1400, 100));

        lblDashboardLogo.setFont(new java.awt.Font("Segoe UI", 1, 42)); // NOI18N
        lblDashboardLogo.setForeground(new java.awt.Color(255, 255, 255));
        lblDashboardLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDashboardLogo.setText("+");
        lblDashboardLogo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(40, 188, 180), 3, true));
        lblDashboardLogo.setPreferredSize(new java.awt.Dimension(64, 64));

        lblDashboardSystemTitle.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblDashboardSystemTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblDashboardSystemTitle.setText("HOSPITAL MANAGEMENT SYSTEM");
        lblDashboardSystemTitle.setPreferredSize(new java.awt.Dimension(550, 40));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(210, 230, 240));
        jLabel1.setText("Secure Healthcare Portal");
        jLabel1.setPreferredSize(new java.awt.Dimension(300, 25));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("ADMIN STAFF PORTAL");
        jLabel2.setPreferredSize(new java.awt.Dimension(260, 35));

        btnLogout.setBackground(new java.awt.Color(3, 48, 81));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("LOGOUT");
        btnLogout.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnLogout.setFocusPainted(false);
        btnLogout.setPreferredSize(new java.awt.Dimension(120, 42));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout pnlDashboardHeaderLayout = new javax.swing.GroupLayout(pnlDashboardHeader);
        pnlDashboardHeader.setLayout(pnlDashboardHeaderLayout);
        pnlDashboardHeaderLayout.setHorizontalGroup(
            pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblDashboardLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(lblDashboardSystemTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(117, 117, 117))
            .addGroup(pnlDashboardHeaderLayout.createSequentialGroup()
                .addGap(194, 194, 194)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(990, Short.MAX_VALUE))
        );
        pnlDashboardHeaderLayout.setVerticalGroup(
            pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardHeaderLayout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(pnlDashboardHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDashboardSystemTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDashboardLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 21, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        getContentPane().add(pnlDashboardHeader, java.awt.BorderLayout.NORTH);

        btnOverview.setBackground(new java.awt.Color(3, 48, 81));
        btnOverview.setToolTipText("");
        btnOverview.setMaximumSize(new java.awt.Dimension(285, 32767));
        btnOverview.setMinimumSize(new java.awt.Dimension(285, 0));
        btnOverview.setName(""); // NOI18N

        lblSidebarBadge.setBackground(new java.awt.Color(232, 248, 247));
        lblSidebarBadge.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lblSidebarBadge.setForeground(new java.awt.Color(0, 145, 138));
        lblSidebarBadge.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSidebarBadge.setText("AS");
        lblSidebarBadge.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        lblSidebarBadge.setOpaque(true);
        lblSidebarBadge.setPreferredSize(new java.awt.Dimension(70, 70));
        lblSidebarBadge.setRequestFocusEnabled(false);

        lblSidebarAdminName.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSidebarAdminName.setForeground(new java.awt.Color(255, 255, 255));
        lblSidebarAdminName.setText("Admin Staff");
        lblSidebarAdminName.setPreferredSize(new java.awt.Dimension(165, 28));

        lblSidebarAdminRole.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSidebarAdminRole.setForeground(new java.awt.Color(210, 230, 240));
        lblSidebarAdminRole.setText("System Administrator");
        lblSidebarAdminRole.setPreferredSize(new java.awt.Dimension(170, 25));

        btnInsuranceNetworks.setBackground(new java.awt.Color(3, 48, 81));
        btnInsuranceNetworks.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInsuranceNetworks.setForeground(new java.awt.Color(255, 255, 255));
        btnInsuranceNetworks.setText("INSURANCE NETWORKS");
        btnInsuranceNetworks.setBorderPainted(false);
        btnInsuranceNetworks.setFocusPainted(false);
        btnInsuranceNetworks.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnInsuranceNetworks.setPreferredSize(new java.awt.Dimension(285, 58));
        btnInsuranceNetworks.addActionListener(this::btnInsuranceNetworksActionPerformed);

        btnConsultationRates.setBackground(new java.awt.Color(3, 48, 81));
        btnConsultationRates.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnConsultationRates.setForeground(new java.awt.Color(255, 255, 255));
        btnConsultationRates.setText("CONSULTATION RATES");
        btnConsultationRates.setBorderPainted(false);
        btnConsultationRates.setFocusPainted(false);
        btnConsultationRates.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConsultationRates.setPreferredSize(new java.awt.Dimension(285, 58));
        btnConsultationRates.addActionListener(this::btnConsultationRatesActionPerformed);

        btnHospitalAssets.setBackground(new java.awt.Color(3, 48, 81));
        btnHospitalAssets.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHospitalAssets.setForeground(new java.awt.Color(255, 255, 255));
        btnHospitalAssets.setText("HOSPITAL ASSETS");
        btnHospitalAssets.setBorderPainted(false);
        btnHospitalAssets.setFocusPainted(false);
        btnHospitalAssets.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnHospitalAssets.setPreferredSize(new java.awt.Dimension(285, 58));
        btnHospitalAssets.addActionListener(this::btnHospitalAssetsActionPerformed);

        btnDoctorAssignments.setBackground(new java.awt.Color(3, 48, 81));
        btnDoctorAssignments.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDoctorAssignments.setForeground(new java.awt.Color(255, 255, 255));
        btnDoctorAssignments.setText("DOCTOR ASSIGNMENTS");
        btnDoctorAssignments.setBorderPainted(false);
        btnDoctorAssignments.setFocusPainted(false);
        btnDoctorAssignments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDoctorAssignments.setPreferredSize(new java.awt.Dimension(285, 58));
        btnDoctorAssignments.addActionListener(this::btnDoctorAssignmentsActionPerformed);

        jButton5.setBackground(new java.awt.Color(15, 72, 105));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(40, 188, 180));
        jButton5.setText("OVERVIEW");
        jButton5.setBorderPainted(false);
        jButton5.setFocusPainted(false);
        jButton5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton5.setPreferredSize(new java.awt.Dimension(285, 58));
        jButton5.addActionListener(this::jButton5ActionPerformed);

        btnManageUsers.setBackground(new java.awt.Color(3, 48, 81));
        btnManageUsers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnManageUsers.setForeground(new java.awt.Color(255, 255, 255));
        btnManageUsers.setText("MANAGE USERS");
        btnManageUsers.setBorderPainted(false);
        btnManageUsers.setFocusPainted(false);
        btnManageUsers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnManageUsers.setPreferredSize(new java.awt.Dimension(285, 58));
        btnManageUsers.addActionListener(this::btnManageUsersActionPerformed);

        javax.swing.GroupLayout btnOverviewLayout = new javax.swing.GroupLayout(btnOverview);
        btnOverview.setLayout(btnOverviewLayout);
        btnOverviewLayout.setHorizontalGroup(
            btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnOverviewLayout.createSequentialGroup()
                .addGroup(btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblSidebarBadge, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSidebarAdminName, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSidebarAdminRole, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnInsuranceNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnManageUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnDoctorAssignments, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnHospitalAssets, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnConsultationRates, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        btnOverviewLayout.setVerticalGroup(
            btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnOverviewLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(btnOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblSidebarBadge, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(btnOverviewLayout.createSequentialGroup()
                        .addComponent(lblSidebarAdminName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblSidebarAdminRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(45, 45, 45)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnManageUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDoctorAssignments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnHospitalAssets, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnConsultationRates, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnInsuranceNetworks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(173, Short.MAX_VALUE))
        );

        getContentPane().add(btnOverview, java.awt.BorderLayout.WEST);

        pnlDashboardContent.setBackground(new java.awt.Color(244, 248, 251));

        lblOverviewTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblOverviewTitle.setFont(new java.awt.Font("Segoe UI", 1, 31)); // NOI18N
        lblOverviewTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblOverviewTitle.setText(" Admin Overview");
        lblOverviewTitle.setPreferredSize(new java.awt.Dimension(450, 45));

        lblOverviewSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblOverviewSubtitle.setForeground(new java.awt.Color(80, 100, 120));
        lblOverviewSubtitle.setText("Monitor and manage hospital administration");
        lblOverviewSubtitle.setPreferredSize(new java.awt.Dimension(500, 30));

        pnlStatistics.setBackground(new java.awt.Color(244, 248, 251));
        pnlStatistics.setPreferredSize(new java.awt.Dimension(1045, 175));
        pnlStatistics.setVerifyInputWhenFocusTarget(false);
        pnlStatistics.setLayout(new java.awt.GridLayout(1, 4, 20, 0));

        lblTotalUsersValue.setBackground(new java.awt.Color(255, 255, 255));
        lblTotalUsersValue.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));
        lblTotalUsersValue.setForeground(new java.awt.Color(210, 220, 230));
        lblTotalUsersValue.setPreferredSize(new java.awt.Dimension(8, 175));
        lblTotalUsersValue.setRequestFocusEnabled(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 155, 145));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("TOTAL USERS");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(40, 188, 180));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("0");

        jPanel2.setBackground(new java.awt.Color(40, 188, 180));
        jPanel2.setForeground(new java.awt.Color(40, 188, 180));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 12, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout lblTotalUsersValueLayout = new javax.swing.GroupLayout(lblTotalUsersValue);
        lblTotalUsersValue.setLayout(lblTotalUsersValueLayout);
        lblTotalUsersValueLayout.setHorizontalGroup(
            lblTotalUsersValueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblTotalUsersValueLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(lblTotalUsersValueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lblTotalUsersValueLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 66, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59))
                    .addGroup(lblTotalUsersValueLayout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        lblTotalUsersValueLayout.setVerticalGroup(
            lblTotalUsersValueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblTotalUsersValueLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addContainerGap(64, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlStatistics.add(lblTotalUsersValue);

        pnlDoctorsCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlDoctorsCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));

        jPanel1.setBackground(new java.awt.Color(101, 65, 190));
        jPanel1.setForeground(new java.awt.Color(101, 65, 190));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 13, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(101, 65, 190));
        jLabel6.setText("DOCTORS");

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(101, 65, 190));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("0");

        javax.swing.GroupLayout pnlDoctorsCardLayout = new javax.swing.GroupLayout(pnlDoctorsCard);
        pnlDoctorsCard.setLayout(pnlDoctorsCardLayout);
        pnlDoctorsCardLayout.setHorizontalGroup(
            pnlDoctorsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorsCardLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                .addGroup(pnlDoctorsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlDoctorsCardLayout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(78, 78, 78))
        );
        pnlDoctorsCardLayout.setVerticalGroup(
            pnlDoctorsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlDoctorsCardLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        pnlStatistics.add(pnlDoctorsCard);

        pnlManagersCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlManagersCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));

        pnlManagersAccent.setBackground(new java.awt.Color(28, 119, 190));
        pnlManagersAccent.setForeground(new java.awt.Color(28, 119, 190));

        javax.swing.GroupLayout pnlManagersAccentLayout = new javax.swing.GroupLayout(pnlManagersAccent);
        pnlManagersAccent.setLayout(pnlManagersAccentLayout);
        pnlManagersAccentLayout.setHorizontalGroup(
            pnlManagersAccentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 13, Short.MAX_VALUE)
        );
        pnlManagersAccentLayout.setVerticalGroup(
            pnlManagersAccentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        lblManagersText.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblManagersText.setForeground(new java.awt.Color(28, 119, 190));
        lblManagersText.setText("MEDICAL MANAGERS");

        lblManagersValue.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        lblManagersValue.setForeground(new java.awt.Color(28, 119, 190));
        lblManagersValue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblManagersValue.setText("0");

        javax.swing.GroupLayout pnlManagersCardLayout = new javax.swing.GroupLayout(pnlManagersCard);
        pnlManagersCard.setLayout(pnlManagersCardLayout);
        pnlManagersCardLayout.setHorizontalGroup(
            pnlManagersCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlManagersCardLayout.createSequentialGroup()
                .addComponent(pnlManagersAccent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlManagersCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlManagersCardLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblManagersValue, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlManagersCardLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(lblManagersText, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        pnlManagersCardLayout.setVerticalGroup(
            pnlManagersCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlManagersAccent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlManagersCardLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblManagersText)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblManagersValue)
                .addContainerGap(67, Short.MAX_VALUE))
        );

        pnlStatistics.add(pnlManagersCard);

        pnlAssetsCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlAssetsCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));

        pnlAssetsAccent.setBackground(new java.awt.Color(17, 150, 95));

        javax.swing.GroupLayout pnlAssetsAccentLayout = new javax.swing.GroupLayout(pnlAssetsAccent);
        pnlAssetsAccent.setLayout(pnlAssetsAccentLayout);
        pnlAssetsAccentLayout.setHorizontalGroup(
            pnlAssetsAccentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 14, Short.MAX_VALUE)
        );
        pnlAssetsAccentLayout.setVerticalGroup(
            pnlAssetsAccentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        lblAssetsText.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblAssetsText.setForeground(new java.awt.Color(17, 150, 95));
        lblAssetsText.setText("ACTIVE ASSETS");

        lblAssetsValue.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        lblAssetsValue.setForeground(new java.awt.Color(17, 150, 95));
        lblAssetsValue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAssetsValue.setText("0");

        javax.swing.GroupLayout pnlAssetsCardLayout = new javax.swing.GroupLayout(pnlAssetsCard);
        pnlAssetsCard.setLayout(pnlAssetsCardLayout);
        pnlAssetsCardLayout.setHorizontalGroup(
            pnlAssetsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAssetsCardLayout.createSequentialGroup()
                .addComponent(pnlAssetsAccent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlAssetsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlAssetsCardLayout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(lblAssetsText))
                    .addGroup(pnlAssetsCardLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(lblAssetsValue, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 66, Short.MAX_VALUE))
        );
        pnlAssetsCardLayout.setVerticalGroup(
            pnlAssetsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlAssetsAccent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlAssetsCardLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(lblAssetsText)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblAssetsValue)
                .addContainerGap(58, Short.MAX_VALUE))
        );

        pnlStatistics.add(pnlAssetsCard);

        pnlOverviewLower.setBackground(new java.awt.Color(244, 248, 251));
        pnlOverviewLower.setPreferredSize(new java.awt.Dimension(1045, 305));
        pnlOverviewLower.setLayout(new java.awt.GridLayout(1, 2, 20, 0));

        pnlQuickActionsCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlQuickActionsCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));

        lblQuickActionsTitle.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblQuickActionsTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblQuickActionsTitle.setText("Quick Actions");

        btnQuickAddUser.setBackground(new java.awt.Color(3, 48, 81));
        btnQuickAddUser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuickAddUser.setForeground(new java.awt.Color(255, 255, 255));
        btnQuickAddUser.setText("ADD NEW USER");
        btnQuickAddUser.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(3, 48, 81), 1, true));
        btnQuickAddUser.setFocusPainted(false);
        btnQuickAddUser.setPreferredSize(new java.awt.Dimension(440, 48));
        btnQuickAddUser.addActionListener(this::btnQuickAddUserActionPerformed);

        btnQuickAssignDoctor.setBackground(new java.awt.Color(3, 48, 81));
        btnQuickAssignDoctor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuickAssignDoctor.setForeground(new java.awt.Color(255, 255, 255));
        btnQuickAssignDoctor.setText("ASSIGN DOCTOR");
        btnQuickAssignDoctor.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(3, 48, 81), 1, true));
        btnQuickAssignDoctor.setFocusPainted(false);
        btnQuickAssignDoctor.setPreferredSize(new java.awt.Dimension(440, 48));
        btnQuickAssignDoctor.addActionListener(this::btnQuickAssignDoctorActionPerformed);

        btnQuickRegisterAsset.setBackground(new java.awt.Color(3, 48, 81));
        btnQuickRegisterAsset.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuickRegisterAsset.setForeground(new java.awt.Color(255, 255, 255));
        btnQuickRegisterAsset.setText("REGISTER ASSET");
        btnQuickRegisterAsset.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(3, 48, 81), 1, true));
        btnQuickRegisterAsset.setFocusPainted(false);
        btnQuickRegisterAsset.setPreferredSize(new java.awt.Dimension(440, 48));
        btnQuickRegisterAsset.addActionListener(this::btnQuickRegisterAssetActionPerformed);

        javax.swing.GroupLayout pnlQuickActionsCardLayout = new javax.swing.GroupLayout(pnlQuickActionsCard);
        pnlQuickActionsCard.setLayout(pnlQuickActionsCardLayout);
        pnlQuickActionsCardLayout.setHorizontalGroup(
            pnlQuickActionsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlQuickActionsCardLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(pnlQuickActionsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnQuickRegisterAsset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQuickActionsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuickAssignDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuickAddUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(43, Short.MAX_VALUE))
        );
        pnlQuickActionsCardLayout.setVerticalGroup(
            pnlQuickActionsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlQuickActionsCardLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblQuickActionsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnQuickAddUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnQuickAssignDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnQuickRegisterAsset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        pnlOverviewLower.add(pnlQuickActionsCard);

        pnlSystemSummaryCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlSystemSummaryCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(210, 220, 230), 1, true));

        lblSystemSummaryTitle.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblSystemSummaryTitle.setForeground(new java.awt.Color(3, 48, 81));
        lblSystemSummaryTitle.setText(" System Summary");
        lblSystemSummaryTitle.setPreferredSize(new java.awt.Dimension(300, 35));

        lblRatesSummary.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblRatesSummary.setForeground(new java.awt.Color(70, 90, 110));
        lblRatesSummary.setText("Consultation Rates");
        lblRatesSummary.setPreferredSize(new java.awt.Dimension(300, 35));

        lblAssignmentsSummary.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblAssignmentsSummary.setForeground(new java.awt.Color(70, 90, 110));
        lblAssignmentsSummary.setText(" Doctor Assignments");
        lblAssignmentsSummary.setPreferredSize(new java.awt.Dimension(300, 35));

        lblAvailableAssetsSummary.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblAvailableAssetsSummary.setForeground(new java.awt.Color(70, 90, 110));
        lblAvailableAssetsSummary.setText("Available Assets");
        lblAvailableAssetsSummary.setPreferredSize(new java.awt.Dimension(300, 35));

        lblRatesCount.setFont(new java.awt.Font("Segoe UI", 1, 23)); // NOI18N
        lblRatesCount.setForeground(new java.awt.Color(3, 48, 81));
        lblRatesCount.setText("0");

        lblSummaryAssignmentsCount.setFont(new java.awt.Font("Segoe UI", 1, 23)); // NOI18N
        lblSummaryAssignmentsCount.setForeground(new java.awt.Color(3, 48, 81));
        lblSummaryAssignmentsCount.setText("0");

        lblRatesCount2.setFont(new java.awt.Font("Segoe UI", 1, 23)); // NOI18N
        lblRatesCount2.setForeground(new java.awt.Color(3, 48, 81));
        lblRatesCount2.setText("0");

        javax.swing.GroupLayout pnlSystemSummaryCardLayout = new javax.swing.GroupLayout(pnlSystemSummaryCard);
        pnlSystemSummaryCard.setLayout(pnlSystemSummaryCardLayout);
        pnlSystemSummaryCardLayout.setHorizontalGroup(
            pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                .addGroup(pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(lblSystemSummaryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                                .addComponent(lblRatesSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 235, Short.MAX_VALUE)
                                .addComponent(lblRatesCount))
                            .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                                .addComponent(lblAssignmentsSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblSummaryAssignmentsCount))
                            .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                                .addComponent(lblAvailableAssetsSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblRatesCount2)))))
                .addGap(78, 78, 78))
        );
        pnlSystemSummaryCardLayout.setVerticalGroup(
            pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSystemSummaryCardLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblSystemSummaryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addGroup(pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblRatesSummary, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRatesCount))
                .addGap(18, 18, 18)
                .addGroup(pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAssignmentsSummary, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSummaryAssignmentsCount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(pnlSystemSummaryCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAvailableAssetsSummary, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRatesCount2))
                .addGap(68, 68, 68))
        );

        pnlOverviewLower.add(pnlSystemSummaryCard);

        javax.swing.GroupLayout pnlDashboardContentLayout = new javax.swing.GroupLayout(pnlDashboardContent);
        pnlDashboardContent.setLayout(pnlDashboardContentLayout);
        pnlDashboardContentLayout.setHorizontalGroup(
            pnlDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardContentLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(pnlDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlOverviewLower, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlStatistics, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOverviewSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOverviewTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(122, Short.MAX_VALUE))
        );
        pnlDashboardContentLayout.setVerticalGroup(
            pnlDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardContentLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(lblOverviewTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblOverviewSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(pnlStatistics, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(pnlOverviewLower, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(83, Short.MAX_VALUE))
        );

        getContentPane().add(pnlDashboardContent, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
       
int answer = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to log out?",
        "Confirm Logout",
        javax.swing.JOptionPane.YES_NO_OPTION
);

if (answer == javax.swing.JOptionPane.YES_OPTION) {
    new HMS_Main_Menu().setVisible(true);
    dispose();
}
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnInsuranceNetworksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsuranceNetworksActionPerformed
       openInsuranceNetworksWindow();
    }//GEN-LAST:event_btnInsuranceNetworksActionPerformed

    private void btnConsultationRatesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultationRatesActionPerformed
        openConsultationRatesWindow();
    }//GEN-LAST:event_btnConsultationRatesActionPerformed

    private void btnHospitalAssetsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHospitalAssetsActionPerformed
       openHospitalAssetsWindow();
    }//GEN-LAST:event_btnHospitalAssetsActionPerformed

    private void btnDoctorAssignmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoctorAssignmentsActionPerformed
       openDoctorAssignmentsWindow();
    }//GEN-LAST:event_btnDoctorAssignmentsActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
       loadUserStatistics();
    loadAssignmentStatistics();
    loadRateStatistics();
    loadAssetStatistics();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btnQuickAddUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuickAddUserActionPerformed
       openManageUsersWindow();
    }//GEN-LAST:event_btnQuickAddUserActionPerformed

    private void btnManageUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageUsersActionPerformed
         openManageUsersWindow();
    }//GEN-LAST:event_btnManageUsersActionPerformed

    private void btnQuickAssignDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuickAssignDoctorActionPerformed
       openDoctorAssignmentsWindow();
    }//GEN-LAST:event_btnQuickAssignDoctorActionPerformed

    private void btnQuickRegisterAssetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuickRegisterAssetActionPerformed
        openHospitalAssetsWindow();
    }//GEN-LAST:event_btnQuickRegisterAssetActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultationRates;
    private javax.swing.JButton btnDoctorAssignments;
    private javax.swing.JButton btnHospitalAssets;
    private javax.swing.JButton btnInsuranceNetworks;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManageUsers;
    private javax.swing.JPanel btnOverview;
    private javax.swing.JButton btnQuickAddUser;
    private javax.swing.JButton btnQuickAssignDoctor;
    private javax.swing.JButton btnQuickRegisterAsset;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblAssetsText;
    private javax.swing.JLabel lblAssetsValue;
    private javax.swing.JLabel lblAssignmentsSummary;
    private javax.swing.JLabel lblAvailableAssetsSummary;
    private javax.swing.JLabel lblDashboardLogo;
    private javax.swing.JLabel lblDashboardSystemTitle;
    private javax.swing.JLabel lblManagersText;
    private javax.swing.JLabel lblManagersValue;
    private javax.swing.JLabel lblOverviewSubtitle;
    private javax.swing.JLabel lblOverviewTitle;
    private javax.swing.JLabel lblQuickActionsTitle;
    private javax.swing.JLabel lblRatesCount;
    private javax.swing.JLabel lblRatesCount2;
    private javax.swing.JLabel lblRatesSummary;
    private javax.swing.JLabel lblSidebarAdminName;
    private javax.swing.JLabel lblSidebarAdminRole;
    private javax.swing.JLabel lblSidebarBadge;
    private javax.swing.JLabel lblSummaryAssignmentsCount;
    private javax.swing.JLabel lblSystemSummaryTitle;
    private javax.swing.JPanel lblTotalUsersValue;
    private javax.swing.JPanel pnlAssetsAccent;
    private javax.swing.JPanel pnlAssetsCard;
    private javax.swing.JPanel pnlDashboardContent;
    private javax.swing.JPanel pnlDashboardHeader;
    private javax.swing.JPanel pnlDoctorsCard;
    private javax.swing.JPanel pnlManagersAccent;
    private javax.swing.JPanel pnlManagersCard;
    private javax.swing.JPanel pnlOverviewLower;
    private javax.swing.JPanel pnlQuickActionsCard;
    private javax.swing.JPanel pnlStatistics;
    private javax.swing.JPanel pnlSystemSummaryCard;
    // End of variables declaration//GEN-END:variables
}
