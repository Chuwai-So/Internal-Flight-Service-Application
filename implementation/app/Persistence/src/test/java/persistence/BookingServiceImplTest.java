package persistence;

import datarecords.Booking;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BookingServiceImplTest {

    private static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getAllBookingsTest() {

        List<Booking> bookings = persistence.getBookingService().getAll();
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(bookings.size()).isEqualTo(12);
        softly.assertThat(bookings.getFirst().getId()).isEqualTo(1);
        softly.assertThat(bookings.getFirst().getEmployeeId()).isEqualTo(1);
        softly.assertAll();
    }

    @ParameterizedTest
    @CsvSource({
            "2024-01-01T00:00:00.000000000+02:00[Europe/Berlin], 2025-01-01T00:00:00.000000000+02:00[Europe/Berlin], 12, 1,2024-05-05T02:00+02:00[Europe/Berlin]",
            "2024-05-06T00:00:00.000000000+02:00[Europe/Berlin], 2025-01-01T00:00:00.000000000+02:00[Europe/Berlin], 2, 8, 2024-05-19T02:00+02:00[Europe/Berlin] "
    })
    void getBookingsInTimeframeTest(String start, String end, String count, String id, String created) {

        ZonedDateTime first = convertStringToZonedDateTime(start);
        ZonedDateTime second = convertStringToZonedDateTime(end);

        List<Booking> bookings = persistence.getBookingService().getAllInTimeframe(first, second);
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(bookings.size()).isEqualTo(Integer.parseInt(count));
        softly.assertThat(bookings.getFirst().getId()).isEqualTo(Integer.parseInt(id));
        softly.assertThat(bookings.getFirst().getCreated()).isEqualTo(convertStringToZonedDateTime(created));
        softly.assertThat(bookings.getFirst().getEmployeeId()).isEqualTo(1);
        softly.assertAll();
    }

    @ParameterizedTest
    @CsvSource({
            "2030-01-01T00:00:00.000000000+02:00[Europe/Berlin], 2040-01-01T00:00:00.000000000+02:00[Europe/Berlin]"
    })
    void getBookingsInTimeframeExceptionTest(String start, String end) {

        ZonedDateTime first = convertStringToZonedDateTime(start);
        ZonedDateTime second = convertStringToZonedDateTime(end);

        List<Booking> bookings = persistence.getBookingService().getAllInTimeframe(first, second);

        assertThat(bookings.size()).isEqualTo(0);
    }

    public ZonedDateTime convertStringToZonedDateTime(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("Source string is null or empty");
        }
        try {
            ZonedDateTime date = ZonedDateTime.parse(s);

            if (date.getZone().equals(ZoneId.systemDefault())) {
                return date;
            } else {
                return date.withZoneSameInstant(ZoneId.systemDefault());
            }

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Failed to convert String to ZonedDateTime", e);
        }
    }
}

