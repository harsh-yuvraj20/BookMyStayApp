import java.util.*;

class Reservation {

  String guestName;
  String roomType;

  Reservation(String guestName, String roomType) {
    this.guestName = guestName;
    this.roomType = roomType;
  }
}

class BookingRequestQueue {

  Queue<Reservation> queue = new LinkedList<>();

  void addRequest(Reservation r) {
    queue.add(r);
  }

  Reservation getNextRequest() {
    return queue.poll();
  }

  boolean isEmpty() {
    return queue.isEmpty();
  }
}

class InventoryService {

  private HashMap<String, Integer> inventory;

  InventoryService() {
    inventory = new HashMap<>();
    inventory.put("Single Room", 3);
    inventory.put("Double Room", 2);
    inventory.put("Suite Room", 1);
  }

  int getAvailability(String roomType) {
    return inventory.getOrDefault(roomType, 0);
  }

  void decrement(String roomType) {
    inventory.put(roomType, inventory.get(roomType) - 1);
  }
}

class BookingService {

  private InventoryService inventory;
  private HashMap<String, Set<String>> allocatedRooms;
  private Set<String> usedRoomIds;
  private int roomCounter = 1;

  BookingService(InventoryService inventory) {
    this.inventory = inventory;
    allocatedRooms = new HashMap<>();
    usedRoomIds = new HashSet<>();
  }

  void processReservation(Reservation r) {

    if (inventory.getAvailability(r.roomType) <= 0) {
      System.out.println("No rooms available for " + r.roomType + " for guest " + r.guestName);
      return;
    }

    String roomId = r.roomType.replace(" ", "").substring(0,2).toUpperCase() + roomCounter++;

    if (usedRoomIds.contains(roomId)) {
      return;
    }

    usedRoomIds.add(roomId);

    allocatedRooms.putIfAbsent(r.roomType, new HashSet<>());
    allocatedRooms.get(r.roomType).add(roomId);

    inventory.decrement(r.roomType);

    System.out.println("Reservation confirmed for " + r.guestName);
    System.out.println("Room Type: " + r.roomType);
    System.out.println("Assigned Room ID: " + roomId);
    System.out.println("--------------------------------");
  }
}

public class UseCase6RoomAllocationService {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v6.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    BookingRequestQueue queue = new BookingRequestQueue();

    queue.addRequest(new Reservation("Alice", "Single Room"));
    queue.addRequest(new Reservation("Bob", "Suite Room"));
    queue.addRequest(new Reservation("Charlie", "Double Room"));

    InventoryService inventory = new InventoryService();
    BookingService bookingService = new BookingService(inventory);

    while (!queue.isEmpty()) {
      Reservation r = queue.getNextRequest();
      bookingService.processReservation(r);
    }
  }
}