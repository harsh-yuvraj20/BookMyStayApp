import java.util.*;

class Reservation {

  String guestName;
  String roomType;

  Reservation(String guestName, String roomType) {
    this.guestName = guestName;
    this.roomType = roomType;
  }
}

class BookingQueue {

  private Queue<Reservation> queue;

  BookingQueue() {
    queue = new LinkedList<>();
  }

  synchronized void addRequest(Reservation r) {
    queue.add(r);
  }

  synchronized Reservation getRequest() {
    return queue.poll();
  }

  synchronized boolean isEmpty() {
    return queue.isEmpty();
  }
}

class InventoryService {

  private Map<String, Integer> inventory;

  InventoryService() {
    inventory = new HashMap<>();
    inventory.put("Single Room", 2);
    inventory.put("Double Room", 1);
    inventory.put("Suite Room", 1);
  }

  synchronized boolean allocateRoom(String roomType) {

    int available = inventory.getOrDefault(roomType, 0);

    if (available <= 0) {
      return false;
    }

    inventory.put(roomType, available - 1);
    return true;
  }

  synchronized void displayInventory() {

    System.out.println("\nFinal Inventory State");

    for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
      System.out.println(entry.getKey() + " : " + entry.getValue());
    }
  }
}

class BookingProcessor extends Thread {

  private BookingQueue queue;
  private InventoryService inventory;

  BookingProcessor(BookingQueue queue, InventoryService inventory) {
    this.queue = queue;
    this.inventory = inventory;
  }

  public void run() {

    while (true) {

      Reservation r;

      synchronized (queue) {
        if (queue.isEmpty()) {
          break;
        }
        r = queue.getRequest();
      }

      if (r != null) {

        boolean success = inventory.allocateRoom(r.roomType);

        if (success) {
          System.out.println("Booking confirmed for " + r.guestName + " (" + r.roomType + ")");
        } else {
          System.out.println("Booking failed for " + r.guestName + " (" + r.roomType + ")");
        }
      }
    }
  }
}

public class UseCase11ConcurrentBookingSimulation {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v11.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    BookingQueue queue = new BookingQueue();
    InventoryService inventory = new InventoryService();

    queue.addRequest(new Reservation("Alice", "Single Room"));
    queue.addRequest(new Reservation("Bob", "Single Room"));
    queue.addRequest(new Reservation("Charlie", "Single Room"));
    queue.addRequest(new Reservation("David", "Suite Room"));
    queue.addRequest(new Reservation("Emma", "Double Room"));

    BookingProcessor t1 = new BookingProcessor(queue, inventory);
    BookingProcessor t2 = new BookingProcessor(queue, inventory);

    t1.start();
    t2.start();

    try {
      t1.join();
      t2.join();
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    inventory.displayInventory();
  }
}