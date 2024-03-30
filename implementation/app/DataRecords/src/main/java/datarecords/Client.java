package datarecords;

import java.time.LocalDate;

public class Client {
    public Integer id;
    public final String firstname;
    public final String lastname;
    public final LocalDate birthdate;

    public Client(String firstname, String lastname, LocalDate birthdate) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthdate = birthdate;
    }

    public Client(Integer id, String firstname, String lastname, LocalDate birthdate) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthdate = birthdate;
    }
}
