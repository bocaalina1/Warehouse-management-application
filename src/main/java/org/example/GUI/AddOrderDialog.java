package org.example.GUI;

import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.Model.Client;
import org.example.Model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddOrderDialog extends JDialog {
    private JComboBox<Client> clientCombo;
    private JComboBox<Product>  productCombo;
    private JTextField quantity;
    private JButton okButton;
    private JButton cancelButton;
    private ClientBLL clientBll;
    private ProductBLL productBll;

    public AddOrderDialog(Frame frame, ClientBLL clientBll, ProductBLL productBll) {
        super(frame,"Add new Order", true);
        this.clientBll = clientBll;
        this.productBll = productBll;

        setSize(400,300);
        setLocationRelativeTo(null);

        initComponents();
        layoutComponents();

    }
    private void initComponents() {
        List<Client> clients = clientBll.getAllClients();
        List<Product> products = productBll.getAllProducts();

        clientCombo = new JComboBox<>
                (clients.toArray(new Client[clients.size()]));
        productCombo = new JComboBox<>(products.toArray(new Product[products.size()]));
        quantity = new JTextField(10);
        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");

    }
    private void layoutComponents() {
        setLayout(new GridLayout(4,2,10,10));
        add(new JLabel("Client "));
        add(clientCombo);
        add(new JLabel("Product "));
        add(productCombo);
        add(new JLabel("Quantity "));
        add(quantity);
        add(okButton);
        add(cancelButton);
    }
}
