package org.example.Connection;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectionFactory {
    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DBURL = "jdbc:mysql://localhost:3306/assigment";
    private static final String USER = "root2";
    private static final String PASS = "changeme";

    private static ConnectionFactory singleInstance = new ConnectionFactory();
    private ConnectionFactory() {
        try{
            Class.forName(DRIVER);
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
    }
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
    public static Connection getConnection(){
        return singleInstance.createConnection();
    }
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
    public static void close(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while closing the database.", e);
            }
        }
    }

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
