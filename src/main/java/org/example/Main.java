package org.example;

import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.DataAccess.ClientDAO;
import org.example.DataAccess.ProductDAO;
import org.example.GUI.*;

public class Main {
  public static void main(String[] args) {
//        String findStatementString = "SELECT * FROM student WHERE id = ?";
//
//        try (Connection dbConnection = ConnectionFactory.getConnection();
//             PreparedStatement statement = dbConnection.prepareStatement(findStatementString)) {
//
//            statement.setLong(1, 3);
//            try (ResultSet resultSet = statement.executeQuery()) {
//                while (resultSet.next()) {
//                    System.out.println("Student found: " + resultSet.getString("name"));
//                }
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//      View view = new View();
//      view.setVisible(true);
      ClientDAO clientDAO = new ClientDAO();
      ClientBLL clientBLL = new ClientBLL(clientDAO);
      ProductDAO productDAO = new ProductDAO();
      ProductBLL productBLL = new ProductBLL(productDAO);

    View view = new View();
    Controller controller = new Controller(view);
    view.setVisible(true);
    }


}
