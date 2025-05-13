package org.example.BusinessLogic;

import org.example.DataAccess.ClientDAO;
import org.example.Model.Client;

import java.util.List;

public class ClientBLL {

    private ClientDAO clientDAO;
    public ClientBLL(ClientDAO clientDAO) {

        this.clientDAO = clientDAO;
    }
    public void deleteClient(Client client) {
        clientDAO.delete(client.getID());
    }
    public void addNewClient(Client client) {
       clientDAO.insert(client);
    }
    private ClientDAO findClientById(Client client)
    {
        //nu rezolvi mare chestii daca faci asa
        return null;
    }
  public void updateClient(Client client) {
        clientDAO.update(client);
  }
  public List<Client> getAllClients() {
        return clientDAO.findAll();
  }
}
