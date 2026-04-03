public class AudioMessage extends Message {

  AudioMessage(String sender, String content) {
    super(sender, "Audio", content);
  }

  @Override
  public void displayMessage() {
    System.out.println(getSender() + " sent an audio: " + getContent());
  }

  @Override
  public void sendMessage() {
    String[] s = getContent().split("\\.");
    String ext = s[s.length - 1];
    if (ext.equals("mp3") || ext.equals("wav")) {
      System.out.println("Audio message sent: '" + getContent() + "'");
    } else {
      System.out.println("Cannot send message with content type '" + ext + "'.");
    }
  }

}
