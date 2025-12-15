package doho.Day30;

public class InvoiceGenerator {

    private static final int COST_PER_KM = 10;
    private static final int COST_PER_MINUTE = 1;
    private static final int MIN_FARE = 5;

    public double calculateFare(double distance, int time) {
        double fare = (distance * COST_PER_KM) + (time * COST_PER_MINUTE);
        return Math.max(fare, MIN_FARE);
    }

	public InvoiceSummary calculateInvoice(Ride[] array) {
		// TODO Auto-generated method stub
		return null;
	}
	public double calculateFare(Ride ride) {
	    double fare = (ride.distance * ride.rideType.costPerKm)
	                + (ride.time * ride.rideType.costPerMinute);

	    return Math.max(fare, ride.rideType.minimumFare);
	}

}

