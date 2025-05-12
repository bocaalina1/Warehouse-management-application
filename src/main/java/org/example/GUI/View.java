package org.example.GUI;

import javax.swing.*;
import java.awt.*;

public class View extends JFrame {
    private JMenuBar menuBar ;
    private JMenu ClientMenu;
    private JMenu ProductMenu;
    private JMenu OrderMenu;
    private JMenuItem viewClient;
    private JMenuItem viewProduct;
    private JMenuItem viewOrder;
    private JPanel clientPanel;
    private JPanel productPanel;
    private JPanel orderPanel;

    public View() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Orders Management");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        menuBar = new JMenuBar();
        ClientMenu = new JMenu("Client");
        ProductMenu = new JMenu("Product");
        OrderMenu = new JMenu("Order");
        viewClient = new JMenuItem("View client");
        viewProduct = new JMenuItem("View product");
        viewOrder = new JMenuItem("View order");
        ClientMenu.add(viewClient);
        ProductMenu.add(viewProduct);
        OrderMenu.add(viewOrder);
        menuBar.add(ClientMenu);
        menuBar.add(ProductMenu);
        menuBar.add(OrderMenu);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(BorderLayout.NORTH, menuBar);

        add(panel, BorderLayout.CENTER);
    }

    public void setMenuBar(JMenuBar menuBar) {
        this.menuBar = menuBar;
    }

    public JMenu getClientMenu() {
        return ClientMenu;
    }

    public void setClientMenu(JMenu clientMenu) {
        ClientMenu = clientMenu;
    }

    public JMenu getProductMenu() {
        return ProductMenu;
    }

    public void setProductMenu(JMenu productMenu) {
        ProductMenu = productMenu;
    }

    public JMenu getOrderMenu() {
        return OrderMenu;
    }

    public void setOrderMenu(JMenu orderMenu) {
        OrderMenu = orderMenu;
    }

    public JMenuItem getViewClient() {
        return viewClient;
    }

    public void setViewClient(JMenuItem viewClient) {
        this.viewClient = viewClient;
    }

    public JMenuItem getViewProduct() {
        return viewProduct;
    }

    public void setViewProduct(JMenuItem viewProduct) {
        this.viewProduct = viewProduct;
    }

    public JMenuItem getViewOrder() {
        return viewOrder;
    }

    public void setViewOrder(JMenuItem viewOrder) {
        this.viewOrder = viewOrder;
    }

    public JPanel getProductPanel() {
        return productPanel;
    }

    public void setProductPanel(JPanel productPanel) {
        this.productPanel = productPanel;
    }

    public JPanel getOrderPanel() {
        return orderPanel;
    }

    public void setOrderPanel(JPanel orderPanel) {
        this.orderPanel = orderPanel;
    }

    public JPanel getClientPanel() {
        return clientPanel;
    }

    public void setClientPanel(JPanel clientPanel) {
        this.clientPanel = clientPanel;
    }
}
