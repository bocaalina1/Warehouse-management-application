package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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

        if(field.equals("id"))
        {
            field = getPrimaryKeyFieldName();
        }

        query.append(" WHERE "+field +" =?");
        return query.toString();
    }

    private String createInsertQuery() {
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO ");
        query.append(clazz.getSimpleName());
        query.append("(");
        Field[] fields = clazz.getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            query.append(fields[i].getName());
            if (i < fields.length - 1) {
                query.append(",");
            }
        }
        query.append(") ");
        query.append("VALUES (");
        for (int i = 0; i < fields.length; i++) {
            query.append("?");
            if (i < fields.length - 1) {
                query.append(",");
            }
        }
        query.append(") ");
        return query.toString();
    }

    private String getPrimaryKeyFieldName() {
        if(clazz.getSimpleName().equals("Client")) {
            return "idClient";
        } else if(clazz.getSimpleName().equals("Product")) {
            return "idProduct";
        } else if(clazz.getSimpleName().equals("OrderTable")) {
            return "idO";
        } else {
            return "id";
        }
    }

    private String createUpdateQuery() {
        StringBuilder query = new StringBuilder();
        query.append("UPDATE ");
        query.append(clazz.getSimpleName());
        query.append(" SET ");

        Field[] fields = clazz.getDeclaredFields();
        boolean first = true;
        String primaryKeyFieldName = getPrimaryKeyFieldName();

        for (Field field : fields) {
            field.setAccessible(true);
            String fieldName = field.getName();

            if (fieldName.equals(primaryKeyFieldName)) {
                continue;
            }

            if (!first) {
                query.append(", ");
            }
            query.append(fieldName).append(" = ?");
            first = false;
        }

        query.append(" WHERE ").append(primaryKeyFieldName).append(" = ?");
        return query.toString();
    }
    private String createDeleteQuery() {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM ");
        query.append(clazz.getSimpleName());
        query.append(" WHERE ").append(getPrimaryKeyFieldName()).append(" = ?");

        return query.toString();
    }

    public List<T> findAll()
    {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String selectQuery = "SELECT * FROM " + clazz.getSimpleName();
        try{
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(selectQuery);
            rs = ps.executeQuery();
            return createObjects(rs);
        }catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "FIND ALL ERROR", ex);
        }
        finally{
            ConnectionFactory.close(rs);
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
        return null;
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

            List<T> results = createObjects(rs);
            if (results != null && !results.isEmpty()) {
                return results.get(0);
            }
            return null;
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

    private List<T> createObjects(ResultSet resultSet)
    {
        List<T> list = new ArrayList<T>();
        Constructor[] constructors = clazz.getDeclaredConstructors();
        Constructor cstr = null;
        for(int i=0;i<constructors.length;i++)
        {
            cstr = constructors[i];
            if(cstr.getParameterTypes().length==0)
                break;
        }
        try{
            while(resultSet.next())
            {
                cstr.setAccessible(true);
                T object = (T) cstr.newInstance();
                for(Field field : clazz.getDeclaredFields())
                {
                    String fieldName = field.getName();
                    Object value = resultSet.getObject(fieldName);
                    PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, clazz);
                    Method method = propertyDescriptor.getWriteMethod();
                    method.invoke(object, value);
                }
                list.add(object);
            }
        }catch(InstantiationException | IntrospectionException e)
        {
            e.printStackTrace();
        }catch (IllegalAccessException e)
        {
            e.printStackTrace();
        }
        catch (SecurityException e)
        {
            e.printStackTrace();
        }
        catch (InvocationTargetException e)
        {
            e.printStackTrace();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        return list;
    }

    public T insert(T t){
        Connection con = null;
        PreparedStatement ps = null;

        try{
            String insertQuery = createInsertQuery();
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(insertQuery);
            Field[] fields = clazz.getDeclaredFields();
            for(int i=0;i<fields.length;i++)
            {
                fields[i].setAccessible(true);
                ps.setObject(i+1, fields[i].get(t));
            }
            ps.executeUpdate();
            return t;
        }catch (IllegalAccessException e)
        {
            e.printStackTrace();
        }catch (SecurityException e)
        {
            e.printStackTrace();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        finally
        {
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
        return null;
    }

    public T update(T t) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            String updateQuery = createUpdateQuery();
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(updateQuery);

            Field[] fields = clazz.getDeclaredFields();
            String primaryKeyFieldName = getPrimaryKeyFieldName();
            Object primaryKeyValue = null;
            int paramIndex = 1;

            // Set all non-PK fields
            for (Field f : fields) {
                f.setAccessible(true);
                if (!f.getName().equals(primaryKeyFieldName)) {
                    ps.setObject(paramIndex++, f.get(t));
                } else {
                    primaryKeyValue = f.get(t);
                }
            }

            // Set PK as last parameter
            if (primaryKeyValue != null) {
                ps.setObject(paramIndex, primaryKeyValue);
                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0 ? t : null;
            } else {
                throw new SQLException("Primary key field '" + primaryKeyFieldName + "' not found or value is null");
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Update failed for " + clazz.getSimpleName(), e);
            return null;
        } finally {
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
    }
    public boolean delete(int id)
    {
        Connection con = null;
        PreparedStatement ps = null;
        String deleteQuery = createDeleteQuery();
        try{
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(deleteQuery);
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch(SQLException e){
            LOGGER.log(Level.SEVERE, "Error deleting " + clazz.getSimpleName() + " with id: " + id, e);
            e.printStackTrace();
            return false;
        }
        finally
        {
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
        return true;
    }
}