import BusinessLogic.ClientBLL;
import BusinessLogic.ProductBLL;
import DataAccess.ClientDAO;
import DataAccess.ProductDAO;
import GUI.Controller;
import GUI.View;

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
