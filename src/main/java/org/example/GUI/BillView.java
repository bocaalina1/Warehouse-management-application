package org.example.GUI;

import org.example.DataAccess.Utils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class BillView extends JPanel {
    private JTable billTable;
    private DefaultTableModel tableModel;
    private JButton downloadButton;
    private JButton downloadAllButton;

    public BillView() {

        setSize(800, 600);
        initcomponents();
        layoutComponents();
        refreshTable();
    }
    private void initcomponents() {
        String[] columnNames = Utils.getTableHeaders("log","assigment");
        tableModel = new DefaultTableModel(columnNames, 0);
        billTable = new JTable(tableModel);

        downloadButton = new JButton("Download");
        downloadAllButton = new JButton("Download All");

    }
    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(new JScrollPane(billTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(downloadButton);
        buttonPanel.add(downloadAllButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    public void refreshTable() {
        tableModel.setRowCount(0);
        Object[] rowData = Utils.getTableData("log","assigment");
        for (int i = 0; i < rowData.length; i++) {
            tableModel.addRow((Object[]) rowData[i]);
        }
    }

    public JTable getBillTable() {
        return billTable;
    }

    public void setBillTable(JTable billTable) {
        this.billTable = billTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JButton getDownloadButton() {
        return downloadButton;
    }

    public void setDownloadButton(JButton downloadButton) {
        this.downloadButton = downloadButton;
    }

    public JButton getDownloadAllButton() {
        return downloadAllButton;
    }

    public void setDownloadAllButton(JButton downloadAllButton) {
        this.downloadAllButton = downloadAllButton;
    }
}
