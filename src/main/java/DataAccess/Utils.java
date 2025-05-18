package DataAccess;

import Connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * This class helps retriving the table head, and the table data
 */
public class Utils {

    /**
     * Gets the Table Header using reflection
     * @param tableName
     * @param databaseName
     * @return
     */
    public static String[] getTableHeaders(String tableName, String databaseName) {
        List<String> headers = new ArrayList<>();
        String query = "SELECT COLUMN_NAME " +
                "FROM INFORMATION_SCHEMA.COLUMNS "+
                "WHERE TABLE_SCHEMA = ? AND TABLE_NAME = ? " +
                "ORDER BY ORDINAL_POSITION";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, databaseName);
            ps.setString(2, tableName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    headers.add(rs.getString("COLUMN_NAME"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving table headers: " + e.getMessage());
            e.printStackTrace();
        }

        return headers.toArray(new String[0]);
    }

    /**
     * Gets tabla data using reflection
     * @param tableName
     * @param databaseName
     * @return
     */
    public static Object[][] getTableData(String tableName, String databaseName) {
        List<Object[]> rows = new ArrayList<>();
        String query = "SELECT * FROM " + databaseName + "." + tableName;

        try (Connection con = ConnectionFactory.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                rows.add(row);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving table data: " + e.getMessage());
            e.printStackTrace();
        }

        return rows.toArray(new Object[0][]);
    }
}