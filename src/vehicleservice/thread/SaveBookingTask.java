/*
 * Jude Anandaraj
 * 2026/12/16
 * Vehicle Service Booking System
 */

package vehicleservice.thread;

import java.sql.SQLException;

import javafx.application.Platform;
import vehicleservice.application.Main;
import vehicleservice.dao.ServiceBookingDAO;
import vehicleservice.model.ServiceBooking;

// Saves a new booking in a background thread
public class SaveBookingTask implements Runnable {

    private ServiceBookingDAO bookingDAO = new ServiceBookingDAO();
    private ServiceBooking booking;
    private Main screen;

    public SaveBookingTask(ServiceBooking booking, Main screen) {
        this.booking = booking;
        this.screen = screen;
    }

    @Override
    public void run() {
        System.out.println("Saving booking on " + Thread.currentThread().getName());
        try {
            bookingDAO.insertBooking(booking);

            // update the screen on the JavaFX thread
            Platform.runLater(() -> screen.bookingSaved(booking));

        } catch (SQLException e) {
            // database problem, e.g. MySQL is not running or the password is wrong
            System.out.println("Database error: " + e.getMessage());
            Platform.runLater(() -> screen.showError("Database error: " + e.getMessage()));

        } catch (Exception e) {
            // any other error
            System.out.println("Error: " + e.getMessage());
            Platform.runLater(() -> screen.showError("Booking failed: " + e.getMessage()));
        }
    }
}
