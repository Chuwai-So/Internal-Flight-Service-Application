package datarecords;

public class Passenger {

    public Client client;

    public String passport_num;

    public Passenger(Client client, String passport_num) {
        this.client = client;
        this.passport_num = passport_num;
    }
}
