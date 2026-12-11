package basics;
// 1) Get Input for Variable Name and Age and then Print it 
// 2) Get input for Variable name , age and Address and print it 
// 3) Get input for 3 intergers variables a, b and c . Now multiply all three variables and store it in d. 
// Now add all three variables and store is in e.  Now divide d by e
// 4) Get input for 3 variables Name , Score , Department . Let the user enter the score for 100 marks ,
//  You convert it for 10 and Print it 
// 5) Get Input for name , age , dept , and marks for 5 subjects . 
// Now dispaly all the name , age , dept, total and average marks 

// 1)

// import java.util.Scanner;
// public class challenge1 {
//     public static void main(String[] args) {
//         Scanner inp = new Scanner(System.in);

//         System.out.print("Enter Name : ");
//         String name = inp.nextLine();

//         System.out.print("Enter Age : ");
//         int Age = inp.nextInt();

//         System.out.println("My Name is : "+ name );
//         System.out.println("My Age is " + Age);

//         inp.close();
//     }
// }

// 2)

// import java.util.Scanner;
// public class challenge1 {

//     public static void main(String[] args) {
//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter Name : ");
//         String name = inp.nextLine();

//         System.out.print("Enter Age : ");
//         int age = inp.nextInt();
//         inp.nextLine(); // If we are getting string input after int input means we need to use this 

//         System.out.print("Enter Address : ");
//         String Address = inp.nextLine();

//         System.out.println("My name is "+name + " and My age is " + age);
//         System.out.println("My Address is "+ Address);

//         inp.close();
//     }
// }

// 3)

// import java.util.Scanner;
// public class challenge1 {

//     public static void main(String[] args) {
//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter Number 1 : ");
//         int a = inp.nextInt();

//         System.out.print("Enter Number 2 : ");
//         int b = inp.nextInt();

//         System.out.print("Enter Number 3 : ");
//         int c = inp.nextInt();

//         int d = a*b*c;
//         int e = a+b+c;

//         System.out.println("The Answer is : "+ d/e);

//         inp.close();
//     }
// }

// 4) 

// import java.util.Scanner;
// public class challenge1 {

//     public static void main(String[] args) {
//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter Name : ");
//         String name = inp.nextLine();

//         System.out.print("Enter Score : ");
//         double score = inp.nextDouble();
//         inp.nextLine();

//         System.out.print("Enter Department : ");
//         String dept = inp.nextLine();

//         System.out.println("My name is : "+ name);
//         System.out.println("My Score is : "+ score/10 +"/10");
//         System.out.println("My Department is : "+ dept);

//         inp.close();
//     }
// }

// 5)

import java.util.Scanner;

public class challenge1 {

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Name : ");
        String name = inp.nextLine();

        System.out.print("Enter Age : ");
        int age = inp.nextInt();
        inp.nextLine();

        System.out.print("Enter Department : ");
        String dept = inp.nextLine();

        System.out.print("Enter Subject 1 Mark : ");
        int mark1 = inp.nextInt();

        System.out.print("Enter Subject 2 Mark : ");
        int mark2 = inp.nextInt();

        System.out.print("Enter Subject 3 Mark : ");
        int mark3 = inp.nextInt();

        System.out.print("Enter Subject 4 Mark : ");
        int mark4 = inp.nextInt();

        System.out.print("Enter Subject 5 Mark : ");
        int mark5 = inp.nextInt();

        double total_marks = mark1 + mark2 + mark3 + mark4 + mark5;

        System.out.println("My name is : " + name);
        System.out.println("My Age is : " + age);
        System.out.println("My Department is : " + dept);
        System.out.println("My Total Mark is : " + total_marks + "/500");
        System.out.println("My Average Mark is : " + total_marks/5 + "/100");
        
        inp.close();
    }
}