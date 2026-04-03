public class Main {
  public static void main(String[] args) {

    // Create a new Message Type object

    // Test the accessor methods

    // System.out.println("Display Message: " + display());
    // System.out.println("Send Message: " + send());

    // Test Text message
    Message text = new TextMessage("Alice", "Hello, how are you?");

    // Test Image message

    // Test Audio message

    // Test Video message
    Message[] messages = {
        new TextMessage("Alice", "Hello, how are you?"),
        new ImageMessage("Bob", "sunset.jpg"),
        new VideoMessage("Charlie", "vacation.mp4"),
        new AudioMessage("David", "song.wav"),
        new ImageMessage("Eve", "notes.txt")
    };

    // One loop handles ALL of them
    for (Message m : messages) {
      m.displayMessage();
      m.sendMessage();
      System.out.println();
    }
  }
}
