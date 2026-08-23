package inocencia.example.englishforbeginners;
public class Question {
    String question;
    int imageResId;
    String option1, option2, option3;
    String correctAnswer;

    public Question(String question, int imageResId, String option1, String option2, String option3, String correctAnswer) {
        this.question = question;
        this.imageResId = imageResId;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.correctAnswer = correctAnswer;
    }
}
