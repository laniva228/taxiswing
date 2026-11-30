package org.example;

import javax.swing.*;
import java.awt.*;

public class ComponentsWindow extends JFrame {

    public ComponentsWindow() {
        setTitle("Новое окно — Компоненты");
        setSize(520, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppStyle.bgColor);

        JTabbedPane tabs = new JTabbedPane();
        AppStyle.styleTabbedPane(tabs);

        JComboBox<String> combo = new JComboBox<>(new String[]{"Эконом", "Комфорт", "Бизнес"});
        AppStyle.styleComboBox(combo);

        JCheckBox check = new JCheckBox("Детское кресло");
        AppStyle.styleCheckBox(check);

        JRadioButton radio1 = new JRadioButton("Наличные", true);
        JRadioButton radio2 = new JRadioButton("Карта");
        AppStyle.styleRadioButton(radio1);
        AppStyle.styleRadioButton(radio2);
        ButtonGroup group = new ButtonGroup();
        group.add(radio1);
        group.add(radio2);

        JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
        AppStyle.styleSpinner(spinner);

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(60);
        AppStyle.styleProgressBar(progress);

        JPanel tab1 = new JPanel(new GridLayout(5, 2, 10, 10));
        tab1.setBackground(AppStyle.bgColor);
        tab1.add(new JLabel("Тариф:")); tab1.add(combo);
        tab1.add(new JLabel("Опция:")); tab1.add(check);
        tab1.add(new JLabel("Оплата:"));
        JPanel rPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rPanel.setBackground(AppStyle.bgColor);
        rPanel.add(radio1); rPanel.add(radio2);
        tab1.add(rPanel);
        tab1.add(new JLabel("Пассажиров:")); tab1.add(spinner);
        tab1.add(new JLabel("Прогресс:")); tab1.add(progress);

        JTextArea area = new JTextArea(4, 20);
        AppStyle.styleTextArea(area);
        JScrollPane scroll = new JScrollPane(area);
        AppStyle.styleScrollPane(scroll);

        JPanel tab2 = new JPanel(new BorderLayout());
        tab2.setBackground(AppStyle.bgColor);
        tab2.add(scroll, BorderLayout.CENTER);

        tabs.addTab("Основное", tab1);
        tabs.addTab("Текст", tab2);
        add(tabs, BorderLayout.CENTER);

        JButton submitBtn = new JButton("Submit");
        AppStyle.styleButton(submitBtn, true);
        submitBtn.addActionListener(e -> {
            String pay = radio1.isSelected() ? "Наличные" : "Карта";
            String msg = "Тариф: " + combo.getSelectedItem()
                    + "\nКресло: " + (check.isSelected() ? "Да" : "Нет")
                    + "\nОплата: " + pay
                    + "\nПассажиров: " + spinner.getValue()
                    + "\nПрогресс: " + progress.getValue() + "%"
                    + "\nТекст: " + area.getText();
            JOptionPane.showMessageDialog(this, msg);
        });

        add(submitBtn, BorderLayout.SOUTH);
    }
}