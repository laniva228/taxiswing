package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Taxi Dashboard");
        setSize(900, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel(new GridLayout(7, 1, 8, 8));
        sidebar.setBackground(AppStyle.sidebarColor);
        sidebar.setPreferredSize(new Dimension(190, 0));

        JLabel title = new JLabel("TAXI", SwingConstants.CENTER);
        title.setFont(AppStyle.titleFont);
        title.setForeground(Color.WHITE);

        JButton openWindowBtn = new JButton("Новое окно");
        JButton addBtn = new JButton("+ Добавить");
        JButton editBtn = new JButton("Изменить");
        JButton delBtn = new JButton("Удалить");
        JButton refBtn = new JButton("Обновить");

        AppStyle.styleButton(openWindowBtn, true);
        AppStyle.styleButton(addBtn, false);
        AppStyle.styleButton(editBtn, false);
        AppStyle.styleButton(delBtn, false);
        AppStyle.styleButton(refBtn, false);

        sidebar.add(title);
        sidebar.add(openWindowBtn);
        sidebar.add(addBtn);
        sidebar.add(editBtn);
        sidebar.add(delBtn);
        sidebar.add(refBtn);
        add(sidebar, BorderLayout.WEST);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(AppStyle.bgColor);

        JLabel countLabel = new JLabel("Поездок: 0");
        JLabel sumLabel = new JLabel("Сумма: 0 тг");
        AppStyle.styleCard(countLabel, AppStyle.textColor);
        AppStyle.styleCard(sumLabel, AppStyle.mainColor);

        JPanel topStats = new JPanel(new GridLayout(1, 2, 10, 0));
        topStats.setBackground(AppStyle.bgColor);
        topStats.add(countLabel);
        topStats.add(sumLabel);
        mainPanel.add(topStats, BorderLayout.NORTH);

        String[] cols = {"ID", "ID вод.", "Водитель", "ID пасс.", "Пассажир", "Откуда", "Куда", "Цена"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        AppStyle.styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);
        AppStyle.styleScrollPane(scrollPane);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        Controller controller = new Controller(this, new TaxiDAO(), model, table, countLabel, sumLabel);

        openWindowBtn.addActionListener(e -> {
            ComponentsWindow w = new ComponentsWindow();
            w.setVisible(true);
        });
        addBtn.addActionListener(e -> controller.add());
        editBtn.addActionListener(e -> controller.edit());
        delBtn.addActionListener(e -> controller.delete());
        refBtn.addActionListener(e -> controller.load());

        controller.load();
    }
}