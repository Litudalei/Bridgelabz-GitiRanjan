
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Handles booking and reservation logic.
 */
public class ReservationService {
    private final Hotel hotel;
    private final List<Reservation> reservations = new ArrayList<>();

    public ReservationService(Hotel hotel) {
        this.hotel = hotel;
    }

    /**
     * Returns available rooms between checkIn (inclusive) and checkOut (exclusive).
     */
    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        // rooms that have no reservation overlapping with requested range
        List<Integer> bookedRoomIds = reservations.stream()
                .filter(r -> r.overlaps(checkIn, checkOut))
                .map(r -> r.getRoom().getRoomId())
                .distinct()
                .collect(Collectors.toList());

        return hotel.getAllRooms().stream()
                .filter(r -> !bookedRoomIds.contains(r.getRoomId()))
                .collect(Collectors.toList());
    }

    /**
     * Books the given room if available; returns the created Reservation
     */
    public Reservation bookRoom(Customer customer, int roomId, LocalDate checkIn, LocalDate checkOut) throws RoomNotAvailableException {
        Optional<Room> roomOpt = hotel.findRoomById(roomId);
        if (!roomOpt.isPresent()) {
            throw new RoomNotAvailableException("Room with id " + roomId + " does not exist");
        }
        Room room = roomOpt.get();

        boolean occupied = reservations.stream()
                .filter(r -> r.getRoom().equals(room))
                .anyMatch(r -> r.overlaps(checkIn, checkOut));

        if (occupied) {
            throw new RoomNotAvailableException("Room " + roomId + " is not available between " + checkIn + " and " + checkOut);
        }

        Reservation res = new Reservation(customer, room, checkIn, checkOut);
        reservations.add(res);
        return res;
    }

    /**
     * Cancels a reservation by id
     */
    public void cancelReservation(int reservationId) throws ReservationNotFoundException {
        boolean removed = reservations.removeIf(r -> r.getReservationId() == reservationId);
        if (!removed) {
            throw new ReservationNotFoundException("Reservation " + reservationId + " not found");
        }
    }

    public List<Reservation> getAllReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public List<Reservation> getReservationsByCustomer(int customerId) {
        return reservations.stream()
                .filter(r -> r.getCustomer().getCustomerId() == customerId)
                .collect(Collectors.toList());
    }

    public double getTotalRevenue() {
        return reservations.stream()
                .mapToDouble(Reservation::getTotalPrice)
                .sum();
    }

    // Example: number of reservations by room type
    public Map<RoomType, Long> countReservationsByRoomType() {
        return reservations.stream()
                .collect(Collectors.groupingBy(r -> r.getRoom().getRoomType(), Collectors.counting()));
    }

    // Example: revenue by room type
    public Map<RoomType, Double> revenueByRoomType() {
        return reservations.stream()
                .collect(Collectors.groupingBy(r -> r.getRoom().getRoomType(),
                        Collectors.summingDouble(Reservation::getTotalPrice)));
    }

    // find reservation by id
    public Optional<Reservation> findReservationById(int reservationId) {
        return reservations.stream().filter(r -> r.getReservationId() == reservationId).findFirst();
    }
}
