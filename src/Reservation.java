
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class Reservation {
    private static final AtomicInteger ID_GEN = new AtomicInteger(5000);

    private final int reservationId;
    private final Customer customer;
    private final Room room;
    private final LocalDate checkIn;    // inclusive
    private final LocalDate checkOut;   // exclusive
    private final double totalPrice;

    public Reservation(Customer customer, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("checkOut must be after checkIn");
        }
        this.reservationId = ID_GEN.getAndIncrement();
        this.customer = customer;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = calculateTotalPrice();
    }

    public int getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    private double calculateTotalPrice() {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return nights * room.getPricePerNight();
    }

    // check overlap between this reservation and provided date range (checkInInclusive, checkOutExclusive)
    public boolean overlaps(LocalDate otherCheckIn, LocalDate otherCheckOut) {
        return !(checkOut.compareTo(otherCheckIn) <= 0 || checkIn.compareTo(otherCheckOut) >= 0);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", customer=" + customer.getName() +
                ", room=" + room.getRoomId() +
                ", type=" + room.getRoomType() +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", totalPrice=" + totalPrice +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Reservation that = (Reservation) o;
        return reservationId == that.reservationId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(reservationId);
    }
}

