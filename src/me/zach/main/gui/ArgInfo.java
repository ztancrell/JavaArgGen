package me.zach.main.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ArgInfo extends javax.swing.JDialog {
    private static final long serialVersionUID = 1L;

    public ArgInfo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    private void initComponents() {
        d64Lbl = new javax.swing.JLabel();
        d64Info = new javax.swing.JLabel();
        clientLbl = new javax.swing.JLabel();
        clientInfo = new javax.swing.JLabel();
        closebtn = new javax.swing.JButton();
        xmnLbl = new javax.swing.JLabel();
        xmnInfo = new javax.swing.JLabel();
        xmxLbl = new javax.swing.JLabel();
        xmxInfo = new javax.swing.JLabel();
        maxgcpausemillisLbl = new javax.swing.JLabel();
        MaxGCPauseMillisInfo = new javax.swing.JLabel();
        UseG1GCLbl = new javax.swing.JLabel();
        UseG1GCInfo = new javax.swing.JLabel();
        ParallelGCThreadsLbl = new javax.swing.JLabel();
        ParallelGCThreadsInfo = new javax.swing.JLabel();
        AggressiveOptsLbl = new javax.swing.JLabel();
        AggressiveOptsInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Argument Help Dialog");
        setAlwaysOnTop(true);
        setResizable(false);

        d64Lbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        d64Lbl.setText("-d64");
        d64Info.setText("<html>Runs Minecraft in 64-bit, even though Minecraft auto detects if you have 64-bit or 32-bit, Java itself doesn't quite detect it.</html>");

        clientLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        clientLbl.setText("-client");
        clientInfo.setText("<html> Tells Java that the application is a client, rather than a server. Basically it changes priorities on what it handles. <b><font color=red><br>If you use the feature \"Open to LAN\" a lot, do not use this argument as it will get quite unstable.</br></b></font> </html>");

        closebtn.setText("Close");
        closebtn.addActionListener(evt -> closebtnActionPerformed(evt));

        xmxLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        xmxLbl.setText("-Xmx");
        xmxInfo.setText("Sets how much memory Minecraft can allocate.");

        xmnLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        xmnLbl.setText("-Xmn");
        xmnInfo.setText("Sets how much memory can be used for generation of blocks and mobs.");

        maxgcpausemillisLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        maxgcpausemillisLbl.setText("-XX:MaxGCPauseMillis=500");
        MaxGCPauseMillisInfo.setText("Tells the garbage collection to wait 500 ms until it may run again. Oracle recommends this value and it should not be changed.");

        UseG1GCLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        UseG1GCLbl.setText("-XX:+UseG1GC");
        UseG1GCInfo.setText("-XX:+UseG1GC (the default argument used by Mojang) is a garbage collection method that uses a server-style method for cleaning.");

        ParallelGCThreadsLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        ParallelGCThreadsLbl.setText("-XX:ParallelGCThreads");
        ParallelGCThreadsInfo.setText("Sets the amount of cores the garbage collection can use (Multi-Threading).");

        AggressiveOptsLbl.setFont(new java.awt.Font("JetBrains Mono", 2, 18)); // NOI18N
        AggressiveOptsLbl.setText("-XX:+AggressiveOpts");
        AggressiveOptsInfo.setText("Tells Java to run aggressive optimizations, slight fps boost for lower end PCs as well as higher end PCs, But it is less noticeable on higher end PCs.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                .addGap(0, 0, Short.MAX_VALUE)
                                                                .addComponent(closebtn))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(d64Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(clientLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(xmnLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(xmxLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(maxgcpausemillisLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(UseG1GCLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(ParallelGCThreadsLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(AggressiveOptsLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGroup(layout.createSequentialGroup()
                                                                                .addGap(10, 10, 10)
                                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                                        .addComponent(xmnInfo)
                                                                                        .addComponent(d64Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                        .addComponent(clientInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                                .addGap(0, 0, Short.MAX_VALUE)))
                                                .addContainerGap())
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(10, 10, 10)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(AggressiveOptsInfo)
                                                        .addComponent(ParallelGCThreadsInfo)
                                                        .addComponent(UseG1GCInfo)
                                                        .addComponent(MaxGCPauseMillisInfo)
                                                        .addComponent(xmxInfo))
                                                .addGap(0, 38, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(d64Lbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(d64Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(clientLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(clientInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(xmnLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(xmnInfo)
                                .addGap(18, 18, 18)
                                .addComponent(xmxLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(xmxInfo)
                                .addGap(18, 18, 18)
                                .addComponent(maxgcpausemillisLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(MaxGCPauseMillisInfo)
                                .addGap(18, 18, 18)
                                .addComponent(UseG1GCLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(UseG1GCInfo)
                                .addGap(15, 15, 15)
                                .addComponent(ParallelGCThreadsLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ParallelGCThreadsInfo)
                                .addGap(18, 18, 18)
                                .addComponent(AggressiveOptsLbl)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(AggressiveOptsInfo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                                .addComponent(closebtn)
                                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("swing.boldMetal", Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
        }

        /* Create and display the dialog */
        EventQueue.invokeLater(() ->
        {
            ArgInfo dialog = new ArgInfo(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    private void closebtnActionPerformed(ActionEvent evt) {
        dispose();
    }

    private javax.swing.JLabel AggressiveOptsInfo;
    private javax.swing.JLabel AggressiveOptsLbl;
    private javax.swing.JLabel MaxGCPauseMillisInfo;
    private javax.swing.JLabel ParallelGCThreadsInfo;
    private javax.swing.JLabel ParallelGCThreadsLbl;
    private javax.swing.JLabel UseG1GCInfo;
    private javax.swing.JLabel UseG1GCLbl;
    private javax.swing.JLabel clientInfo;
    private javax.swing.JLabel clientLbl;
    private javax.swing.JButton closebtn;
    private javax.swing.JLabel d64Info;
    private javax.swing.JLabel d64Lbl;
    private javax.swing.JLabel maxgcpausemillisLbl;
    private javax.swing.JLabel xmnInfo;
    private javax.swing.JLabel xmnLbl;
    private javax.swing.JLabel xmxInfo;
    private javax.swing.JLabel xmxLbl;
}