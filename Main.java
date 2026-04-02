public class Main {
    public static void main(String[] args) {

        // Test Short Answer Question
        System.out.println("--- Short Answer Question ---");
        ShortAnswerQuestion shortQ = new ShortAnswerQuestion();
        shortQ.displayQuestionType();
        shortQ.displayQuestion();
        shortQ.acceptResponse("New Delhi");
        shortQ.getAnswer();

        System.out.println();

        // Test Long Answer Question
        System.out.println("--- Long Answer Question ---");
        LongAnswerQuestion longQ = new LongAnswerQuestion();
        longQ.displayQuestionType();
        longQ.displayQuestion();
        longQ.acceptResponse("I plan to go hiking and visit a local museum.");
        longQ.getAnswer();

        System.out.println();

        // Test Single Answer MCQ
        System.out.println("--- Single Answer MCQ ---");
        SingleAnswerMCQ singleQ = new SingleAnswerMCQ();
        singleQ.displayQuestionType();
        singleQ.displayQuestion();
        singleQ.displayOptions();
        singleQ.acceptResponse("b");
        singleQ.getAnswer();

        System.out.println();

        // Test Multiple Answer MCQ
        System.out.println("--- Multiple Answer MCQ ---");
        MultipleAnswerMCQ multiQ = new MultipleAnswerMCQ();
        multiQ.displayQuestionType();
        multiQ.displayQuestion();
        multiQ.displayOptions();
        multiQ.acceptResponse("a c");
        multiQ.getAnswer();

    }
}
