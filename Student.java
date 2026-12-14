public class Student {
    private int id;
    private String name;
    private int score;

    public Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public String toFileFormat() {
        return id + "," + name + "," + score;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Score: " + score;
    }
}