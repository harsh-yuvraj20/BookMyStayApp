import java.util.*;

class InvalidBookingException extends Exception {
  InvalidBookingException(String message) {
    super(message);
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

  void validateRoomType(String roomType) throws InvalidBookingException {
    if (!inventory.containsKey(roomType)) {
      throw new InvalidBookingException("Invalid room type: " + roomType);
    }
  }

  void checkAvailability(String roomType) throws InvalidBookingException {
    int available = inventory.get(roomType);
    if (available <= 0) {
      throw new InvalidBookingException("No rooms available for " + roomType);
    }
  }

  void allocateRoom(String roomType) throws InvalidBookingException {
    validateRoomType(roomType);
    checkAvailability(roomType);
    inventory.put(roomType, inventory.get(roomType) - 1);
    System.out.println("Room allocated for type: " + roomType);
  }
}

class BookingValidator {

  void validateGuest(String guestName) throws InvalidBookingException {
    if (guestName == null || guestName.trim().isEmpty()) {
      throw new InvalidBookingException("Guest name cannot be empty");
    }
  }
}

public class UseCase9ErrorHandlingValidation {

  public static void main(String[] args) {

    String appName = "Book My Stay App";
    String version = "v9.1";

    System.out.println("=================================");
    System.out.println(" Welcome to " + appName);
    System.out.println(" Version: " + version);
    System.out.println("=================================");

    InventoryService inventory = new InventoryService();
    BookingValidator validator = new BookingValidator();

    String guestName = "Alice";
    String roomType = "Single Room";

    try {
      validator.validateGuest(guestName);
      inventory.allocateRoom(roomType);
      System.out.println("Booking confirmed for " + guestName);
    } catch (InvalidBookingException e) {
      System.out.println("Booking failed: " + e.getMessage());
    }

    try {
      validator.validateGuest("");
      inventory.allocateRoom("Luxury Room");
    } catch (InvalidBookingException e) {
      System.out.println("Booking failed: " + e.getMessage());
    }
  }
}