package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Controller {

    private Component parent;
    private TaxiDAO dao;
    private DefaultTableModel model;
    private JTable table;
    private JLabel countLabel;
    private JLabel sumLabel;

    public Controller(Component parent, TaxiDAO dao, DefaultTableModel model,
                      JTable table, JLabel countLabel, JLabel sumLabel) {
        this.parent = parent;
        this.dao = dao;
        this.model = model;
        this.table = table;
        this.countLabel = countLabel;
        this.sumLabel = sumLabel;
    }

    public void load() {
        model.setRowCount(0);
        List<Object[]> rows = dao.getAllTripsForTable();
        double sum = 0;

        for (Object[] r : rows) {
            model.addRow(r);
            sum += ((Number) r[7]).doubleValue();
        }

        countLabel.setText("Поездок: " + rows.size());
        sumLabel.setText("Сумма: " + sum + " тг");
    }

    public void add() {
        JComboBox<String> driverBox = new JComboBox<>(dao.getDriversList().toArray(new String[0]));
        JComboBox<String> passengerBox = new JComboBox<>(dao.getPassengersList().toArray(new String[0]));
        JTextField fromField = new JTextField();
        JTextField toField = new JTextField();
        JTextField priceField = new JTextField();

        AppStyle.styleComboBox(driverBox);
        AppStyle.styleComboBox(passengerBox);
        AppStyle.styleTextField(fromField);
        AppStyle.styleTextField(toField);
        AppStyle.styleTextField(priceField);

        JPanel p = new JPanel(new GridLayout(5, 2, 5, 5));
        p.add(new JLabel("Водитель:")); p.add(driverBox);
        p.add(new JLabel("Пассажир:")); p.add(passengerBox);
        p.add(new JLabel("Откуда:")); p.add(fromField);
        p.add(new JLabel("Куда:")); p.add(toField);
        p.add(new JLabel("Цена:")); p.add(priceField);

        int res = JOptionPane.showConfirmDialog(parent, p, "Добавить", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            try {
                int dId = Integer.parseInt(driverBox.getSelectedItem().toString().split(" — ")[0]);
                int pId = Integer.parseInt(passengerBox.getSelectedItem().toString().split(" — ")[0]);
                double price = Double.parseDouble(priceField.getText());
                dao.addTrip(dId, pId, fromField.getText(), toField.getText(), price);
                load();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "Проверь данные!");
            }
        }
    }

    public void edit() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(parent, "Выбери строку!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        JTextField fromField = new JTextField(model.getValueAt(row, 5).toString());
        JTextField toField = new JTextField(model.getValueAt(row, 6).toString());
        JTextField priceField = new JTextField(model.getValueAt(row, 7).toString());

        AppStyle.styleTextField(fromField);
        AppStyle.styleTextField(toField);
        AppStyle.styleTextField(priceField);

        JPanel p = new JPanel(new GridLayout(3, 2, 5, 5));
        p.add(new JLabel("Откуда:")); p.add(fromField);
        p.add(new JLabel("Куда:")); p.add(toField);
        p.add(new JLabel("Цена:")); p.add(priceField);

        int res = JOptionPane.showConfirmDialog(parent, p, "Изменить", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            try {
                double price = Double.parseDouble(priceField.getText());
                dao.updateTrip(id, fromField.getText(), toField.getText(), price);
                load();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "Проверь цену!");
            }
        }
    }

    public void delete() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(parent, "Выбери строку!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        dao.deleteTrip(id);
        load();
    }
}