import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import Airline.Airline;
import Airplane.Airplane;

import static org.junit.jupiter.api.Assertions.*;

public class AirlineTests {
    //Airline Constructor name check
    private static class TestAirline extends Airline {
        public TestAirline(String name) {
            super(name);
        }
    }

    @Test
    public void testConstructorThrowsExceptionWhenNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirline(null);
        });
    }

    @Test
    public void testConstructorThrowsExceptionWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirline("");
        });
    }



    //Airplane Constructor

    private static class TestAirplane extends Airplane {
        public TestAirplane(String model, int rows, int seatsPerRow) {
            super(model, rows, seatsPerRow);
        }
        public String getSeatLayout(){ return "";}
    }

    @Test
    public void testConstructorThrowsExceptionWhenModelIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane(null, 10, 4);
        });
    }

    @Test
    public void testConstructorThrowsExceptionWhenModelIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane(" ", 10, 4);
        });
    }

    @Test
    public void testConstructorThrowsExceptionWhenRowsIsZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane("ModelX", 0, 4);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane("ModelX", -1, 4);
        });
    }

    @Test
    public void testConstructorThrowsExceptionWhenSeatsPerRowIsZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane("ModelX", 10, 0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new TestAirplane("ModelX", 10, -1);
        });

    }
    //PrepSeats, Airplane
    @Test
    public void testPrepSeatsThrowsExceptionWhenRowsLessThanEqualToZero() {
        // Create an instance of TestAirplane
        TestAirplane airplane = new TestAirplane("ModelX", 5, 10);

        // Test if prepSeats throws an exception when rows is 0 or negative
        assertThrows(IllegalArgumentException.class, () -> {
            airplane.prepSeats(0, 10);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            airplane.prepSeats(-1, 10);
        });
    }

    @Test
    public void testPrepSeatsThrowsExceptionWhenSeatsPerRowLessThanEqualToZero() {
        // Create an instance of TestAirplane
        TestAirplane airplane = new TestAirplane("ModelX", 5, 10);

        // Test if prepSeats throws an exception when seatsPerRow is 0 or negative
        assertThrows(IllegalArgumentException.class, () -> {
            airplane.prepSeats(5, 0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            airplane.prepSeats(5, -1);
        });
    }


    //bookSeat, Airplane
    @Nested
    class AirplaneTest {
        private Airplane airplane;

        @BeforeEach
        public void setUp() {
            // Initialize a TestAirplane instance for testing
            airplane = new TestAirplane("ModelX", 28, 6); // Assume this class has a 28-row layout with 6 seats per row
            airplane.prepSeats(28, 6); // Populate seats for the airplane
        }

        @Test
        public void testBookSeatFirstClass() {
            String bookedSeat = airplane.bookSeat("first-class");
            assertNotNull(bookedSeat, "A seat should be booked in first class");
            assertTrue(bookedSeat.startsWith("Row: 1"), "The booked seat should be in the first class range");
        }

        @Test
        public void testBookSeatBusinessClass() {
            String bookedSeat = airplane.bookSeat("business");
            assertNotNull(bookedSeat, "A seat should be booked in business class");
            assertTrue(bookedSeat.startsWith("Row: 5"), "The booked seat should be in the business class range");
        }

        @Test
        public void testBookSeatEconomyClass() {
            String bookedSeat = airplane.bookSeat("economy");
            assertNotNull(bookedSeat, "A seat should be booked in economy class");
            assertTrue(bookedSeat.startsWith("Row: 11"), "The booked seat should be in the economy class range");
        }

        @Test
        public void testBookSeatNoAvailableSeats() {
            // Book all available seats
            for (int i = 0; i < 168; i++) {
                airplane.bookSeat("economy"); // Assume booking in any class until seats are exhausted
            }

            // Attempt to book a seat when none are available
            String bookedSeat = airplane.bookSeat("economy");
            assertNull(bookedSeat, "The method should return null when no seats are available");
        }

        @Test
        public void testBookSeatWithNullInput() {
            assertThrows(IllegalArgumentException.class, () -> {
                airplane.bookSeat(null);
            });
        }

        @Test
        public void testBookSeatWithBlankInput() {
            assertThrows(IllegalArgumentException.class, () -> {
                airplane.bookSeat(" ");
            });
        }
    }


   




}
