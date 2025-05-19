package GUI;

import javax.swing.*;
import java.awt.*;

/**
 * The main view Frame
 */
public class View extends JFrame {
    private JMenuBar menuBar ;
    private JMenu clientMenu;
    private JMenu productMenu;
    private JMenu orderMenu;

    private JMenuItem viewClient;
    private JMenuItem viewProduct;
    private JMenuItem viewOrder;
    private JMenuItem viewBills;


    private JPanel contentPanel;

    /**
     * creates the view
     */
    public View() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Orders Management");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        menuBar = new JMenuBar();

        clientMenu = new JMenu("Client");
        productMenu = new JMenu("Product");
        orderMenu = new JMenu("Order");
        viewClient = new JMenuItem("View client");
        viewProduct = new JMenuItem("View product");
        viewOrder = new JMenuItem("View order");
        viewBills = new JMenuItem("View bills");

        clientMenu.add(viewClient);
        productMenu.add(viewProduct);
        orderMenu.add(viewOrder);
        orderMenu.add(viewBills);

        menuBar.add(clientMenu);
        menuBar.add(productMenu);
        menuBar.add(orderMenu);

        setJMenuBar(menuBar);

        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        add(contentPanel, BorderLayout.CENTER);
    }

    /**
     * changes the panel
     * @param panel
     */
    public void setContentPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public void setMenuBar(JMenuBar menuBar) {
        this.menuBar = menuBar;
    }

    public JMenu getClientMenu() {
        return clientMenu;
    }

    public void setClientMenu(JMenu clientMenu) {
        this.clientMenu = clientMenu;
    }

    public JMenu getProductMenu() {
        return productMenu;
    }

    public void setProductMenu(JMenu productMenu) {
        this.productMenu = productMenu;
    }

    public JMenu getOrderMenu() {
        return orderMenu;
    }

    public void setOrderMenu(JMenu orderMenu) {
        this.orderMenu = orderMenu;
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

    public JMenuItem getViewBills() {
        return viewBills;
    }

    public void setViewBills(JMenuItem viewBills) {
        this.viewBills = viewBills;
    }
}
