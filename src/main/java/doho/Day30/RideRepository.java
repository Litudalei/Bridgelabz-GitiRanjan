package doho.Day30;

import java.util.*;

public class RideRepository {
    private Map<String, List<Ride>> userRides = new HashMap<>();

    public void addRide(String userId, Ride ride) {
        userRides.computeIfAbsent(userId, k -> new ArrayList<>()).add(ride);
    }

    public List<Ride> getRides(String userId) {
        return userRides.getOrDefault(userId, new ArrayList<>());
    }
}

