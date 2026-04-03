public class Main {
  public static void main(String[] args) {

    // Create a new Message Type object

    // Test the accessor methods

    System.out.println("Display Message: " + display());
    System.out.println("Send Message: " + send());

    // Test Text message
    Message text = new TextMessage("Alice", "Hello, how are you?");

    // Test Image message

    // Test Audio message

    // Test Video message

  }
}
