package me.zach.main.gui;

import me.zach.main.logging.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.Serial;

import static javax.swing.JOptionPane.*;

/**
 * @author Zach826
 */
public class JavaArgGen extends JFrame {
    private javax.swing.JButton copybtn = new JButton();
    private javax.swing.JButton generatebtn = new JButton();
    private javax.swing.JButton helpbtn = new JButton();
    private javax.swing.JLabel lblResultJavaArgument = new JLabel();
    private javax.swing.JPanel panel = new JPanel();
    private javax.swing.JTextPane tpArg = new JTextPane();

    // The serialVersionUID is a universal version identifier for a Serializable class.
    // Deserialization uses this number to ensure that a loaded class corresponds exactly to a serialized object. If no match is found, then an InvalidClassException is thrown.
    @Serial
    private static final long serialVersionUID = 1L;
    private String AggressiveOpts;
    private String run64;
    private String client;
    private String argSeg0;
    private String argSeg1;
    private String argSeg2;
    private String argSeg3;
    private String argSeg4;
    private String argSeg5;
    private String argSeg6;

    // Gets the OS architecture x64 or x86
    private String architecture = System.getProperty("os.arch");

    /**
     * Initializes the components for the Frame.
     */
    public JavaArgGen() {
        // Setting the variables
        run64 = "";
        client = "";
        AggressiveOpts = "-XX:+AggressiveOpts ";
        argSeg0 = "";
        argSeg1 = "-XX:+UseG1GC ";
        argSeg2 = "-XX:+DisableExplicitGC ";
        argSeg3 = "-XX:MaxGCPauseMillis=500 ";
        argSeg4 = "-XX:SoftRefLRUPolicyMSPerMB=10000 ";
        argSeg5 = "";
        argSeg6 = "";

        initComponents();
    }

