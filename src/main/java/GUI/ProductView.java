package GUI;

import DataAccess.ProductDAO;
import DataAccess.Utils;
import Model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
/**
 * Represents the panel for products
 */
public class ProductView extends JPanel{
    private ProductDAO productDAO;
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

    /**
     * constructor
     */
    public ProductView(ProductDAO productDAO) {
        this.productDAO = productDAO;
        setSize(500, 500);
        initComponents();
        layoutComponents();
        refreshTable();
    }

    /**
     * inits components
     */
    private void initComponents() {
        String[] columnNames = productDAO.getHeaders();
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

    /**
     * makes the panel look good
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(productTable);
        add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);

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

    /**
     * refreshes thetable
     */
    public void refreshTable() {
        tableModel.setRowCount(0);
        List<Product> productList = productDAO.findAll();
        Object[][] rowData = productDAO.getTableData(productList);
        Arrays.stream(rowData)
                .forEach(tableModel::addRow);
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

    public JTable getProductTable() {
        return productTable;
    }

    public void setProductTable(JTable productTable) {
        this.productTable = productTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTextField getProductNameField() {
        return productNameField;
    }

    public void setProductNameField(JTextField productNameField) {
        this.productNameField = productNameField;
    }

    public JTextField getProductPriceField() {
        return productPriceField;
    }

    public void setProductPriceField(JTextField productPriceField) {
        this.productPriceField = productPriceField;
    }

    public JTextField getCuantityField() {
        return cuantityField;
    }

    public void setCuantityField(JTextField cuantityField) {
        this.cuantityField = cuantityField;
    }

    public JTextField getId() {
        return id;
    }

    public void setId(JTextField id) {
        this.id = id;
    }

    public void setAddButton(JButton addButton) {
        this.addButton = addButton;
    }

    public void setEditButton(JButton editButton) {
        this.editButton = editButton;
    }

    public void setDeleteButton(JButton deleteButton) {
        this.deleteButton = deleteButton;
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public void setSaveButton(JButton saveButton) {
        this.saveButton = saveButton;
    }
}
