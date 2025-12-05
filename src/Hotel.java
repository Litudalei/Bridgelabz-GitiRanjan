
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Hotel {
    private final int hotelId;
    private final String name;
    private final List<Room> rooms = new ArrayList<>();

    public Hotel(int hotelId, String name) {
        this.hotelId = hotelId;
        this.name = name;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getName() {
        return name;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getAllRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public Optional<Room> findRoomById(int roomId) {
        return rooms.stream().filter(r -> r.getRoomId() == roomId).findFirst();
    }

    // Example stream usage: list rooms by type
    public List<Room> getRoomsByType(RoomType type) {
        return rooms.stream()
                .filter(r -> r.getRoomType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "hotelId=" + hotelId +
                ", name='" + name + '\'' +
                ", rooms=" + rooms.size() +
                '}';
    }
}
