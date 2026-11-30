package org.example;

import javax.swing.*;
import java.awt.*;

public class AppStyle {

    public static Color bgColor = new Color(243, 244, 246);
    public static Color sidebarColor = new Color(55, 65, 81);
    public static Color mainColor = new Color(56, 189, 248);
    public static Color textColor = new Color(31, 41, 55);

    public static Font titleFont = new Font("Arial", Font.BOLD, 18);
    public static Font textFont = new Font("Arial", Font.PLAIN, 14);
    public static Font boldFont = new Font("Arial", Font.BOLD, 14);

    public static void styleButton(JButton b, boolean primary) {
        b.setFont(boldFont);
        b.setFocusPainted(false);
        if (primary) {
            b.setBackground(mainColor);
            b.setForeground(Color.WHITE);
        } else {
            b.setBackground(new Color(229, 231, 235));
            b.setForeground(textColor);
        }
    }

    public static void styleCard(JLabel label, Color fg) {
        label.setFont(boldFont);
        label.setForeground(fg);
        label.setBackground(Color.WHITE);
        label.setOpaque(true);
    }

    public static void styleTable(JTable table) {
        table.setFont(textFont);
        table.setRowHeight(26);
        table.getTableHeader().setFont(boldFont);
        table.getTableHeader().setBackground(new Color(229, 231, 235));
    }

    public static void styleTextField(JTextField tf) {
        tf.setFont(textFont);
    }

    public static void styleComboBox(JComboBox<?> cb) {
        cb.setFont(textFont);
        cb.setBackground(Color.WHITE);
    }

    public static void styleCheckBox(JCheckBox ch) {
        ch.setFont(textFont);
        ch.setBackground(bgColor);
    }

    public static void styleRadioButton(JRadioButton rb) {
        rb.setFont(textFont);
        rb.setBackground(bgColor);
    }

    public static void styleSpinner(JSpinner sp) {
        sp.setFont(textFont);
    }

    public static void styleTextArea(JTextArea ta) {
        ta.setFont(textFont);
        ta.setLineWrap(true);
    }

    public static void styleProgressBar(JProgressBar pb) {
        pb.setFont(textFont);
        pb.setForeground(mainColor);
        pb.setStringPainted(true);
    }

    public static void styleTabbedPane(JTabbedPane tp) {
        tp.setFont(boldFont);
    }

    public static void styleScrollPane(JScrollPane sp) {
        sp.setBackground(bgColor);
    }
}