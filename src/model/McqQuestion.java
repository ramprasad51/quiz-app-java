package model;

 public class McqQuestion extends Question {
    private String[] options;
    private int  correctIndex;

    public McqQuestion(String text, Difficulty difficulty, int marks, String[] options, int correctIndex) {
        super(text, difficulty, marks);
        this.options = options;
        this.correctIndex = correctIndex;
    }
    @Override 
    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctIndex;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

@Override  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Question: ").append(getText()).append("\n");
    sb.append("Difficulty: ").append(getDifficulty()).append("\n");
    sb.append("Marks: ").append(getMarks()).append("\n");
    sb.append("Options:\n");

    for (int i = 0; i < options.length; i++) {
        sb.append(i + 1).append(". ").append(options[i]).append("\n");
    }
    return sb.toString();
}



}
