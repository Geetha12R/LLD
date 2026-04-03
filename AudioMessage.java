public class AudioMessage extends Message {

  AudioMessage(String sender, String content) {
    super(sender, "Audio", content);
  }

  @Override
  public String displayMessage() {
    System.out.println(getSender() + " sent a audio: " + getContent());
  }

  @Override
  public String sendMessage() {
    String[] s = content.split(".");
    if (s[s.length - 1].equals("mp3") || s[s.length - 1].equals("wav")) {
      System.out.println("Audio message sent: " + getContent());
    } else {
      System.out.println("Invalid content type for audio message.");
    }
  }

}
