package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * The main view Frame
 */
public class View extends JFrame {
    private JMenuBar menuBar ;
    private JMenu ClientMenu;
    private JMenu ProductMenu;
    private JMenu OrderMenu;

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

        ClientMenu = new JMenu("Client");
        ProductMenu = new JMenu("Product");
        OrderMenu = new JMenu("Order");
        viewClient = new JMenuItem("View client");
        viewProduct = new JMenuItem("View product");
        viewOrder = new JMenuItem("View order");
        viewBills = new JMenuItem("View bills");

        ClientMenu.add(viewClient);
        ProductMenu.add(viewProduct);
        OrderMenu.add(viewOrder);
        OrderMenu.add(viewBills);

        menuBar.add(ClientMenu);
        menuBar.add(ProductMenu);
        menuBar.add(OrderMenu);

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

    public JMenuItem getViewBills() {
        return viewBills;
    }

    public void setViewBills(JMenuItem viewBills) {
        this.viewBills = viewBills;
    }
}
