package org.example.GUI;

import java.awt.event.MouseAdapter;

public class Controller {
    private View view;
    public Controller(View view) {
        this.view = view;

        view.getViewClient().addActionListener((e -> openClientListTable()));
        view.getViewProduct().addActionListener((e -> openProductViewTable()));
        view.getViewOrder().addActionListener(e -> openOrderViewTable());
    }
    private void openClientListTable() {

    }
    private void openProductViewTable() {

    }
    private void openOrderViewTable() {

    }
}
