// StudentTester.java
public class StudentTester {
    public static void main(String[] args) {
        Student s1 = new Student("Harry", "CSE"); // Create Student object
        System.out.println(s1.name);              // Output: Harry

        s1.updateName("Harry Potter");            // Update name
        System.out.println(s1.name);              // Output: Harry Potter

        System.out.println(s1.prog);              // Output: CSE

        s1.updateProgram("CS");                   // Update program
        String var = s1.accessProgram();          // Access updated program
        System.out.println(var);                  // Output: CS
    }
}

