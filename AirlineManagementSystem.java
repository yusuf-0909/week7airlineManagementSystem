import java.util.Date;
import java.sql.Time;

class AirlineManagementSystem {
    enum FlightStatus {
        ACTIVE, SCHEDULED, DELAYED, DEPARTED, LANDED, IN_AIR, ARRIVED, CANCELLED, DIVERTED, UNKNOWN
    }
    enum PaymentStatus {
        UNPAID, PENDING, COMPLETED, DECLINED, CANCELLED, REFUNDED
    }
    enum ReservationStatus {
        REQUESTED, PENDING, CONFIRMED, CHECKED_IN, CANCELLED
    }
    enum SeatClass {
        ECONOMY, BUSINESS, FIRST_CLASS
    }
    enum SeatType {
        REGULAR, ACCESSIBLE, EMERGENCY_EXIT
    }
    enum AccountStatus {
        ACTIVE, CLOSED, BLOCKED
    }

    public class Address {
        String streetAddress;
        String city;
        String state;
        String zipCode;
        String country;

        public Address(String streetAddress, String city, String state, String zipCode, String country) {
            this.streetAddress = streetAddress;
            this.city = city;
            this.state = state;
            this.zipCode = zipCode;
            this.country = country;
        }
    }

    public class Account {
        String id;
        String password;
        AccountStatus status;

        public boolean resetPassword() {
            System.out.println("Password reset successful");
            return true;
        }
    }

    public abstract class Person {
        String name;
        Address address;
        String email;
        String phone;
        Account account;
    }

    public class Customer extends Person {
        String frequentFlyerNumber;
        Itinerary itinerary;

        public Itinerary getItinerary() {
            return itinerary;
        }

        public void setItinerary(Itinerary itinerary) {
            this.itinerary = itinerary;
        }
    }

    public static class Passenger {
        String name;
        String passportNumber;
        Date dateOfBirth;

        public Passenger(String name, String passportNumber) {
            this.name = name;
            this.passportNumber = passportNumber;
        }

        public String getPassportNumber() {
            return passportNumber;
        }
    }

    public class Airport {
        String name;
        Address address;
        String code;

        Flight flight;

        public Flight getFlight() {
            return flight;
        }

        public void setFlight(Flight flight) {
            this.flight = flight;
        }
    }

    public class Aircraft {
        String name;
        String model;
        int manufacturingYear;

        Seat seat;

        public Seat getSeat() {
            return seat;
        }

        public void setSeat(Seat seat) {
            this.seat = seat;
        }
    }

    public class Seat {
        String seatNumber;
        SeatType type;
        SeatClass seatClass;

        public Seat(String seatNumber, SeatType type, SeatClass seatClass) {
            this.seatNumber = seatNumber;
            this.type = type;
            this.seatClass = seatClass;
        }
    }

    public class FlightSeat extends Seat {
        double fare;

        public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass, double fare) {
            super(seatNumber, type, seatClass);
            this.fare = fare;
        }

        public double getFare() {
            return fare;
        }
    }

    public class WeeklySchedule {
        int dayOfWeek;
        Time departureTime;
    }

    public class CustomSchedule {
        Date customDate;
        Time departureTime;
    }

    public class Flight {
        String flightNumber;
        Airport departure;
        Airport arrival;
        int durationInMinutes;

        WeeklySchedule weeklySchedule;
        CustomSchedule customSchedule;

        FlightInstance flightInstance;
    }

    public class FlightInstance {
        Date departureTime;
        String gate;
        FlightStatus status;
        Aircraft aircraft;

        public boolean cancel() {
            status = FlightStatus.CANCELLED;
            System.out.println("Flight cancelled");
            return true;
        }

        public void updateStatus(FlightStatus status) {
            this.status = status;
        }
    }

    public class FlightReservation {
        String reservationNumber;
        FlightInstance flight;

        Passenger passenger;
        FlightSeat seat;

        Date creationDate;
        ReservationStatus status;

        public FlightReservation fetchReservationDetails(String reservationNumber) {
            System.out.println("Fetching reservation: " + reservationNumber);
            return null;
        }

        public Passenger getPassenger() {
            return passenger;
        }
    }

    public class Itinerary {
        String customerId;
        Airport startingAirport;
        Airport finalAirport;
        Date creationDate;

        FlightReservation reservation;

        public FlightReservation getReservation() {
            return reservation;
        }

        public boolean makeReservation() {
            System.out.println("Reservation created");
            return true;
        }

        public boolean makePayment() {
            System.out.println("Payment completed");
            return true;
        }
    }

    public void main(String[] args) {
        Passenger passenger = new Passenger("John Doe", "12345");
        FlightSeat seat = new FlightSeat("1A", SeatType.REGULAR, SeatClass.ECONOMY,150);

        System.out.println("Passenger: " + passenger.name);
        System.out.println("Seat Fare: " + seat.getFare());

        FlightInstance flight = new FlightInstance();
        flight.updateStatus(FlightStatus.SCHEDULED);

        System.out.println("Flight Status: " + flight.status);
    }
}
