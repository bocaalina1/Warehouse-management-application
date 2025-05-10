package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;

import java.lang.reflect.ParameterizedType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AbstractDA0<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDA0.class.getName());
    private final Class<T> clazz;

    @SuppressWarnings("unchecked")
    public AbstractDA0() {
        this.clazz = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];

    }
    private String createSelectQuery(String field) {
        StringBuilder query = new StringBuilder();
        query.append("SELECT ");
        query.append(" * ");
        query.append("FROM ");
        query.append(clazz.getSimpleName());
        query.append(" WHERE "+field +" =?");
        return query.toString();
    }
    public T findById(int id) {
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet rs = null;
        String selectQuery = createSelectQuery("id");
        try{
            conn = ConnectionFactory.getConnection();
            statement = conn.prepareStatement(selectQuery);
            statement.setInt(1, id);
            rs = statement.executeQuery();

            return createObjects(rs).get(0);

        }catch (SQLException ex) {
            LOGGER.log(Level.WARNING, clazz.getName() + "DAO: findById", ex.getMessage());
        }
        finally
        {
            ConnectionFactory.close(rs);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(conn);
        }
        return null;
    }

    }

