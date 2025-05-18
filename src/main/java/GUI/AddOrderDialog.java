package GUI;

import BusinessLogic.BillBLL;
import BusinessLogic.ClientBLL;
import BusinessLogic.ProductBLL;
import Model.Client;
import Model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * This class helps by creating a dialog so that you can create a new order
 */
public class AddOrderDialog extends JDialog {
    private JComboBox<Client> clientCombo;
    private JComboBox<Product>  productCombo;
    private JTextField quantity;
    private JTextField idO;
    private JButton okButton;
    private JButton cancelButton;
    private ClientBLL clientBll;
    private ProductBLL productBll;
    private BillBLL billBll;

    /**
     * Constructor for addOderDialog
     * @param frame
     * @param clientBll
     * @param productBll
     * @param billBll
     */
    public AddOrderDialog(Frame frame, ClientBLL clientBll, ProductBLL productBll, BillBLL billBll) {
        super(frame,"Add new Order", true);
        this.clientBll = clientBll;
        this.productBll = productBll;
        this.billBll = billBll;

        setSize(400,300);
        setLocationRelativeTo(null);

        initComponents();
        layoutComponents();

    }

    /**
     * Intialize all instance varible
     */
    private void initComponents() {
        List<Client> clients = clientBll.getAllClients();
        List<Product> products = productBll.getAllProducts();

        clientCombo = new JComboBox<>
                (clients.toArray(new Client[clients.size()]));
        productCombo = new JComboBox<>(products.toArray(new Product[products.size()]));
        quantity = new JTextField(10);
        idO = new JTextField(10);
        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");

    }

    /**
     * Helps by creating the layout structor of the dialog
     */
    private void layoutComponents() {
        setLayout(new GridLayout(5,2,10,10));
        add(new JLabel("Id order:"));
        add(idO);
        add(new JLabel("Client "));
        add(clientCombo);
        add(new JLabel("Product "));
        add(productCombo);
        add(new JLabel("Quantity "));
        add(quantity);
        add(okButton);
        add(cancelButton);
    }

    public JComboBox<Client> getClientCombo() {
        return clientCombo;
    }

    public void setClientCombo(JComboBox<Client> clientCombo) {
        this.clientCombo = clientCombo;
    }

    public JComboBox<Product> getProductCombo() {
        return productCombo;
    }

    public void setProductCombo(JComboBox<Product> productCombo) {
        this.productCombo = productCombo;
    }

    public JTextField getQuantity() {
        return quantity;
    }

    public void setQuantity(JTextField quantity) {
        this.quantity = quantity;
    }

    public JButton getOkButton() {
        return okButton;
    }

    public void setOkButton(JButton okButton) {
        this.okButton = okButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }

    public void setCancelButton(JButton cancelButton) {
        this.cancelButton = cancelButton;
    }

    public ClientBLL getClientBll() {
        return clientBll;
    }

    public void setClientBll(ClientBLL clientBll) {
        this.clientBll = clientBll;
    }

    public ProductBLL getProductBll() {
        return productBll;
    }

    public void setProductBll(ProductBLL productBll) {
        this.productBll = productBll;
    }

    public JTextField getIdO() {
        return idO;
    }

    public void setIdO(JTextField idO) {
        this.idO = idO;
    }
}
