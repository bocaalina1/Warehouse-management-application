package DataAccess;

import Connection.ConnectionFactory;

import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.IntStream;

/**
 * Abstract Data Access Object class that provides generic CRUD operations
 * for db entities using reflection
 * <p>
 * This class implements generic database operations that can be used by specific
 * DAO implementations through inheritance. It uses Java reflection to dynamically
 * create SQL queries and map database results to Java objects.
 *
 * </p>
 * @param <T> the type of entity this DAO handles
 */
public class AbstractDA0<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDA0.class.getName());
    private final Class<T> clazz;

    /**
     * Default constructor that uses reflection to determine the parametrized type T.
     * This allows the class to work with the specific entity type provided by superclass
     */
    @SuppressWarnings("unchecked")
    public AbstractDA0() {
        this.clazz = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Creates a SELECT SQL query for fiding an entity by the specified field.
     * @param field The field name to search by (use "id" for primary key)
     * @return A SQL SELECT query string
     */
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

    /**
     * Creates an INSERT SQL Query for the entity type
     * @return A SQL INSERT query string
     */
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

    /**
     * Determines the primary key field name based on the entity type
     * @return
     */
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

    /**
     * Creates an UPDATE SQL query fot the entity type.
     * @return
     */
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

    /**
     * Creates a Delete SQL query
     * @return
     */
    private String createDeleteQuery() {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM ");
        query.append(clazz.getSimpleName());
        query.append(" WHERE ").append(getPrimaryKeyFieldName()).append(" = ?");

        return query.toString();
    }

    /**
     * Retrriev all entities of type T from the database.
     * @return
     */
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

    /**
     * Finds an entity by its primary key ID
     * @param id
     * @return
     */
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

    /**
     * Creates a list of object of type T from a ResultSet using reflection
     * @param resultSet The ResultSet containing the database query results
     * @return
     */
    private List<T> createObjects(ResultSet resultSet)
    {
        List<T> list = new ArrayList<T>();
        Constructor<?> cstr = Arrays.stream(clazz.getDeclaredConstructors())
                .filter(constructor -> constructor.getParameterTypes().length == 0)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No default constructor found for " + clazz.getName()));
        try{
            while(resultSet.next())
            {
                cstr.setAccessible(true);
                T object = (T) cstr.newInstance();
                Arrays.stream(clazz.getDeclaredFields())
                        .forEach(field ->
                                {
                                try {
                                    String fieldName = field.getName();
                                    Object value = resultSet.getObject(fieldName);
                                    PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, clazz);
                                    Method method = propertyDescriptor.getWriteMethod();
                                    method.invoke(object, value);
                                }catch (Exception ex) {
                                    throw new RuntimeException("Erro settinf field valeu", ex);
                                }
                });

                list.add(object);
            }
        }catch(InstantiationException e)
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

    /**
     * Inserts a new entity into the db
     * @param t the entity to insert
     * @return
     */
    public T insert(T t){
        Connection con = null;
        PreparedStatement ps = null;

        try{
            String insertQuery = createInsertQuery();
            con = ConnectionFactory.getConnection();
            ps = con.prepareStatement(insertQuery);
            Field[] fields = clazz.getDeclaredFields();
            PreparedStatement finalPs = ps;
            IntStream.range(0, fields.length)
                            .forEach(i->
                            {
                                try{
                                    fields[i].setAccessible(true);
                                    finalPs.setObject(i+1, fields[i].get(t));
                                }catch (IllegalAccessException | SQLException e)
                                {
                                    throw new RuntimeException("Error setting field valeu", e);
                                }
                            });
            ps.executeUpdate();
            return t;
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

    /**
     * Updates an existing entity in the db
     * @param t
     * @return
     */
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

            for (Field f : fields) {
                f.setAccessible(true);
                if (!f.getName().equals(primaryKeyFieldName)) {
                    ps.setObject(paramIndex++, f.get(t));
                } else {
                    primaryKeyValue = f.get(t);
                }
            }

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

    /**
     * Deletes an entity by id
     * @param id
     * @return
     */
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

    /**
     * Gets the table header
     * @return colomn name as a String[]
     */
    public String[] getHeaders()
    {
        return Arrays.stream(clazz.getDeclaredFields())
                .map(Field::getName)
                .toArray(String[]::new);
    }

    /**
     * Gets the table data
     * @return
     */
    public Object[][] getTableData(List<T> objects)
    {
        if(objects == null || objects.size() == 0)
            return new Object[0][];

        Field[] fields = clazz.getDeclaredFields();
        Object[][] data = new Object[objects.size()][fields.length];
        for(int i = 0; i < objects.size(); i++)
        {
            T object = objects.get(i);
            for(int j = 0; j < fields.length; j++)
            {
                fields[j].setAccessible(true);
                try{
                    data[i][j] = fields[j].get(object);
                }catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }

        }
        return data;
    }
}