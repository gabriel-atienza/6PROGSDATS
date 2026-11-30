/*
PRACTICE EXERCISE: Java Program Structure

INSTRUCTIONS:
    Complete each TODO inside the main method.
    Try solving each exercise on your own before checking the SOLUTION folder.
    Run the program after completing each TODO to check your answers.

HOW TO RUN:
    Option 1 (any recent JDK):    java Main.java
    Option 2 (compile, then run): javac Main.java
                                  java Main
*/

public class Main {

    public static void main(String[] args) {

        // ----------------------------------------------------------------------
        // TODO 1 (println):
        // Use System.out.println() to display the message:
        //   Hello, Java!
        //
        // Expected output:
        //   Hello, Java!
        System.out.println("Hello, Java!");
        // ----------------------------------------------------------------------
        // TODO 2 (Multiple Statements):
        // Use three separate System.out.println() statements to display
        // the following messages in the given order.
        // Each message should appear on a new line.
        //
        // Expected output:
        //   Welcome to Java!
        //   Every program starts at main.
        //   Let's begin.
        System.out.println("Welcome to Java!");
        System.out.println("Every program starts at main.");
        System.out.println("Let's begin.");
        // ----------------------------------------------------------------------
        // TODO 3 (print and println):
        // Use three System.out.print() statements to display:
        //   "Java ", "is ", and "fun!"
        //
        // Make sure all three words appear on the SAME line.
        // Then, use an empty System.out.println() to move to the next line.
        //
        // Expected output:
        //   Java is fun!
        System.out.print("Java ");
        System.out.print("is ");
        System.out.print("fun!");
        System.out.println();
        // ----------------------------------------------------------------------
        // TODO 4 (Escape Sequences):
        // Use the following escape sequences to format your output:
        //   \t -> Adds a tab space.
        //   \n -> Moves the text to a new line.
        //   \" -> Displays double quotation marks.
        //
        // Display the name, course, and quoted message using
        // as few System.out.println() statements as possible.
        //
        // Expected output:
        //   Name:    Matthew
        //   Course:  PROGSDAT
        //   He said "Hello"
        System.out.println("Name:\tMatthew\nCourse:\tPROGSDAT\nHe said \"Hello\"");
    }
}