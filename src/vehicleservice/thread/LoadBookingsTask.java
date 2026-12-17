/*
 * Jude Anandaraj
 * 2026/12/16
 * Vehicle Service Booking System
 */

package vehicleservice.thread;

import java.sql.SQLException;
import java.util.List;

import javafx.application.Platform;
import vehicleservice.application.Main;
import vehicleservice.dao.ServiceBookingDAO;
import vehicleservice.model.ServiceBooking;

// Loads all bookings in a background thread
public class LoadBookingsTask implements Runnable {

    private ServiceBookingDAO bookingDAO = new ServiceBookingDAO();
    private Main screen;

    public LoadBookingsTask(Main screen) {
        this.screen = screen;
    }

    @Override
    public void run() {
        System.out.println("Loading bookings on " + Thread.currentThread().getName());
        try {
            List<ServiceBooking> bookings = bookingDAO.getAllBookings();

            // update the table on the JavaFX thread
            Platform.runLater(() -> screen.showBookings(bookings));

        } catch (SQLException e) {
            // database problem, e.g. MySQL is not running or the password is wrong
            System.out.println("Database error: " + e.getMessage());
            Platform.runLater(() -> screen.showError("Database error: " + e.getMessage()));

        } catch (Exception e) {
            // any other error
            System.out.println("Error: " + e.getMessage());
            Platform.runLater(() -> screen.showError("Could not load bookings: " + e.getMessage()));
        }
    }
}
