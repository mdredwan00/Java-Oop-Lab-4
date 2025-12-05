public class Student {
    // Fields
    String name;
    String prog;

    // Constructor
    public Student(String name, String prog) {
        this.name = name;
        this.prog = prog;
    }

    // Method to update the student's name
    public void updateName(String newName) {
        this.name = newName;
    }

    // Method to update the student's program
    public void updateProgram(String newProg) {
        this.prog = newProg;
    }

    // Method to access the program
    public String accessProgram() {
        return this.prog;
    }
}
