package Model;

/**
 * Model class for Products
 */
public class Product {
    private int idProduct;
    private String productName;
    private float productPrice;
    private int cuantity;

    /**
     * constructor with no params
     */
    public Product() {}

    /**
     * constructor with params
     * @param productID
     * @param productName
     * @param productPrice
     * @param cuantity
     */
    public Product(int productID, String productName, float productPrice, int cuantity) {
        this.idProduct = productID;
        this.productName = productName;
        this.productPrice = productPrice;
        this.cuantity = cuantity;
    }

    public int getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(int idProduct) {
        this.idProduct = idProduct;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public int getCuantity() {
        return cuantity;
    }

    public void setCuantity(int cuantity) {
        this.cuantity = cuantity;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "id=" + idProduct +
                ", Name='" + productName + '\'' +
                ", Price=" + productPrice +
                ", cuantity=" + cuantity +
                '}';
    }
}
