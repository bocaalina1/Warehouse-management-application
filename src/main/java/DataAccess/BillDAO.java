package DataAccess;

import Connection.ConnectionFactory;
import Model.Bill;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * BillDAO provides access to the db
 * Since Bill is a record it needs special treatement, it should
 * not implement Update and Delete.
 */
public class BillDAO {
    private Bill bill;
    protected static final Logger log = Logger.getLogger(BillDAO.class.getName());

    /**
     * Default constructor
     */
    public BillDAO() {
    }

    /**
     Creates a SELECT SQL query for fiding an entity by the specified field.
     * @param field The field name to search by (use "id" for primary key)
     * @return A SQL SELECT query string
     */
    private String createSelectQuery(String field) {
        StringBuilder query = new StringBuilder();
        query.append("SELECT ");
        query.append("* FROM ");
        query.append("log");
        query.append(" WHERE ").append(field).append(" = ?");
        return query.toString();
    }

    /**
     * Creates an INSERT SQL Query for the entity type
     * @return A SQL INSERT query string
     */
    private String createInsertQuery() {
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO ");
        query.append("log");
        query.append(" (id, clientName, productName, cuantity, totalPrice, date)");
        query.append(" VALUES(?, ?, ?, ?, ?, ?)");

        return query.toString();
    }

    /**
     * inserts a new bill
     * @param bill the bill to be added
     */
    public void insertBill(Bill bill) {
        String query = createInsertQuery();
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "" + bill.id());
            ps.setString(2, "" + bill.clientName());
            ps.setString(3, "" + bill.productName());
            ps.setString(4, "" + bill.cuantity());
            ps.setString(5, "" + bill.totalPrice());
            ps.setString(6, "" + bill.date());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    /**
     * select a specific bill
     * @param bill
     */
    private void selectBill(Bill bill) {


    }

    /**
     * Finds a Bill in db by its id
     * @param billId
     * @return
     */
    public Bill findById(int billId) {
        String query = createSelectQuery("id");
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
           con = ConnectionFactory.getConnection();
           ps = con.prepareStatement(query);

            ps.setInt(1, billId);
            rs = ps.executeQuery();
            if(rs.next())
            {
                String clientName = rs.getString("clientName");
                String productName = rs.getString("productName");
                int cuantity = rs.getInt("cuantity");
                float price = rs.getFloat("totalPrice");
                Date date = rs.getDate("date");

                return new Bill(billId, clientName, productName, cuantity, price, date);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        finally{
            ConnectionFactory.close(rs);
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
       return null;
    }

    /**
     * Provides a list with all the Bill
     * @return
     */
    public List<Bill> findAll() {
        List<Bill> bills = new ArrayList<Bill>();
        String query = "SELECT * FROM log";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();

            while(rs.next())
            {
                int id = rs.getInt("id");
                String clientName = rs.getString("clientName");
                String productName = rs.getString("productName");
                int cuantity = rs.getInt("cuantity");
                float price = rs.getFloat("totalPrice");
                Date date = rs.getDate("date");

                bills.add(new Bill(id, clientName, productName, cuantity, price, date));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        finally{
            ConnectionFactory.close(rs);
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
        return null;
    }
}
