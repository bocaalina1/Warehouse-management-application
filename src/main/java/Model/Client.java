package Model;

/**
 * The model class for the Client
 */
public class Client {
    private int idClient;
    private String Name;
    private String Address;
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
        Name = name;
        Address = address;
        this.cellPhone = cellPhone;
        this.email = email;
    }
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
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
                ", Name='" + Name + '\'' +
                ", Address='" + Address + '\'' +
                ", cellPhone='" + cellPhone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
