package org.example.Model;

public class Product {
    private int productID;
    private String productName;
    private int productPrice;
    private int cuantity;

    public Product(int productID, String productName, int productPrice, int cuantity) {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
        this.cuantity = cuantity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getProductPrice() {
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
}
