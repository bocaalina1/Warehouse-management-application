package org.example;

import org.example.BusinessLogic.ClientBLL;
import org.example.Connection.ConnectionFactory;
import org.example.DataAccess.ClientDAO;
import org.example.GUI.ClientView;
import org.example.GUI.View;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
      ClientView view = new ClientView(clientBLL);
      view.setVisible(true);
    }

}
