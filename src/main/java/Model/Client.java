package Model;

/**
 * The model class for the Client
 */
public class Client {
    private int idClient;
    private String name;
    private String address;
    private String cellPhone;
    private String email;

    /**
     * constructor with 0 params
     */
    public Client() {}

    /**
     * constructor with params
     * @param ID
     * @param name
     * @param address
     * @param cellPhone
     * @param email
     */
    public Client(int ID, String name, String address, String cellPhone, String email) {
        this.idClient = ID;
        this.name = name;
        this.address = address;
        this.cellPhone = cellPhone;
        this.email = email;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    @Override
    public String toString() {
        return "id=" + idClient +
                ", Name='" + name + '\'' +
                ", Address='" + address + '\'' +
                ", cellPhone='" + cellPhone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
