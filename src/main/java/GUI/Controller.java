package GUI;

import BusinessLogic.BillBLL;
import BusinessLogic.ClientBLL;
import BusinessLogic.OrderTableBLL;
import BusinessLogic.ProductBLL;
import DataAccess.BillDAO;
import DataAccess.ClientDAO;
import DataAccess.OrderDAO;
import DataAccess.ProductDAO;
import Model.Bill;
import Model.Client;
import Model.OrderTable;
import Model.Product;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Documented;

/**
 * This class is the "Brain" of the GUI
 * Adds functionality to all buttons
 */
public class Controller {
    private View view;
    private ClientView clientView;
    private ProductView productView;
    private OrderTableView orderTableView;
    private AddOrderDialog addOrderDialog;
    private BillView billView;

    private ProductBLL productBLL;
    private ClientBLL clientBLL;
    private OrderTableBLL orderTableBLL;
    private BillBLL billBLL;


    /**
     * Constructor
     * @param view
     */
    public Controller(View view) {
        this.view = view;
        this.productBLL = new ProductBLL(new ProductDAO());
        this.clientBLL = new ClientBLL(new ClientDAO());
        this.orderTableBLL = new OrderTableBLL(new OrderDAO());
        this.billBLL = new BillBLL(new BillDAO());

        view.getViewClient().addActionListener((e -> openClientListTable()));
        view.getViewProduct().addActionListener((e -> openProductViewTable()));
        view.getViewOrder().addActionListener(e -> openOrderViewTable());
        view.getViewBills().addActionListener(e-> openBillList());
    }

    /**
     * By pressing the viewClients JMenuItem its swiches tha panel to
     * the ClientView panel
     */
    private void openClientListTable() {
        this.clientView = new ClientView(new ClientDAO());
        view.setContentPanel(clientView);

        clientView.getAddButton().addActionListener(e -> helperAddClient());
        clientView.getDeleteButton().addActionListener(e-> helperDeleteClient());
        clientView.getEditButton().addActionListener(e-> helperEditClient());
    }

    /**
     * By pressing the viewProduct JMenuItem its swiches tha panel to
     * the ProductView panel
     */
    private void openProductViewTable() {
        this.productView = new ProductView( new ProductDAO());
       view.setContentPanel(productView);

       productView.getAddButton().addActionListener(e->helperAddProduct());
       productView.getDeleteButton().addActionListener(e -> helperDeleteProduct());
       productView.getEditButton().addActionListener(e-> helperEditProduct());

    }
    /**
     * By pressing the OrderClients JMenuItem its swiches tha panel to
     * the OrderView panel
     */
    private void openOrderViewTable() {
        this.orderTableView = new OrderTableView(new OrderDAO());
        view.setContentPanel(orderTableView);

        orderTableView.getAddOrderButton().addActionListener(e->helperAddOrder());
    }

    /**
     * refreshes the client table after a CRUD operation
     */
    private void refreshClientTable()
    {
        this.clientView.refreshTable();
    }

    /**
     * Adds a new client form inputs with validation
     */
    private void helperAddClient() {

            String idText = clientView.getIdField().getText().trim();
            String name = clientView.getNameField().getText().trim();
            String address = clientView.getAddressField().getText().trim();
            String phone = clientView.getPhoneField().getText().trim();
            String email = clientView.getMailField().getText().trim();

            if(name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty())
            {
                JOptionPane.showMessageDialog(view, "Please fill all the fields");
                return;
            }

            int id;
            try {
            id = Integer.parseInt(idText);
            }catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Please enter a valid ID");
                return;
            }
            if(!isValidEmail(email)) return;
            if(!isValidPhone(phone)) return;
            if(!isValidName(name)) return;

            Client client = new Client(id, name, address, phone, email);
            clientBLL.addNewClient(client);

