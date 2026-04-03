public class VideoMessage extends Message {
  private String flag = "";

  VideoMessage(String sender, String content) {
    super(sender, "Video", content);
  }

  @Override
  public void displayMessage() {
    String[] s = getContent().split("\\.");
    if (s[s.length - 1].equals("mp4")) {
      System.out.println(getSender() + " sent a video: " + getContent());
    } else {
      flag = s[s.length - 1];
      System.out.println("Invalid content type for video message.");
    }
  }

  @Override
  public void sendMessage() {
    if (flag == "") {
      System.out.println("Video message sent: " + getContent());
    } else {
      System.out.println("Cannot send message with content type ." + flag);
    }
  }

}
