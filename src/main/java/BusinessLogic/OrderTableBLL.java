package BusinessLogic;

import DataAccess.OrderDAO;
import Model.OrderTable;

/**
 * Bisness Logic Layer class for Order operations
 * This class serves as an intermediary between the presentation layer
 * and the data access layer for order related operations
 */
public class OrderTableBLL {
    private OrderDAO orderDAO;

    /**
     * Construct a new OrderTableBLL with the specified OrderDAO
     * @param orderDAO
     */
    public OrderTableBLL(OrderDAO orderDAO) {
       this.orderDAO = orderDAO;
    }

    /**
     * ADDs a new Order
     * @param orderTable
     */
    public void addOrder(OrderTable orderTable) {
        orderDAO.insert(orderTable);
    }
}
