import java.util.*;

class Reservation {

  String reservationId;
  String guestName;
  String roomType;

  Reservation(String reservationId, String guestName, String roomType) {
    this.reservationId = reservationId;
    this.guestName = guestName;
    this.roomType = roomType;
  }

  void display() {
    System.out.println("Reservation ID: " + reservationId);
    System.out.println("Guest: " + guestName);
    System.out.println("Room Type: " + roomType);
    System.out.println("---------------------------");
  }
}

class BookingHistory {

  private List<Reservation> history;

  BookingHistory() {
    history = new ArrayList<>();
  }

  void addReservation(Reservation r) {
    history.add(r);
  }

  List<Reservation> getHistory() {
    return history;
  }
}

class BookingReportService {

  private BookingHistory bookingHistory;

  BookingReportService(BookingHistory bookingHistory) {
    this.bookingHistory = bookingHistory;
  }

  void displayAllBookings() {

    List<Reservation> bookings = bookingHistory.getHistory();

    if (bookings.isEmpty()) {
      System.out.println("No bookings available.");
      return;
    }

    System.out.println("\nBooking History Report\n");

    for (Reservation r : bookings) {
      r.display();
    }
  }

  void generateSummary() {

    List<Reservation> bookings = bookingHistory.getHistory();

    Map<String, Integer> summary = new HashMap<>();

    for (Reservation r : bookings) {
      summary.put(r.roomType, summary.getOrDefault(r.roomType, 0) + 1);
    }

    System.out.println("\nBooking Summary Report\n");

    for (Map.Entry<String, Integer> entry : summary.entrySet()) {
      System.out.println(entry.getKey() + " : " + entry.getValue());
    }
  }
}

public class UseCase8BookingHistoryReport {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v8.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    BookingHistory history = new BookingHistory();

    history.addReservation(new Reservation("RES101", "Alice", "Single Room"));
    history.addReservation(new Reservation("RES102", "Bob", "Suite Room"));
    history.addReservation(new Reservation("RES103", "Charlie", "Double Room"));

    BookingReportService reportService = new BookingReportService(history);

    reportService.displayAllBookings();
    reportService.generateSummary();
  }
}