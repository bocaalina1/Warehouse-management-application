package Connection;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *Connection to the DB
 * This class facilitates the connection to the db
 * This class implements the Singleton pattern to provide centralized
 * way to create and manage db conections.
 */
public class ConnectionFactory {
    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DBURL = "jdbc:mysql://localhost:3306/assigment";
    private static final String USER = "root2";
    private static final String PASS = "changeme";

    private static ConnectionFactory singleInstance = new ConnectionFactory();

    /**
     * Private constructor implementing the Singleton patterns
     */
    private ConnectionFactory() {
        try{
            Class.forName(DRIVER);
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    /**
     * Creates a connection to de db
     * @return a valid connection or null
     */
    private Connection createConnection(){
        Connection conn = null;
        try{
            conn = DriverManager.getConnection(DBURL,USER,PASS);
        }catch(SQLException e){
            LOGGER.log(Level.WARNING, "An error occurred while connecting to the database.", e);
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * Gets a connection to db
     * @return a connection obj
     */
    public static Connection getConnection(){
        return singleInstance.createConnection();
    }

    /**
     * Close the provide connection object
     * @param conn the obj to be close
     */
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while closing the database.", e);
                e.printStackTrace();
            }
        }
    }

    /**
     * Close provided statement
     * @param stmt statement to be closed
     */
    public static void close(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while closing the database.", e);
            }
        }
    }

    /**
     * closes the provided result set
     * @param rs
     */
    public static void close(ResultSet rs) {
        if (rs != null) {
            try{
                rs.close();
            }catch(SQLException e){
                LOGGER.log(Level.WARNING, "An error occurred while closing the database.", e);
            }
        }
    }

}