            JOptionPane.showMessageDialog(view, "new client created");
            refreshClientTable();

    }

    /**
     * helper method to validate the name
     * @param name
     * @return
     */
    private boolean isValidName(String name) {
        if (name.length() < 2 || name.length() > 50) {
            JOptionPane.showMessageDialog(view, "Name must be between 2 and 50 characters");
            return false;
        }
        if (!name.matches("^[a-zA-Z\\s'-]+$")) {
            JOptionPane.showMessageDialog(view, "Name contains invalid characters");
            return false;
        }
        return true;
    }

    /**
     * helper method to validate the email
     * @param email
     * @return
     */
    private boolean isValidEmail(String email) {
        if (!email.matches("^\\S+@\\S+\\.\\S+$")) {
            JOptionPane.showMessageDialog(view, "Please enter a valid email address");
            return false;
        }
        return true;
    }

    /**
     * helper method to validate the phone number
     * @param phone
     * @return
     */
    private boolean isValidPhone(String phone) {
        if (!phone.matches("^\\d{10,11}$")) {
            JOptionPane.showMessageDialog(view, "Please enter a valid phone number (10 or 11 digits)");
            return false;
        }
        return true;
    }

    /**
     * Deletes a selected client
     */
    private void helperDeleteClient() {
        int selectedRow = clientView.getClientTable().getSelectedRow();
        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(view, "Please select a client to delete");
            return;
        }
        int clientID = Integer.parseInt(clientView.getClientTable().getValueAt(selectedRow, 0).toString());

        boolean deleted = clientBLL.deleteClient(clientID);

        if(deleted)
        {
            JOptionPane.showMessageDialog(view, "client deleted");
            refreshClientTable();
        }
        else
            JOptionPane.showMessageDialog(view, "client not deleted");
    }

    /**
     * Edits an existing client
     */
    private void helperEditClient() {
        int selectedRow = clientView.getClientTable().getSelectedRow();
        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(view, "Please select a client to delete");
            return;
        }
        try{
            int clientID = Integer.parseInt(clientView.getClientTable().getValueAt(selectedRow, 0).toString());
            String name = clientView.getClientTable().getValueAt(selectedRow, 1).toString();
            String address = clientView.getClientTable().getValueAt(selectedRow, 2).toString();
            String phone = clientView.getClientTable().getValueAt(selectedRow, 3).toString();
            String email = clientView.getClientTable().getValueAt(selectedRow, 4).toString();

            clientView.getIdField().setText(String.valueOf(clientID));
            clientView.getNameField().setText(name);
            clientView.getAddressField().setText(address);
            clientView.getPhoneField().setText(phone);
            clientView.getMailField().setText(email);

            clientView.getSaveButton().addActionListener(e -> {
                String newName = clientView.getNameField().getText().trim();
                String newAddress = clientView.getAddressField().getText().trim();
                String newPhone = clientView.getPhoneField().getText().trim();
                String newEmail = clientView.getMailField().getText().trim();

                if(newName.isEmpty() || newAddress.isEmpty() || newPhone.isEmpty() || newEmail.isEmpty())
                {
                    JOptionPane.showMessageDialog(view, "Please fill all the fields");
                    return;
                }
                 if(!isValidName(newName)) return;
                 if(!isValidPhone(newPhone)) return;
                 if(!isValidEmail(newEmail)) return;

                 Client updatedClient = new Client(clientID, newName, newAddress, newPhone, newEmail);
                 clientBLL.updateClient(updatedClient);
                 refreshClientTable();
            });
        }catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error while editing: " +e.getMessage());
        }
    }

    /**
     * Adds a new product
     */
    private void helperAddProduct() {
        String id = productView.getId().getText().trim();
        String name = productView.getProductNameField().getText().trim();
        String price = productView.getProductPriceField().getText().trim();
        String cuantity =productView.getCuantityField().getText().trim();

        int idProduct;
        try{
            idProduct = Integer.parseInt(id);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Please enter a valid id");
            return;
        }

        float priceProduct;
        try{
            priceProduct = Float.parseFloat(price);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Please enter a valid price");
            return;
        }
        int cuantityProduct;
        try{
            cuantityProduct = Integer.parseInt(cuantity);
        }catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Please enter a valid cuantity");
            return;
        }

        Product product = new Product(idProduct,name, priceProduct,cuantityProduct);
        productBLL.addProduct(product);
        JOptionPane.showMessageDialog(view, "Product added");
        refreshProductTable();
    }

    /**
     * refreshes the product table
     */
    private void refreshProductTable() {
        productView.refreshTable();
    }

    /**
     * deletes a product
     */
    private void helperDeleteProduct() {
        int selectedRow = productView.getProductTable().getSelectedRow();
        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(view, "Please select a product to delete");
            return;
        }
        int productID = Integer.parseInt(productView.getProductTable().getValueAt(selectedRow, 0).toString());

        boolean deleted = productBLL.deleteProduct(productID);

        if(deleted)
        {
            JOptionPane.showMessageDialog(view, "Product deleted");
            refreshProductTable();
        }
        else
            JOptionPane.showMessageDialog(view, "Product not deleted");
    }

    /**
     * edits a product
     */
    private void helperEditProduct() {
        int selectedRow = productView.getProductTable().getSelectedRow();
        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(view, "Please select a product to delete");
            return;
        }
        try{
            int productID = Integer.parseInt(productView.getProductTable().getValueAt(selectedRow, 0).toString());
            String name = productView.getProductTable().getValueAt(selectedRow, 1).toString();
            String price = productView.getProductTable().getValueAt(selectedRow, 2).toString();
            String cuntity = productView.getProductTable().getValueAt(selectedRow, 3).toString();


            productView.getId().setText(String.valueOf(productID));
            productView.getProductNameField().setText(name);
            productView.getProductPriceField().setText(price);
            productView.getCuantityField().setText(cuntity);

            productView.getSaveButton().addActionListener(e -> {
                //String id = productView.getId().getText().trim();
                String nameNew = productView.getProductNameField().getText().trim();
                String priceNew = productView.getProductPriceField().getText().trim();
                String cuantityNew =productView.getCuantityField().getText().trim();


                if(nameNew.isEmpty() || priceNew.isEmpty() || priceNew.isEmpty() || cuantityNew.isEmpty())
                {
                    JOptionPane.showMessageDialog(view, "Please fill all the fields");
                    return;
                }
                float priceProduct;
                try{
                    priceProduct = Float.parseFloat(priceNew);
                }catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Please enter a valid price");
                    return;
                }
                int cuantityProduct;
                try{
                    cuantityProduct = Integer.parseInt(cuantityNew);
                }catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Please enter a valid cuantity");
                    return;
                }
                Product updatedProduct = new Product(productID, nameNew,priceProduct , cuantityProduct);
                productBLL.updateProduct(updatedProduct);
                refreshProductTable();
            });
        }catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error while editing: " +ex.getMessage());
        }
    }

    /**
     * adds a new order
     */
    private void helperAddOrder() {
        AddOrderDialog dialog = new AddOrderDialog(view, clientBLL, productBLL,billBLL);
        dialog.getOkButton().addActionListener(e -> {
            try {
                String id = dialog.getIdO().getText().trim();
                Client selectedClient = (Client) dialog.getClientCombo().getSelectedItem();
                Product selectedProduct = (Product) dialog.getProductCombo().getSelectedItem();
                String quantityText = dialog.getQuantity().getText().trim();

                if (id == null || selectedClient == null || selectedProduct == null || quantityText.isEmpty()) {
                    JOptionPane.showMessageDialog(view, "Please complete all fields.");
                    return;
                }

                int quantity = Integer.parseInt(quantityText);

                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(view, "Quantity must be greater than 0.");
                    return;
                }

                if (selectedProduct.getCuantity() < quantity) {
                    JOptionPane.showMessageDialog(view, "Not enough stock available.");
                    return;
                }
                int id0rde = Integer.parseInt(id);

                OrderTable newOrder = new OrderTable(id0rde, selectedClient.getIdClient(), selectedProduct.getIdProduct(), quantity);
                orderTableBLL.addOrder(newOrder);

                Bill bill = new Bill(id0rde,selectedClient.getName(), selectedProduct.getProductName(), quantity, selectedProduct.getProductPrice() * quantity);
                billBLL.addNewBill(bill); //cand generez o noua comanda generez si un nou bill.

                selectedProduct.setCuantity(selectedProduct.getCuantity() - quantity);
                productBLL.updateProduct(selectedProduct);

                JOptionPane.showMessageDialog(view, "Order placed successfully.");
                dialog.dispose();

               refreshOrderTable();
               //refreshBillTable();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Invalid quantity.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error placing order: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        dialog.getCancelButton().addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    /**
     * refreshes the order table
     */
    private void refreshOrderTable() {
        orderTableView.refreshTable();
    }

    /**
     * opens the bill panel
     */
    private void openBillList()
    {
        this.billView = new BillView();
        view.setContentPanel(billView);

        billView.getDownloadButton().addActionListener(e -> helperDonwload());
        billView.getDownloadAllButton().addActionListener(e -> helperDownloadAll());
    }

    /**
     * refreshes the bill table
     */
    private void refreshBillTable()
    {
        billView.refreshTable();
    }

    /**
     * downloads a specific bill
     */
    private void helperDonwload(){
        int selectedRow = billView.getBillTable().getSelectedRow();
        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(view, "Please select a Bill");
            return;
        }
        try {
            int orderID = Integer.parseInt(billView.getBillTable().getValueAt(selectedRow, 0).toString());
            String clientName = billView.getBillTable().getValueAt(selectedRow, 1).toString();
            String productName = billView.getBillTable().getValueAt(selectedRow, 2).toString();
            int cuantity = Integer.parseInt(billView.getBillTable().getValueAt(selectedRow, 3).toString());
            float totalPrice = Float.parseFloat(billView.getBillTable().getValueAt(selectedRow, 4).toString());
            String data = billView.getBillTable().getValueAt(selectedRow, 5).toString();

            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream("generatedBills/bill_" + orderID + ".pdf"));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK);
            Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY);
            Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 14, BaseColor.BLACK);

            Paragraph title = new Paragraph("BILL", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20f);
            document.add(title);

            document.add(createLabeledParagraph("Order ID:", String.valueOf(orderID), labelFont, valueFont));
            document.add(createLabeledParagraph("Client Name:", clientName, labelFont, valueFont));
            document.add(createLabeledParagraph("Product Name:", productName, labelFont, valueFont));
            document.add(createLabeledParagraph("Quantity:", String.valueOf(cuantity), labelFont, valueFont));
            document.add(createLabeledParagraph("Total Price:", String.format("%.2f", totalPrice), labelFont, valueFont));
            document.add(createLabeledParagraph("Order Date:", data, labelFont, valueFont));

            document.close();
            JOptionPane.showMessageDialog(view, "Bill pdf saved successfully.");
        }catch (FileNotFoundException | DocumentException ex)
        {
            JOptionPane.showMessageDialog(view, "Error while making pdf");
        }

    }

    /**
     * Helps generating a paragraph
     * @param label
     * @param value
     * @param labelFont
     * @param valueFont
     * @return
     */
    private Paragraph createLabeledParagraph(String label, String value, Font labelFont, Font valueFont) {
        Chunk labelChunk = new Chunk(label + " ", labelFont);
        Chunk valueChunk = new Chunk(value, valueFont);
        Paragraph paragraph = new Paragraph();
        paragraph.add(labelChunk);
        paragraph.add(valueChunk);
        paragraph.setSpacingAfter(10f);
        return paragraph;
    }

    /**
     * downloads all bills
     */
    private void helperDownloadAll(){

    }
}


