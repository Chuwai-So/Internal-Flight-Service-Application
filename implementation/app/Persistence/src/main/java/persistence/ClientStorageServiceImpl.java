package persistence;

import datarecords.Client;

import javax.sql.DataSource;
import java.util.List;

/**
 * This class knows everything about storing and retrieving customers from
 * the database. At the moment only returns dummy object with an id that is set.
 * Normally it will connect to a database and do all the handling.
 *
 * @author Informatics Fontys Venlo
 */
class ClientStorageServiceImpl implements ClientStorageService {

    @Override
    public Client add(Client client) {
        DataSource db = DBProvider.getDataSource("aisdb");

        // TODO
        return client;
    }

    @Override
    public List<Client> getAll() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
