import java.io.*;
import java.util.*;

class Reservation implements Serializable {

  String reservationId;
  String guestName;
  String roomType;

  Reservation(String reservationId, String guestName, String roomType) {
    this.reservationId = reservationId;
    this.guestName = guestName;
    this.roomType = roomType;
  }
}

class SystemState implements Serializable {

  Map<String, Integer> inventory;
  List<Reservation> bookingHistory;

  SystemState(Map<String, Integer> inventory, List<Reservation> bookingHistory) {
    this.inventory = inventory;
    this.bookingHistory = bookingHistory;
  }
}

class PersistenceService {

  private static final String FILE_NAME = "system_state.dat";

  void save(SystemState state) {

    try {
      ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
      out.writeObject(state);
      out.close();
      System.out.println("System state saved.");
    } catch (IOException e) {
      System.out.println("Failed to save system state.");
    }
  }

  SystemState load() {

    try {
      ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME));
      SystemState state = (SystemState) in.readObject();
      in.close();
      System.out.println("System state restored.");
      return state;
    } catch (Exception e) {
      System.out.println("No previous state found. Starting fresh.");
      return null;
    }
  }
}

public class UseCase12DataPersistenceRecovery {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v12.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    PersistenceService persistence = new PersistenceService();

    SystemState restoredState = persistence.load();

    Map<String, Integer> inventory;
    List<Reservation> history;

    if (restoredState == null) {

      inventory = new HashMap<>();
      inventory.put("Single Room", 2);
      inventory.put("Double Room", 1);
      inventory.put("Suite Room", 1);

      history = new ArrayList<>();

    } else {

      inventory = restoredState.inventory;
      history = restoredState.bookingHistory;
    }

    history.add(new Reservation("RES301", "Alice", "Single Room"));

    inventory.put("Single Room", inventory.get("Single Room") - 1);

    System.out.println("\nCurrent Inventory");

    for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
      System.out.println(entry.getKey() + " : " + entry.getValue());
    }

    System.out.println("\nBooking History");

    for (Reservation r : history) {
      System.out.println(r.reservationId + " | " + r.guestName + " | " + r.roomType);
    }

    SystemState newState = new SystemState(inventory, history);

    persistence.save(newState);
  }
}