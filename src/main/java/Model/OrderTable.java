package Model;

/**
 * the model class for order
 */
public class OrderTable {
    private int idO;
    private int idClient;
    private int idProdus;
    private int cuantity;

    /**
     * constructor with no params
     */
    public OrderTable() {}

    /**
     * constructor with params
     * @param idO
     * @param idClient
     * @param idProd
     * @param cuantity
     */
    public OrderTable(int idO, int idClient, int idProd, int cuantity) {
        this.idO = idO;
        this.idClient = idClient;
        this.idProdus = idProd;
        this.cuantity = cuantity;
    }
    public int getIdO() {
        return idO;
    }

    public void setIdO(int idO) {
        this.idO = idO;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public int getIdProdus() {
        return idProdus;
    }

    public void setIdProdus(int idProdus) {
        this.idProdus = idProdus;
    }

    public int getCuantity() {
        return cuantity;
    }

    public void setCuantity(int cuantity) {
        this.cuantity = cuantity;
    }

    @Override
    public String toString() {
        return "OrderTable{" +
                "idO=" + idO +
                ", idClient=" + idClient +
                ", idProdus=" + idProdus +
                ", cuantity=" + cuantity +
                '}';
    }
}
