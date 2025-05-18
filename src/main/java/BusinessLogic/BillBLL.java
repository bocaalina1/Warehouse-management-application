package BusinessLogic;

import DataAccess.BillDAO;
import Model.Bill;

import java.util.List;

/**
 *Business Logic Layer class for Bill operations.
 * This class serves as an intermediary betwn the presentation layer and the data acces leyer for bill-related operations.
 * @author bocaalina
 */
public class BillBLL {
    private BillDAO billDAO;

    /**
     * Constructs a new BillBLL with the specified BillDAO
     * @param billDAO
     */
    public BillBLL(BillDAO billDAO) {
        this.billDAO = billDAO;
    }

    /**
     * Adds a new bill to the DB
     * @param bill The bill to be added
     */
    public void addNewBill(Bill bill) {
        billDAO.insertBill(bill);
    }

    /**
     * Retrieves all bill from the system
     * @return
     */
    public List<Bill> getAllBills() {
       return  billDAO.findAll();
    }

    /**
     * Retrieves a bill by its ID
     * @param id by which we search
     * @return The bill with that id
     */
    public Bill getBillById(int id) {
        return billDAO.findById(id);
    }
}
