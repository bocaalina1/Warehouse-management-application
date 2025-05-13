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
    private String createUpdateQuery() {
        StringBuilder query = new StringBuilder();
        query.append("UPDATE ");
        query.append(clazz.getSimpleName());
        query.append(" SET ");
        Field[] fields = clazz.getDeclaredFields();
        boolean first = true;

        for(Field f : fields) {
            if(f.getName().equalsIgnoreCase("id")) continue;
            if(!first) query.append(",");
            query.append(f.getName()).append("=?");
            first = false;
        }

        query.append(" WHERE id = ?");
        //query.append(clazz.getSimpleName());
        //query.append(" = ?");
        return query.toString();
    }
    private String createDeleteQuery() {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM ");
        query.append(clazz.getSimpleName());
        query.append(" WHERE id = ?");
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
    public T update(T t){
    Connection con = null;
    PreparedStatement ps = null;
    try
    {
        String updateQuery = createUpdateQuery();
        con = ConnectionFactory.getConnection();
        ps = con.prepareStatement(updateQuery);
        Field[] fields = clazz.getDeclaredFields();
        int idx = 1;
        Object idValue = null;
        for(int i=0;i<fields.length;i++) {
            fields[i].setAccessible(true);
            Object value = fields[i].get(t);
            if (!fields[i].getName().equalsIgnoreCase("id")) {
                ps.setObject(idx++, value);
            } else {
                idValue = value;
            }
        }
            ps.setObject(idx, idValue);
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
    finally{
        ConnectionFactory.close(ps);
        ConnectionFactory.close(con);
    }
    return null;
    }

    public void delete(int id)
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
            e.printStackTrace();
        }
        finally
        {
            ConnectionFactory.close(ps);
            ConnectionFactory.close(con);
        }
    }
}