    /**
     * Initialize ALL the program's components.
     */
    private void initComponents() {
        panel = new JPanel();
        tpArg = new JTextPane();
        lblResultJavaArgument = new JLabel();
        helpbtn = new JButton();
        copybtn = new JButton();
        generatebtn = new JButton();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Minecraft Java Argument Generator");
        setBounds(new Rectangle(0, 0, 0, 0));
        setLocation(new Point(0, 0));
        setMaximumSize(getPreferredSize());
        setName(""); // NOI18N
        setPreferredSize(new Dimension(520, 380));
        setResizable(false);

        tpArg.setEditable(false);
        tpArg.setMaximumSize(new Dimension(520, 330));
        tpArg.setName("tpArg"); // NOI18N

        lblResultJavaArgument.setText("<html><b>Generated Java Arguments:</b></html>");

        helpbtn.setText("<html><b>?</b></html>");
        helpbtn.setToolTipText("<html><b>Displays information on the different arguments.</b></html>");
        helpbtn.setDoubleBuffered(true);
        helpbtn.setName("helpbtn"); // NOI18N
        helpbtn.addActionListener(this::helpbtnActionPerformed);

        copybtn.setText("Copy Java Arguments To Clipboard");
        copybtn.setToolTipText("<html><b>Copies the arguments to your clipboard.</b></html>");
        copybtn.setDoubleBuffered(true);
        copybtn.addActionListener(this::copybtnActionPerformed);
        copybtn.setEnabled(false);

        generatebtn.setText("Generate!");
        generatebtn.setToolTipText("<html><b>Generates Java arguments based on your hardware (ie: memory, processor cores, etc).</b></html>");
        generatebtn.addActionListener(this::generatebtnActionPerformed);

        javax.swing.GroupLayout panelLayout = new GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
                panelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(panelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(panelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(tpArg, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(panelLayout.createSequentialGroup()
                                                .addComponent(lblResultJavaArgument)
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 207, Short.MAX_VALUE)
                                                .addComponent(helpbtn))
                                        .addComponent(generatebtn, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(copybtn, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addContainerGap())
                                )));
        panelLayout.setVerticalGroup(
                panelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(panelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(lblResultJavaArgument)
                                        .addComponent(helpbtn))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tpArg, GroupLayout.PREFERRED_SIZE, 229, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(generatebtn)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(copybtn)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(panel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(panel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void helpbtnActionPerformed(ActionEvent evt) {
        /* Use an appropriate Look and Feel */
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
            UIManager.put("swing.boldMetal", Boolean.TRUE);
        } catch (UnsupportedLookAndFeelException | IllegalAccessException | InstantiationException | ClassNotFoundException ignored) {
        }

        EventQueue.invokeLater(() -> {
            try {
                ArgInfo dialog = new ArgInfo(this, rootPaneCheckingEnabled);
                dialog.setVisible(true);
            } catch (Exception ignored) {
            }
        });
    }

    private void copybtnActionPerformed(ActionEvent evt) {
        tpArg.selectAll();
        tpArg.copy();
        Logger.info("Arguments Copied", "<html>Java arguments successfully copied to clipboard!</html>");
    }

    private void generatebtnActionPerformed(ActionEvent evt) {
        // Gets your available cores and subtracts 1 so it doesn't kill your PC.
        int threads = Runtime.getRuntime().availableProcessors() - 1;
        this.argSeg5 = "-XX:ParallelGCThreads=" + threads + " ";

        // Checks if the PC has less than 2 threads, and sets argSeg5 to nothing.
        if (threads < 2) {
            this.argSeg5 = "";
        }

        // Gets your available RAM and divides it by 1 million and sets the arguments.
        int memory = (int) Runtime.getRuntime().maxMemory() / 1000000;

        // [Bug Fix] Fixes the negative memory, which caused there to be '-' in result and crashed Minecraft on startup.
        int absoluteMemory = Math.abs(memory);

        this.argSeg0 = "-Xmx" + absoluteMemory + "M ";
        this.argSeg6 = "-Xmn128M";

        // Checks if the memory is equal to 512MB and sets the arguments to nothing.
        if (memory == 512) {
            this.argSeg0 = "";
            this.argSeg6 = "";
        } else {
            this.argSeg0 = "-Xmx" + absoluteMemory + "M ";
            this.argSeg6 = "-Xmn128M ";
        }

        // Checks if the OS is either 64-bit or 32-bit, and sets the appropriate argument.
        if (architecture.contains("amd64")) {
            this.run64 = "-d64 ";
        } else if (!architecture.contains("amd64")) {
            this.run64 = "";
        }

        // Asks the user if they want to use the -client argument and then sets the argument.
        JDialog.setDefaultLookAndFeelDecorated(true);
        int response = Logger.question(
                "<html> Do you want to use the <b>-client</b> argument?"
                        + "</html>\n"
                        + "<html>"
                        + "<font color=red>"
                        + "If you are confused about this argument, please close out of this dialog with the [x] and click the '?' button in the top right."
                        + "</font></html>", "User Input Required");

        switch (response) {
            case NO_OPTION:
            case YES_OPTION:
                client = "-client ";
                break;
            default:
                break;
        }

        // Asks the user if they want to use the Aggressive Optimizations argument and sets the argument.
        JDialog.setDefaultLookAndFeelDecorated(true);
        int userResp = Logger.question(""
                + "<html>"
                + "Do you want to use <b>Aggressive Optimizations</b>(-XX:+AggressiveOpts)?"
                + "</html>\n"
                + "<html>"
                + "<font color=red>"
                + "If you are confused about this argument, please close out of this dialog with the [x] and click the '?' button in the top right."
                + "</font></html>", "User Input Required");

        switch (userResp) {
            case NO_OPTION -> AggressiveOpts = " ";
            case YES_OPTION -> AggressiveOpts = "-XX:+AggressiveOpts ";
            case CLOSED_OPTION -> {
                return;
            }
            default -> throw new IllegalStateException("Unexpected value: " + userResp);
        }

        // Writes the arguments in the text pane.
        this.tpArg.setText(run64 + client + argSeg0 + argSeg6 + AggressiveOpts + argSeg1 + argSeg2 + argSeg3 + argSeg4 + argSeg5);
        this.tpArg.setBounds(10, 36, 484, 265);
        tpArg.getAccessibleContext().setAccessibleName("");

        // Enables Copy button and disables the generate button.
        copybtn.setEnabled(true);
        generatebtn.setEnabled(false);
    }
}