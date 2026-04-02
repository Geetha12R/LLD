enum QType {
  SHORT_ANSWER,
  LONG_ANSWER,
  SINGLE_ANSWER_MCQ,
  MULTIPLE_ANSWER_MCQ
};

class QuestionType {

  String questionText;
  QType type;
  String answer;

  QuestionType(String qType, String qText) {
    this.questionText = qText;
    if (qType.trim().equals("SHORT ANSWER"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("LONG ANSWER"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("SINGLE ANSWER MCQ"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("MULTIPLE ANSWER MCQ"))
      this.type = QType.SHORT_ANSWER;
    else
      System.out.println("Invalid Question Type");
  }

  public String getAnswer() {
    return answer;
  }

  public void setAnswer(String answer) {
    this.answer = answer;
  }

  public void displayQuestion() {
    System.out.println(" Question: " + questionText);
  }

  public void displayQuestionType() {
    System.out.println(" Question Type: " + type);
  }

}

class ShortAnswerQuestion extends QuestionType {

  String answer;

  ShortAnswerQuestion() {
    super("SHORT ANSWER", "What is the capital of India?");
  }

  public void acceptResponse(String answer){
    this.answer = answer;
  }

}