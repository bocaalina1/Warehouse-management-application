package org.example.GUI;

import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.DataAccess.ClientDAO;
import org.example.DataAccess.ProductDAO;
import org.example.Model.Product;

public class Controller {
    private View view;
    private ClientView clientView;
    private ProductView productView;
    private OrderTableView orderTableView;
    private AddOrderDialog addOrderDialog;

    private ProductBLL productBLL;
    private ClientBLL clientBLL;
    public Controller(View view) {
        this.view = view;
        this.productBLL = new ProductBLL(new ProductDAO());
        this.clientBLL = new ClientBLL(new ClientDAO());

        view.getViewClient().addActionListener((e -> openClientListTable()));
        view.getViewProduct().addActionListener((e -> openProductViewTable()));
        view.getViewOrder().addActionListener(e -> openOrderViewTable());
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
    private void helperAddClient() {


    }
    private void helperDeleteClient() {

    }
    private void helperEditClient() {

    }
    private void helperAddProduct() {

    }
    private void helperDeleteProduct() {

    }
    private void helperEditProduct() {

    }
    private void helperAddOrder() {

    }

}


