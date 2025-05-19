package GUI;

import DataAccess.ClientDAO;
import Model.Client;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;


/**
 * The ClientView class helps changing the Panel from the main frame so
 * that the client table and specific operations can be done
 */
public class ClientView extends JPanel{
    private ClientDAO clientDAO;
    private JTable clientTable;
    private DefaultTableModel tableModel;

    private JTextField idField;
    private JTextField nameField;
    private JTextField mailField;
    private JTextField phoneField;
    private JTextField addressField;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton saveButton;

    /**
     * Constructor
     */
    public ClientView(ClientDAO client) {
        this.clientDAO = client;
        setSize(800, 600);
        initComponents();
        layoutComponents();
        refreshTable();
    }

    /**
     * Intialize the panel component
     */
    private void initComponents() {
        String[] columnNames = clientDAO.getHeaders();
        tableModel = new DefaultTableModel(columnNames, 0);
        clientTable = new JTable(tableModel);

        idField = new JTextField(10);
        nameField = new JTextField(100);
        mailField = new JTextField(35);
        phoneField = new JTextField(12);
        addressField = new JTextField(30);

        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        saveButton = new JButton("Save");

        JScrollPane scrollPane = new JScrollPane(clientTable);
        add(scrollPane);
    }

    /**
     * Structres the layout of the panel
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(clientTable);
        add(scrollPane, BorderLayout.CENTER);
        JPanel inputPanel = new JPanel( new GridLayout(3,2,10,10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Client"));
        inputPanel.add(new JLabel("ID"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Mail"));
        inputPanel.add(mailField);
        inputPanel.add(new JLabel("Phone"));
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Address"));
        inputPanel.add(addressField);
        add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);

        add(buttonPanel, BorderLayout.SOUTH);
        //add(buttonPanel);

    }

    /**
     * Refreshes the panel table
     */
    public void refreshTable() {
    tableModel.setRowCount(0);
    List<Client> list = clientDAO.findAll();
    Object[][] rowData = clientDAO.getTableData(list);
        Arrays.stream(rowData)
                .forEach(tableModel::addRow);
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public void setSaveButton(JButton saveButton) {
        this.saveButton = saveButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public void setEditButton(JButton editButton) {
        this.editButton = editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public void setDeleteButton(JButton deleteButton) {
        this.deleteButton = deleteButton;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public void setAddButton(JButton addButton) {
        this.addButton = addButton;
    }

    public JTextField getAddressField() {
        return addressField;
    }

    public JTextField getPhoneField() {
        return phoneField;
    }

    public JTextField getMailField() {
        return mailField;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getIdField() {
        return idField;
    }

    public JTable getClientTable() {
        return clientTable;
    }

}
