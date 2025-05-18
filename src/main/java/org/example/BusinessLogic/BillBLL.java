package org.example.BusinessLogic;

import org.example.DataAccess.BillDAO;
import org.example.Model.Bill;

import java.util.List;

public class BillBLL {
    private BillDAO billDAO;
    public BillBLL(BillDAO billDAO) {
        this.billDAO = billDAO;
    }
    public void addNewBill(Bill bill) {
        billDAO.insertBill(bill);
    }
    public List<Bill> getAllBills() {
       return  billDAO.findAll();
    }
    public Bill getBillById(int id) {
        return billDAO.findById(id);
    }
}
