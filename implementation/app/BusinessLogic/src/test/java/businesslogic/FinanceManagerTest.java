package businesslogic;

import datarecords.DiscountGlobal;
import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;
import org.assertj.core.api.ThrowableAssert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.MockitoAnnotations;
import persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class FinanceManagerTest {
    AircraftService aircraftService;
    AirlineService airlineService;
    AirportService airportService;
    AuthenticationService authenticationService;
    BookingService bookingService;
    ClientService clientService;
    DatabaseProvider databaseProvider;
    EmployeeService employeeService;
    FlightService flightService;
    RouteService routeService;
    FinanceManagerService financeManagerService;
    Persistence persistence;
    BusinessLogic businessLogic;
    FinanceManager financeManager;
    @Captor
    ArgumentCaptor<DiscountTimed> timedDiscountCaptor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        aircraftService = mock(AircraftService.class);
        airlineService = mock(AirlineService.class);
        airportService = mock(AirportService.class);
        authenticationService = mock(AuthenticationService.class);
        bookingService = mock(BookingService.class);
        clientService = mock(ClientService.class);
        databaseProvider = mock(DatabaseProvider.class);
        employeeService = mock(EmployeeService.class);
        flightService = mock(FlightService.class);
        routeService = mock(RouteService.class);
        financeManagerService = mock(FinanceManagerService.class);

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, financeManagerService);

        businessLogic = BusinessLogicFactory.getImplementation(persistence);
        //ARRANGE
        financeManager = businessLogic.getFinanceManager();
    }

    @Test
    public void insertTimedDiscountsTestSuccess() throws NumberToHighException, NegativeNumberException {
        //ACT
        String earlyBirdPercentage = "30";
        String earlyBirdTime = "120";
        String lastMinutePercentage = "20";
        String lastMinuteTime = "20";
        int userId = 3;
        financeManager.insertTimedDiscounts(earlyBirdPercentage, earlyBirdTime, lastMinutePercentage, lastMinuteTime, userId);
        //ASSERT
        verify(financeManagerService, times(2)).insertTimedDiscount(timedDiscountCaptor.capture());
        DiscountTimed earlyBird = new DiscountTimed(Double.valueOf(earlyBirdPercentage), Double.valueOf(earlyBirdTime), DiscountTimedTimeframe.BEFORE, userId);
        DiscountTimed lastMinute = new DiscountTimed(Double.valueOf(lastMinutePercentage), Double.valueOf(lastMinuteTime), DiscountTimedTimeframe.AFTER, userId);
        List<DiscountTimed> captured = timedDiscountCaptor.getAllValues();
        assertThat(captured.get(0)).isEqualTo(earlyBird);
        assertThat(captured.get(1)).isEqualTo(lastMinute);
    }

    @Test
    public void insertTimedDiscountsTestNumberToHigh() {
        String earlyBirdPercentage = "233"; //to high number
        String earlyBirdTime = "120";
        String lastMinutePercentage = "20";
        String lastMinuteTime = "20";
        int userId = 3;

        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertTimedDiscounts(earlyBirdPercentage, earlyBirdTime, lastMinutePercentage, lastMinuteTime, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NumberToHighException.class);
    }

    @Test
    public void insertTimedDiscountsTestNegativeNumber() {
        String earlyBirdPercentage = "-2"; //negative number
        String earlyBirdTime = "120";
        String lastMinutePercentage = "20";
        String lastMinuteTime = "20";
        int userId = 3;

        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertTimedDiscounts(earlyBirdPercentage, earlyBirdTime, lastMinutePercentage, lastMinuteTime, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NegativeNumberException.class);
    }

    @Test
    public void insertTimedDiscountsNumberFormat() {
        String earlyBirdPercentage = "Not a number";
        String earlyBirdTime = "120";
        String lastMinutePercentage = "20";
        String lastMinuteTime = "20";
        int userId = 3;

        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertTimedDiscounts(earlyBirdPercentage, earlyBirdTime, lastMinutePercentage, lastMinuteTime, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NumberFormatException.class);
    }

    @Test
    public void getCurrentTimedDiscountsTest() {
        //ARRANGE
        String earlyBirdPercentage = "30";
        String earlyBirdTime = "120";
        String lastMinutePercentage = "20";
        String lastMinuteTime = "20";
        int userId = 3;

        DiscountTimed earlyBird = new DiscountTimed(Double.valueOf(earlyBirdPercentage), Double.valueOf(earlyBirdTime), DiscountTimedTimeframe.BEFORE, userId);
        DiscountTimed lastMinute = new DiscountTimed(Double.valueOf(lastMinutePercentage), Double.valueOf(lastMinuteTime), DiscountTimedTimeframe.AFTER, userId);
        List<DiscountTimed> discountsList = new ArrayList<>();
        discountsList.add(earlyBird);
        discountsList.add(lastMinute);
        when(financeManagerService.getCurrentTimedDiscounts()).thenReturn(discountsList);

        //ACT
        List<DiscountTimed> actual = financeManager.getCurrentTimedDiscounts();

        //ASSERT
        assertThat(discountsList).containsAll(actual);
    }
    //still have to do!
    @Test
    public void getCurrentGlobalDiscountsTest() {
        //ARRANGE
        int id = 1;
        double percentage1 = 20.0;
        LocalDate date =
        int userId = 3;

        DiscountGlobal firstGlobal = new DiscountGlobal();
        DiscountGlobal firstGlobal = new DiscountGlobal();
        List<DiscountTimed> discountsList = new ArrayList<>();
        discountsList.add(earlyBird);
        discountsList.add(lastMinute);
        when(financeManagerService.getCurrentTimedDiscounts()).thenReturn(discountsList);

        //ACT
        List<DiscountTimed> actual = financeManager.getCurrentTimedDiscounts();

        //ASSERT
        assertThat(discountsList).containsAll(actual);
    }
}
