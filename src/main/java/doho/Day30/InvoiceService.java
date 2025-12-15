package doho.Day30;

import java.util.List;

public class InvoiceService {

    private RideRepository rideRepository;
    private InvoiceGenerator invoiceGenerator;

    public InvoiceService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
        this.invoiceGenerator = new InvoiceGenerator();
    }

    public InvoiceSummary getInvoice(String userId) {
        List<Ride> rides = rideRepository.getRides(userId);
        return invoiceGenerator.calculateInvoice(
                rides.toArray(new Ride[0])
        );
    }
}
