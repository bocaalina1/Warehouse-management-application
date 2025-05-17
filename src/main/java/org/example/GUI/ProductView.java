package org.example.GUI;

import org.example.DataAccess.Utils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductView extends JPanel{
    private JTable productTable;
    private DefaultTableModel tableModel;

    private JTextField productNameField;
    private JTextField productPriceField;
    private JTextField cuantityField;
    private JTextField id;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton saveButton;

    public ProductView() {

        setSize(500, 500);


        initComponents();
        layoutComponents();
        refreshTable();
    }
    private void initComponents() {
        String[] columnNames = Utils.getTableHeaders("Product","assigment");
        tableModel = new DefaultTableModel(columnNames, 0);
        productTable = new JTable(tableModel);

        id = new JTextField();
        productNameField = new JTextField(10);
        productPriceField = new JTextField(10);
        cuantityField = new JTextField(10);

        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        saveButton = new JButton("Save");

        JScrollPane scrollPane = new JScrollPane(productTable);
        add(scrollPane);


    }
    private void layoutComponents() {
        setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(productTable);
        add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        JPanel inputPanel = new JPanel(new GridLayout(2,1,10,10));
        inputPanel.add(new JLabel("Product id"));
        inputPanel.add(id);
        inputPanel.add(new JLabel("Product Name"));
        inputPanel.add(productNameField);
        inputPanel.add(new JLabel("Product Price"));
        inputPanel.add(productPriceField);
        inputPanel.add(new JLabel("Cuantity"));
        inputPanel.add(cuantityField);
        add(inputPanel, BorderLayout.NORTH);

    }
    private void refreshTable() {
        tableModel.setRowCount(0);
        Object[] rowData = Utils.getTableData("Product","assigment");
        for(Object row : rowData) {
            tableModel.addRow((Object[])row);
        }
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }
}
