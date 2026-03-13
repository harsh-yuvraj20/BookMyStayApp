import java.util.LinkedList;
import java.util.Queue;

class Reservation {

  String guestName;
  String roomType;

  Reservation(String guestName, String roomType) {
    this.guestName = guestName;
    this.roomType = roomType;
  }

  void displayRequest() {
    System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
  }
}

class BookingRequestQueue {

  private Queue<Reservation> requestQueue;

  BookingRequestQueue() {
    requestQueue = new LinkedList<>();
  }

  void addRequest(Reservation reservation) {
    requestQueue.add(reservation);
    System.out.println("Request added to queue for " + reservation.guestName);
  }

  void displayQueue() {
    System.out.println("\nCurrent Booking Requests (FIFO Order):");
    for (Reservation r : requestQueue) {
      r.displayRequest();
    }
  }
}

public class UseCase5BookingRequestQueue {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v5.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    BookingRequestQueue queue = new BookingRequestQueue();

    Reservation r1 = new Reservation("Alice", "Single Room");
    Reservation r2 = new Reservation("Bob", "Suite Room");
    Reservation r3 = new Reservation("Charlie", "Double Room");

    queue.addRequest(r1);
    queue.addRequest(r2);
    queue.addRequest(r3);

    queue.displayQueue();
  }
}