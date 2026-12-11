package basics;
// 1) Get Input For Variable Mark. If Mark > 35 print Pass else Print Fail

// import java.util.Scanner;
// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Mark : ");
// int Mark = inp.nextInt();

// if (Mark >= 35) {
// System.out.println("You Are Pass");
// } else {
// System.out.println("You Are Fail");
// }
// inp.close();

// }
// }

// 2) Get Input Variable Income. If Income is greater than 7000 scholarship is
// available Else not Eligible for scholarship

// import java.util.Scanner;
// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Your Income : ");
// int Income = inp.nextInt();

// if (Income > 7000) {
// System.out.println("You Are Eligible for Scholarship");
// } else {
// System.out.println("You Are Not Eligible for Scholarship");
// }
// inp.close();

// }
// }

// 3) Get INput For a number and check whether it is divisible by both 3 and 5
// or not. if yes then print, the number is divisible by 3 and 5 print
// the number is not divisible by 3 and 5

// import java.util.Scanner;
// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Number : ");
// int num = inp.nextInt();

// if (num%3==0 && num%5==0) {
// System.out.println("It is divisible by 3 and 5");
// } else {
// System.out.println("It is not divisible by 3 and 5");
// }
// inp.close();

// }
// }

// 4) Get input for a number and find it is even or odd Number

// import java.util.Scanner;
// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Number : ");
// int num = inp.nextInt();

// if (num % 2 == 0) {
// System.out.println("It is Even Nummber");
// } else {
// System.out.println("It is Odd Number");
// }
// inp.close();

// }
// }

// 5) What is the score in a Game?
// If the score is less than 50, print "You need to Improve".
// If the score is between 50 and 70 (inclusive), print "Good job"
// If the score is greater than 70 print "Excellent Performance"

// import java.util.Scanner;
// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Your Score : ");
// int score = inp.nextInt();

// if (score < 50) {
// System.out.println("You need to Improve");
// } else if (score >= 50 && score <= 70) {
// System.out.println("Good Job");
// } else if (score > 70 && score <= 100) {
// System.out.println("Excellent Performance");
// } else {
// System.out.print("Enter Valid Score...");
// }
// inp.close();

// }
// }

// 6) Get Input for Five subjects Marks. Add all of it and Find the Average.
// if average mark is less than 35. Print "Additional Class is required " else
// Print " You Are good to go"

// import java.util.Scanner;

// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("Enter Your Mark in Subject 1 : ");
// int m1 = inp.nextInt();
// System.out.print("Enter Your Mark in Subject 2 : ");
// int m2 = inp.nextInt();
// System.out.print("Enter Your Mark in Subject 3 : ");
// int m3 = inp.nextInt();
// System.out.print("Enter Your Mark in Subject 4 : ");
// int m4 = inp.nextInt();
// System.out.print("Enter Your Mark in Subject 5 : ");
// int m5 = inp.nextInt();

// int total = m1 + m2 + m3 + m4 + m5;
// int avg = (total) / 5;

// System.out.println("You are Total is " + total + "/500 and Average is " +
// avg);
// if (avg <= 35) {
// System.out.println("Additional Class is required");
// } else {
// System.out.println("You are good to go..");
// }
// inp.close();

// }
// }

// 7) What is the Color of the the traffic Light?
// If the answer is "red" print "Stop"
// If the answer is "yellow" print "Get ready"
// If the answer is "green" print "Go"

// import java.util.Scanner;

// public class challenge2 {
// public static void main(String[] args) {
// Scanner inp = new Scanner(System.in);
// System.out.print("What is the Color of the Traffic Light : ");
// String signal_col = inp.nextLine();

// if (signal_col.equals("red")) {
// System.out.println("Stop");
// }
// else if (signal_col.equals("yellow")) {
// System.out.println("Get Ready");
// }
// else if (signal_col.equals("green ")) {
// System.out.println("Go");
// }
// else {
// System.out.print("Enter Valid Signal...");
// }
// inp.close();

// }
// }

// 8) Get input for salary and age.
// If salary greater than or equal to 20000 or age less than or equal to 25,
// get input for required loan amount. If not print you are not eligible for
// loan.

// If required loan amount is less than or equal to 50,000 print You are
// eligible for loan. If it is greater than 50,000 print maximum loan amount is 50000.

import java.util.Scanner;

public class challenge2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Your Salary : ");
        int sal = inp.nextInt();
        System.out.print("Enter Your Age : ");
        int age = inp.nextInt();

        if (sal >= 20000 || age < 25) {
            System.out.print("Enter Your Loan Amount : ");
            int loan_amt = inp.nextInt();
            if (loan_amt <= 50000) {
                System.out.println("You Are Eligible for Loan");
            } else {
                System.out.println("You Are Not Eligible for Loan");
            }
        } else {
            System.out.println("You Are Not eligible for Loan");
        }

        inp.close();

    }
}