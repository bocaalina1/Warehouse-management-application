package org.example.BusinessLogic;

import org.example.DataAccess.OrderDAO;
import org.example.Model.OrderTable;

public class OrderTableBLL {
    private OrderDAO orderDAO;
    public OrderTableBLL(OrderDAO orderDAO) {
       this.orderDAO = orderDAO;
    }
    public void addOrder(OrderTable orderTable) {
        orderDAO.insert(orderTable);
    }
}
