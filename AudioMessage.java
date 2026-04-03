public class AudioMessage extends Message {
  private String flag = "";

  AudioMessage(String sender, String content) {
    super(sender, "Audio", content);
  }

  @Override
  public void displayMessage() {
    String[] s = getContent().split("\\.");
    if (s[s.length - 1].equals("mp3") || s[s.length - 1].equals("wav")) {
      System.out.println(getSender() + " sent a audio: " + getContent());
    } else {
      flag = s[s.length - 1];
      System.out.println("Invalid content type for audio message.");
    }
  }

  @Override
  public void sendMessage() {
    if (flag == "") {
      System.out.println("Audio message sent: " + getContent());
    } else {
      System.out.println("Cannot send message with content type ." + flag);
    }
  }
}
