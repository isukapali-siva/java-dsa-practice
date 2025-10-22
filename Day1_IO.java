import java.util.Scanner;

import static java.lang.IO.*;

public class Day1_IO {
    public static void main(String[] args) {
        //if import statement is like import static java.lang.IO.* then no need to add IO.println i can use println
        println("Hello and welcome!");

//first will understand the Scanner then will go to latest IO class (introduced in latest java)

        /*
         *Scanner
         * -->it is  utility class in package java.util
         * -->read input from various inputs like keyboard input (System.in),File,String
         * ->it is one of the easiest way to handle user input in console based programs
         * -> import statement is java.util.Scanner 'S' is capital
         */
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name :");
        var name = scanner.nextLine();
        System.out.print("Enter your age");
        var age = scanner.nextInt();
        System.out.print("Enter your age again ");
        var ageSecond = scanner.nextInt();
        System.out.print("Enter the float value");
        var floa = scanner.nextFloat();
        scanner.nextLine();// to consume leftover newline
        System.out.print("Enter any info about you ");
        var info = scanner.nextLine();


        println("name is " + name + " age is :" + age + " age second " + ageSecond + " info " + info + " float value " + floa);


        /**Same above code I will write with the help of IO class... if the input is System.in then IO is the modern way instead of Scanner
         * Thumb rule:
         * ✅Prefer readln() over S565665canner For any CLI program in Java 25
         * ✅Use Scanner(File) or Scanner(InputStream) for files.
         * ✅Use Scanner(String) → excellent for parsing CSV, space-separated data, or tokens.
         */
        var nam = IO.readln("Enter your name: ");
        var ag = Integer.parseInt(IO.readln("Enter your age"));
        println("name is " + nam + " age is " + ag);

    }

}
