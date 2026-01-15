// HelloJava.java
// My first Java program for Internship Task 1

public class HelloJava {

    // Program execution starts here
    public static void main(String[] args) {

        System.out.println("Hello, Java Developer Internship!");

        System.out.println("Command-line arguments:");

        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + i + ": " + args[i]);
        }
    }
}
