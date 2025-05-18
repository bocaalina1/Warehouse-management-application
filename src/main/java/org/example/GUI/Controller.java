package org.example.GUI;

import org.example.BusinessLogic.BillBLL;
import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.OrderTableBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.DataAccess.BillDAO;
import org.example.DataAccess.ClientDAO;
import org.example.DataAccess.OrderDAO;
import org.example.DataAccess.ProductDAO;
import org.example.Model.Bill;
import org.example.Model.Client;
import org.example.Model.OrderTable;
import org.example.Model.Product;

import javax.swing.*;
import java.awt.font.TextHitInfo;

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
    private void openClientListTable() {
        this.clientView = new ClientView();
        view.setContentPanel(clientView);

        clientView.getAddButton().addActionListener(e -> helperAddClient());
        clientView.getDeleteButton().addActionListener(e-> helperDeleteClient());
        clientView.getEditButton().addActionListener(e-> helperEditClient());
    }
    private void openProductViewTable() {
        this.productView = new ProductView();
       view.setContentPanel(productView);

       productView.getAddButton().addActionListener(e->helperAddProduct());
       productView.getDeleteButton().addActionListener(e -> helperDeleteProduct());
       productView.getEditButton().addActionListener(e-> helperEditProduct());

    }
    private void openOrderViewTable() {
        this.orderTableView = new OrderTableView();
        view.setContentPanel(orderTableView);

        orderTableView.getAddOrderButton().addActionListener(e->helperAddOrder());
    }
    private void refreshClientTable()
    {
        this.clientView.refreshTable();
    }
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
    private boolean isValidEmail(String email) {
        if (!email.matches("^\\S+@\\S+\\.\\S+$")) {
            JOptionPane.showMessageDialog(view, "Please enter a valid email address");
            return false;
        }
        return true;
    }
    private boolean isValidPhone(String phone) {
        if (!phone.matches("^\\d{10,11}$")) {
            JOptionPane.showMessageDialog(view, "Please enter a valid phone number (10 or 11 digits)");
            return false;
        }
        return true;
    }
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
    private void refreshProductTable() {
        productView.refreshTable();
    }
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
    private void refreshOrderTable() {
        orderTableView.refreshTable();
    }

    private void openBillList()
    {
        this.billView = new BillView();
        view.setContentPanel(billView);

        billView.getDownloadButton().addActionListener(e -> helperDonwload());
        billView.getDownloadAllButton().addActionListener(e -> helperDownloadAll());
    }
    private void helperDonwload(){

    }
    private void helperDownloadAll(){

    }
}


