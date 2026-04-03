public class VideoMessage extends Message {

  VideoMessage(String sender, String content) {
    super(sender, "Video", content);
  }

  @Override
  public String displayMessage() {
    System.out.println(getSender() + " sent a video: " + getContent());
  }

  @Override
  public String sendMessage() {
    String[] s = content.split(".");
    if (s[s.length - 1].equals("mp4")) {
      System.out.println("Video message sent: " + getContent());
    } else {
      System.out.println("Invalid content type for video message.");
    }
  }

}
