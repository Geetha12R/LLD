public class Main {
  public static void main(String[] args) {

    // Test Short Answer Question
    System.out.println("--- Short Answer Question ---");
    ShortAnswerQuestion shortQ = new ShortAnswerQuestion("What is your name?");
    shortQ.displayQuestionType();
    shortQ.displayQuestion();
    shortQ.acceptResponse("New Delhi");
    shortQ.getAnswer();

    System.out.println();

    // Test Long Answer Question
    System.out.println("--- Long Answer Question ---");
    LongAnswerQuestion longQ = new LongAnswerQuestion("Describe your weekend plans.");
    longQ.displayQuestionType();
    longQ.displayQuestion();
    longQ.acceptResponse("I plan to go hiking and visit a local museum.");
    longQ.getAnswer();

    System.out.println();

    // Test Single Answer MCQ
    System.out.println("--- Single Answer MCQ ---");
    SingleAnswerMCQ singleQ = new SingleAnswerMCQ(
        "What is the capital of France?", new String[] { "Paris", "London", "Berlin", "Madrid" });
    singleQ.displayQuestionType();
    singleQ.displayQuestion();
    singleQ.displayOptions();
    singleQ.acceptResponse("Paris");
    singleQ.getAnswer();

    System.out.println();

    // Test Multiple Answer MCQ
    System.out.println("--- Multiple Answer MCQ ---");
    MultipleAnswerMCQ multiQ = new MultipleAnswerMCQ("Select your favorite colors.",
        new String[] { "Green", "Blue", "White", "Violet" });
    multiQ.displayQuestionType();
    multiQ.displayQuestion();
    multiQ.displayOptions();
    multiQ.acceptResponse("Red Blue");
    multiQ.getAnswer();
    System.out.println();

    // Test invalid input
    System.out.println("--- Short Answer Question ---");
    ShortAnswerQuestion shortQ2 = new ShortAnswerQuestion("What is your favorite book?");
    shortQ2.displayQuestionType();
    shortQ2.displayQuestion();
    shortQ2.acceptResponse("I cannot think of anyone particular book as my favourite.");
    // shortQ2.getAnswer();

    System.out.println();
  }
}