package GUI;

import DataAccess.OrderDAO;
import java.util.List;
import Model.OrderTable;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

/**
 * this class creates the panel for orders
 */
public class OrderTableView extends JPanel {
    private OrderDAO dao;
    private JTable orderTable;
    private DefaultTableModel tableModel;
    private JButton addOrderButton;

    /**
     * contructor
     */
    public OrderTableView(OrderDAO dao) {
        this.dao = dao;
        setSize(800, 600);
        initComponents();
        layoutComponents();
        refreshTable();
    }

    /**
     * inits components
     */
    private void initComponents() {
        String[] columnNames = dao.getHeaders();
        tableModel = new DefaultTableModel(columnNames, 0);
        orderTable = new JTable(tableModel);

        addOrderButton = new JButton("Add Order");

    }

    /**
     * makes the panel look beautiful
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(new JScrollPane(orderTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addOrderButton);
        add(buttonPanel, BorderLayout.SOUTH);

    }

    /**
     * refreshes the table
     */
    public void refreshTable() {
        tableModel.setRowCount(0);
        List<OrderTable> orderTableList = dao.findAll();
        Object[][] rowData = dao.getTableData(orderTableList);
        Arrays.stream(rowData)
                .forEach(tableModel::addRow);
    }
    public JButton getAddOrderButton() {
        return addOrderButton;
    }
}
