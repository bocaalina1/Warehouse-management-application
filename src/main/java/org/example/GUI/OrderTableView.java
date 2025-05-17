package org.example.GUI;

import org.example.DataAccess.Utils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class OrderTableView extends JPanel {
    private JTable orderTable;
    private DefaultTableModel tableModel;
    private JButton addOrderButton;

    public OrderTableView() {
        setSize(800, 600);
        initComponents();
        layoutComponents();
        refreshTable();
    }
    private void initComponents() {
        String[] columnNames = Utils.getTableHeaders("OrderTable","assigment");
        tableModel = new DefaultTableModel(columnNames, 0);
        orderTable = new JTable(tableModel);

        addOrderButton = new JButton("Add Order");

    }
    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(new JScrollPane(orderTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addOrderButton);
        add(buttonPanel, BorderLayout.SOUTH);

    }
    private void refreshTable() {
        tableModel.setRowCount(0);
        Object[] rowData = Utils.getTableData("OrderTable","assigment");
        for (Object rowDatum : rowData) {
            tableModel.addRow((Object[]) rowDatum);
        }
    }

    public JButton getAddOrderButton() {
        return addOrderButton;
    }
}
