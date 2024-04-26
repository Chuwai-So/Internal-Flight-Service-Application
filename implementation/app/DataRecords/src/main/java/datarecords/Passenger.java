package datarecords;

import java.time.LocalDate;
import java.util.Date;

public class Passenger {

    public Integer id;
    public final String firstname;
    public final String lastname;
    public final Date birthdate;

    public final String passportnum;


    public String passportNum;

    public Passenger(Integer id, String firstname, String lastname, Date birthdate, String passportnum) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthdate = birthdate;
        this.passportnum = passportnum;
    }

    public Passenger(String firstname, String lastname, Date birthdate, String passportnum) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthdate = birthdate;
        this.passportnum = passportnum;
    }
}
