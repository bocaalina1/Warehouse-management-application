package DataAccess;


import Model.OrderTable;
/**
 * Data Access Object for Order entities.
 * <p>
 * This class provides database operations for the Order model by extending the generic
 * AbstractDA0 class. It inherits standard CRUD operations (create, read, update, delete)
 * and can be extended with Order-specific database operations as needed.
 * <p>
 * No additional implementation is required for basic CRUD operations as they are
 * inherited from the parent class.
 *
 */
 public class OrderDAO extends AbstractDA0<OrderTable> {
}
