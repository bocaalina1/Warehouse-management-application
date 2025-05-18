package BusinessLogic;

import DataAccess.ClientDAO;
import Model.Client;

import java.util.List;

/**
 * Bussiness Logic Layer class for Bill Operations
 * This class serves as an intermediary between the presentation layer
 * and the data acces layer for client - related operations.
 */
public class ClientBLL {

    private ClientDAO clientDAO;

    /**
     * Constructs a new ClientBll with the specified ClientDAO
     * @param clientDAO
     */
    public ClientBLL(ClientDAO clientDAO) {

        this.clientDAO = clientDAO;
    }

    /**
     * Deletes a client by id
     * @param id
     * @return
     */
    public boolean deleteClient(int id) {
       return clientDAO.delete(id);
    }

    /**
     * Adds a new client
     * @param client the client to pe added
     */
    public void addNewClient(Client client) {
       clientDAO.insert(client);
    }

    /**
     * updates a client
     * @param client the modified client
     */
  public void updateClient(Client client) {
        clientDAO.update(client);
  }

    /**
     * Retrieves all clients from DB
     * @return
     */
  public List<Client> getAllClients() {
        return clientDAO.findAll();
  }
}
