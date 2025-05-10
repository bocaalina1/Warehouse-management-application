package org.example.Model;

public class Client {
    private String ID;
    private String Name;
    private String Address;
    private String cellPhone;
    private String email;

    public Client(String ID, String name, String address, String cellPhone, String email) {
        this.ID = ID;
        Name = name;
        Address = address;
        this.cellPhone = cellPhone;
        this.email = email;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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
}
