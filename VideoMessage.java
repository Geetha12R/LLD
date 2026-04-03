public class VideoMessage extends Message {

  VideoMessage(String sender, String content) {
    super(sender, "Video", content);
  }

  @Override
  public void displayMessage() {
    System.out.println(getSender() + " sent a video: " + getContent());
  }

  @Override
  public void sendMessage() {
    String[] s = getContent().split("\\.");
    String ext = s[s.length - 1];
    if (ext.equals("mp4")) {
      System.out.println("Video message sent: '" + getContent() + "'");
    } else {
      System.out.println("Cannot send message with content type '" + ext + "'.");
    }
  }

}
