package org.doansamquoc.helpers;

import java.awt.Component;

import javax.swing.JOptionPane;

public class DialogHelper {
    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
