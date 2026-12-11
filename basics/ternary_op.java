package basics;
import java.util.Scanner;

public class ternary_op {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Any Number : ");
        int num = inp.nextInt();

        String res = (num%2==0)? "Even Number": "Odd Number";
        System.out.print(res);
        inp.close();
      
    }
}

// Ternary Operator

// It is used when the input Condition is very small
// It is same as the if- else but in one line we can complete the entire
// condition and statements

// syntax:

// (condition) ? executeIfTrue : executeIfFalse ;


// here System.out.print cant be put in the condition we can only able to check the condition and 
// assign the value to the variable and use that;