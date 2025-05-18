package BusinessLogic;

import DataAccess.ProductDAO;
import Model.Product;

import java.util.List;

/**
 * Business Logic Layer class for Product Operations
 * This class serves as an intermediary between the presentation layer
 * and the data access layer for Product related operations.
 */
public class ProductBLL {
    private ProductDAO productDAO;

    /**
     * Constructs a new ProductBLL with the specified productDAO
     * @param productDAO
     */
    public ProductBLL(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    /**
     * Adds a new product
     * @param product
     */
    public void addProduct(Product product) {
        productDAO.insert(product);
    }

    /**
     * Updates a product
     * @param product
     */
    public void updateProduct(Product product) {
        productDAO.update(product);
    }

    /**
     * Deletes a product with the specified id
     * @param id
     * @return
     */
    public boolean deleteProduct(int id) {
        return productDAO.delete(id);
    }

    /**
     * Retrieves all product form db
     * @return
     */
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }
}
