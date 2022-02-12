package me.zach.main.logging;

import javax.swing.*;

public class Logger {
    /**
     * Custom info logging message box.
     *
     * @param title
     * @param message
     */
    public static void info(String title, String message) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Custom error logging message box.
     *
     * @param title
     * @param message
     */
    public static void error(String title, String message) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Custom warn logging message box.
     *
     * @param title
     * @param message
     */
    public static void warn(String message, String title) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
    }

    public static int question(String message, String title) {
        JOptionPane.showConfirmDialog(null, message, title, JOptionPane.YES_NO_OPTION);
        return 0;
    }
}