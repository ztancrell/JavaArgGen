 package me.zach.main;

import me.zach.main.gui.JavaArgGen;
import me.zach.main.logging.Logger;

import javax.swing.*;
import java.awt.*;

public class Launcher {

    public static void main(final String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("swing.boldMetal", Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
        }

        EventQueue.invokeLater(() ->
        {
            try {
                final JavaArgGen frame = new JavaArgGen();
                frame.setVisible(true);
            } catch (final Exception e) {
                Logger.error("Exception Caught", e.getMessage() + " ( because Zach is a fucking troglodyte )");
                System.exit(0);
            }
        });

    }
}