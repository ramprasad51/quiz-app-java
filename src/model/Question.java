package model;

public abstract class Question {
    private String text;
    private Difficulty difficulty;
    private int marks;


    public Question(String text, Difficulty difficulty, int marks) {
        this.text = text;       
        this.difficulty = difficulty;
        this.marks = marks;
    }

    public String getText() {
        return text;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
    public int getMarks() {
        return marks;
    }

    public abstract boolean isCorrect(int selectedIndex);
}