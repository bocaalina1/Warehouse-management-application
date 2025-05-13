package org.example.BusinessLogic;

import org.example.DataAccess.ProductDAO;
import org.example.Model.Product;

import java.util.List;

public class ProductBLL {
    private ProductDAO productDAO;
    public ProductBLL(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }
    public void addProduct(Product product) {
        productDAO.insert(product);
    }
    public void updateProduct(Product product) {
        productDAO.update(product);
    }
    public void deleteProduct(Product product) {
        productDAO.delete(product.getProductID());
    }
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }
}
