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
    TicketService ticketService;
    FlightPriceService flightPriceService;
    ExtraService extraService;
    Persistence persistence;
    BusinessLogic businessLogic;
    FinanceManager financeManager;
    @Captor
    ArgumentCaptor<DiscountTimed> timedDiscountCaptor;
    @Captor
    ArgumentCaptor<DiscountGlobal> globalDiscountCaptor;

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
        ticketService = mock(TicketService.class);
        flightPriceService = mock(FlightPriceService.class);
        extraService = mock(ExtraService.class);

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, ticketService, flightPriceService, extraService, financeManagerService);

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
        double percentage = 20.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;

        DiscountGlobal firstGlobal = new DiscountGlobal(percentage, from, to, userId);
        DiscountGlobal secondGlobal = new DiscountGlobal(percentage, from, to, 2);
        List<DiscountGlobal> discountsList = new ArrayList<>();
        discountsList.add(firstGlobal);
        discountsList.add(secondGlobal);
        when(financeManagerService.getCurrentGlobalDiscounts()).thenReturn(discountsList);

        //ACT
        List<DiscountGlobal> actual = financeManager.getCurrentGlobalDiscounts();

        //ASSERT
        assertThat(discountsList).containsAll(actual);
    }

    @Test
    public void insertGlobalDiscountTestSucceed() throws NumberToHighException, NegativeNumberException, DateWrongOrderException {
        //ARRANGE
        double percentage = 20.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;

        DiscountGlobal firstGlobal = new DiscountGlobal(percentage, from, to, userId);

        //ACT
        financeManager.insertGlobalDiscount("" + percentage, from, to, userId);

        //ASSERT
        verify(financeManagerService, times(1)).insertGlobalDiscount(globalDiscountCaptor.capture());
        assertThat(globalDiscountCaptor.getValue()).isEqualTo(firstGlobal);
    }

    @Test
    public void insertGlobalDiscountTestNumberToHigh() {
        //ARRANGE
        double percentage = 234.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;

        //ACT
        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertGlobalDiscount("" + percentage, from, to, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NumberToHighException.class);
    }

    @Test
    public void insertGlobalDiscountTestNegativeNumber() {
        //ARRANGE
        double percentage = -2.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;

        //ACT
        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertGlobalDiscount("" + percentage, from, to, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NegativeNumberException.class);
    }

    @Test
    public void insertGlobalDiscountTestNumberFormat() {
        //ARRANGE
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;

        //ACT
        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertGlobalDiscount("B", from, to, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(NumberFormatException.class);
    }

    @Test
    public void insertGlobalDiscountTestDateWrongOrder() {
        //ARRANGE
        double percentage = 2.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 7);
        int userId = 3;

        //ACT
        ThrowableAssert.ThrowingCallable code = () -> {
            financeManager.insertGlobalDiscount("" + percentage, from, to, userId);
        };
        //ASSERT
        assertThatThrownBy(code).isExactlyInstanceOf(DateWrongOrderException.class);
    }

    @Test
    public void deleteSelectedDiscountTest() {
        //ARRANGE
        double percentage = 20.0;
        LocalDate from = LocalDate.of(2024, 8, 8);
        LocalDate to = LocalDate.of(2024, 8, 8);
        int userId = 3;
        DiscountGlobal firstGlobal = new DiscountGlobal(percentage, from, to, userId);

        //ACT
        financeManager.deleteSelectedGlobalDiscount(firstGlobal);
        //ASSERT
        verify(financeManagerService, times(1)).deleteSelectedGlobalDiscount(globalDiscountCaptor.capture());
        assertThat(globalDiscountCaptor.getValue()).isEqualTo(firstGlobal);
    }


    @Test
    void isValidDouble() {
        assertThat(financeManager.isValidDouble("1.0")).isTrue();
        assertThat(financeManager.isValidDouble("?")).isFalse();
    }

    @Test
    void getLatestPPK() {
        when(flightPriceService.getLatestPPK()).thenReturn(List.of(1.0, 2.0, 3.0));
        assertThat(financeManager.getLatestPPK()).containsExactlyInAnyOrderElementsOf(List.of(1.0, 2.0, 3.0));
        verify(flightPriceService).getLatestPPK();
    }

    @Test
    void insertPPK() {
        financeManager.insertPPK(1.0, 1.0, 1);
        verify(flightPriceService).insertPPK(1.0, 1.0, 1);
    }
}
