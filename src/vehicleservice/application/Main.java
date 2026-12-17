/*
 * Jude Anandaraj
 * 2026/12/16
 * Vehicle Service Booking System
 */

package vehicleservice.application;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import vehicleservice.model.ServiceBooking;
import vehicleservice.thread.LoadBookingsTask;
import vehicleservice.thread.SaveBookingTask;

public class Main extends Application {

	// Booking form
	private final TextField customerIdField = new TextField();
	private final TextField customerNameField = new TextField();
	private final TextField phoneField = new TextField();
	private final TextField registrationField = new TextField();
	private final TextField vehicleModelField = new TextField();
	private final ComboBox<String> serviceTypeBox = new ComboBox<>();
	private final DatePicker appointmentDatePicker = new DatePicker();
	private final ComboBox<String> appointmentTimeBox = new ComboBox<>();

	private final Button bookButton = new Button("Book Service");
	private final Button viewButton = new Button("View Bookings");

	// Saved bookings
	private final TableView<ServiceBooking> bookingTable = new TableView<>();

	private final Label statusLabel = new Label("Enter the booking details.");

	@Override
	public void start(Stage stage) {

		BorderPane root = new BorderPane();
		root.setPadding(new Insets(15));
		root.setStyle("-fx-font-size: 13px; -fx-background-color: #f4f7fb;");

		// Top: title and subtitle
		Label heading = new Label("Vehicle Service Booking System");
		heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1f3b5b;");

		Label subtitle = new Label("Customer Service Appointments");
		subtitle.setStyle("-fx-text-fill: #5a6573;");

		VBox header = new VBox(5, heading, subtitle);
		header.setPadding(new Insets(0, 0, 20, 0));
		root.setTop(header);

		// Left: booking form
		Label formTitle = new Label("Booking Details");
		formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f3b5b;");

		customerIdField.setPromptText("e.g. C1001");
		customerNameField.setPromptText("Full name");
		phoneField.setPromptText("e.g. 416-555-1234");
		registrationField.setPromptText("e.g. ABCD 123");
		vehicleModelField.setPromptText("e.g. Toyota Corolla");
		serviceTypeBox.setPromptText("Select service");
		appointmentDatePicker.setPromptText("Select date");
		appointmentTimeBox.setPromptText("Select time");

		serviceTypeBox.getItems().addAll("Oil Change", "Tire Service", "Brake Inspection", "General Maintenance");

		appointmentTimeBox.getItems().addAll("08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00",
				"16:00", "17:00");

		// Date can only be picked from the calendar
		appointmentDatePicker.setEditable(false);

		// GridPane: labels in column 0, input fields in column 1
		GridPane form = new GridPane();
		form.setHgap(10);
		form.setVgap(14);

		// Row 0 - Customer ID
		form.add(new Label("Customer ID:"), 0, 0);
		form.add(customerIdField, 1, 0);

		// Row 1 - Customer Name
		form.add(new Label("Customer Name:"), 0, 1);
		form.add(customerNameField, 1, 1);

		// Row 2 - Phone Number
		form.add(new Label("Phone Number:"), 0, 2);
		form.add(phoneField, 1, 2);

		// Row 3 - Vehicle Registration Number
		form.add(new Label("Vehicle Registration Number:"), 0, 3);
		form.add(registrationField, 1, 3);

		// Row 4 - Vehicle Make and Model
		form.add(new Label("Vehicle Make and Model:"), 0, 4);
		form.add(vehicleModelField, 1, 4);

		// Row 5 - Service Type
		form.add(new Label("Service Type:"), 0, 5);
		form.add(serviceTypeBox, 1, 5);

		// Row 6 - Appointment Date
		form.add(new Label("Appointment Date:"), 0, 6);
		form.add(appointmentDatePicker, 1, 6);

		// Row 7 - Appointment Time
		form.add(new Label("Appointment Time:"), 0, 7);
		form.add(appointmentTimeBox, 1, 7);

		ColumnConstraints labels = new ColumnConstraints(195);
		ColumnConstraints fields = new ColumnConstraints();
		fields.setHgrow(Priority.ALWAYS);
		form.getColumnConstraints().addAll(labels, fields);

		// Buttons
		bookButton.setOnAction(e -> bookService());
		viewButton.setOnAction(e -> viewBookings());

		HBox buttons = new HBox(10, bookButton, viewButton);
		buttons.setAlignment(Pos.CENTER_RIGHT);

		VBox formPane = new VBox(15, formTitle, form, buttons);
		formPane.setPadding(new Insets(20));
		formPane.setPrefWidth(425);
		formPane.setStyle("-fx-background-color: white; -fx-border-color: #d0d7e2; -fx-border-radius: 6; -fx-background-radius: 6;");
		root.setLeft(formPane);

		// Center: saved bookings table
		Label tableTitle = new Label("Saved Bookings");
		tableTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f3b5b;");

		TableColumn<ServiceBooking, Integer> idColumn = new TableColumn<>("ID");
		idColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
		idColumn.setPrefWidth(28);

		TableColumn<ServiceBooking, String> customerIdColumn = new TableColumn<>("Customer ID");
		customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
		customerIdColumn.setPrefWidth(80);

		TableColumn<ServiceBooking, String> nameColumn = new TableColumn<>("Name");
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
		nameColumn.setPrefWidth(103);

		TableColumn<ServiceBooking, String> phoneColumn = new TableColumn<>("Phone");
		phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
		phoneColumn.setPrefWidth(86);

		TableColumn<ServiceBooking, String> registrationColumn = new TableColumn<>("Registration");
		registrationColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleRegistration"));
		registrationColumn.setPrefWidth(80);

		TableColumn<ServiceBooking, String> modelColumn = new TableColumn<>("Make and Model");
		modelColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleModel"));
		modelColumn.setPrefWidth(129);

		TableColumn<ServiceBooking, String> serviceColumn = new TableColumn<>("Service");
		serviceColumn.setCellValueFactory(new PropertyValueFactory<>("serviceType"));
		serviceColumn.setPrefWidth(129);

		TableColumn<ServiceBooking, LocalDate> dateColumn = new TableColumn<>("Date");
		dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));
		dateColumn.setPrefWidth(70);

		TableColumn<ServiceBooking, String> timeColumn = new TableColumn<>("Time");
		timeColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));
		timeColumn.setPrefWidth(39);

		bookingTable.getColumns().addAll(List.of(idColumn, customerIdColumn, nameColumn, phoneColumn,
				registrationColumn, modelColumn, serviceColumn, dateColumn, timeColumn));
		bookingTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
		bookingTable.setPlaceholder(new Label("Click View Bookings to show the saved bookings."));
		bookingTable.setStyle("-fx-font-size: 12px;");
		VBox.setVgrow(bookingTable, Priority.ALWAYS);

		VBox tablePane = new VBox(15, tableTitle, bookingTable);
		tablePane.setPadding(new Insets(15));
		tablePane.setStyle("-fx-background-color: white; -fx-border-color: #d0d7e2; -fx-border-radius: 6; -fx-background-radius: 6;");
		BorderPane.setMargin(tablePane, new Insets(0, 0, 0, 15));
		root.setCenter(tablePane);

		// Bottom: status message
		statusLabel.setWrapText(true);
		root.setBottom(statusLabel);
		BorderPane.setMargin(statusLabel, new Insets(15, 0, 0, 0));

		Scene scene = new Scene(root, 1250, 650);

		stage.setTitle("Vehicle Service Booking System");
		stage.setScene(scene);
		stage.show();
	}

	// Book Service: read, validate and save the form
	private void bookService() {
		String customerId = customerIdField.getText().trim();
		String customerName = customerNameField.getText().trim();
		String phone = phoneField.getText().trim();
		String registration = registrationField.getText().trim();
		String vehicleModel = vehicleModelField.getText().trim();
		String serviceType = serviceTypeBox.getValue();
		LocalDate date = appointmentDatePicker.getValue();
		String time = appointmentTimeBox.getValue();

		if (customerId.isEmpty() || customerName.isEmpty() || phone.isEmpty()
				|| registration.isEmpty() || vehicleModel.isEmpty()
				|| serviceType == null || date == null || time == null) {
			showError("Please complete all fields.");
			return;
		}

		if (!phone.matches("[0-9]{3}[- ]?[0-9]{3}[- ]?[0-9]{4}")) {
			showError("Enter a valid phone number (10 digits, e.g. 416-555-1234).");
			return;
		}

		if (!registration.matches("[A-Za-z0-9 -]{2,8}")) {
			showError("Enter a valid vehicle registration (2 to 8 letters or numbers, e.g. ABCD 123).");
			return;
		}

		if (date.isBefore(LocalDate.now())) {
			showError("Appointment date cannot be in the past.");
			return;
		}

		if (date.equals(LocalDate.now()) && LocalTime.parse(time).isBefore(LocalTime.now())) {
			showError("This appointment time has already passed today.");
			return;
		}

		// Create the booking using the validated values
		ServiceBooking booking = new ServiceBooking(0, customerId, customerName,
				phone, registration.toUpperCase(), vehicleModel, serviceType, date, time);

		bookButton.setDisable(true);
		viewButton.setDisable(true);
		statusLabel.setText("Saving booking...");
		statusLabel.setStyle("-fx-text-fill: #167545;");

		SaveBookingTask task = new SaveBookingTask(booking, this);
		Thread thread = new Thread(task);
		thread.start();
	}

	// View Bookings: retrieve the saved records
	private void viewBookings() {
		bookButton.setDisable(true);
		viewButton.setDisable(true);
		statusLabel.setText("Loading bookings...");
		statusLabel.setStyle("-fx-text-fill: #167545;");

		LoadBookingsTask task = new LoadBookingsTask(this);
		Thread thread = new Thread(task);
		thread.start();
	}

	// Called on the JavaFX thread after saving succeeds
	public void bookingSaved(ServiceBooking booking) {
		System.out.println("Screen updated on " + Thread.currentThread().getName());

		customerIdField.clear();
		customerNameField.clear();
		phoneField.clear();
		registrationField.clear();
		vehicleModelField.clear();

		String name = booking.getCustomerName();
		String service = booking.getServiceType();
		LocalDate date = booking.getAppointmentDate();
		String time = booking.getAppointmentTime();

		statusLabel.setText("Booking saved for " + name + ": " + service
				+ " on " + date + " at " + time + ".");
		statusLabel.setStyle("-fx-text-fill: #167545;");
		bookButton.setDisable(false);
		viewButton.setDisable(false);
	}

	// Called on the JavaFX thread after loading succeeds
	public void showBookings(List<ServiceBooking> bookings) {
		System.out.println("Table updated on " + Thread.currentThread().getName());
		bookingTable.getItems().setAll(bookings);
		statusLabel.setText("Showing all " + bookings.size() + " booking(s).");
		statusLabel.setStyle("-fx-text-fill: #167545;");
		bookButton.setDisable(false);
		viewButton.setDisable(false);
	}

	// Display an error in red
	public void showError(String message) {
		statusLabel.setText(message);
		statusLabel.setStyle("-fx-text-fill: #b00020;");
		bookButton.setDisable(false);
		viewButton.setDisable(false);
	}

	public static void main(String[] args) {
		launch(args);
	}
}
