package basics;
import java.util.Scanner;

public class input {
    public static void main(String[] args){
        Scanner name = new Scanner(System.in);
        System.out.print("Enter Num 1 : ");
        int a = name.nextInt();
        System.out.print("Enter Num 2 : ");
        int b = name.nextInt();
        System.out.print("The Sum is "+ a+b);

        name.close();

    }
}




// User Input 


// System.out.print = it will print the output continusouly
// System.out.println = It also print the output but if new print is come means it will move to the new line



// System.out.print

// System = here System is used to access the terminal (remember like this )
// and this is imported from java.lang.System (defaultly)

// out.print = it means dispaly something


// System.in

// System = here it used to access the the terminal

// in = get a input from the User




// To get the Input we will use Scanner 

// The general Syntax :

// Scanner name = new Scanner(System.in);
//int a = name.nextInt();



// first we are using a Scanner it is an Object used to get input from the terminal 
// and in next line we are saying the input is this Datatype and store this is variable

// int - nextInt()
// long - nextLong()
// double - nextDouble()
// boolean - nextBoolean()
// One-word String - next()
// whole String(a complete sentance) - nextLine()
// char - next().charAt(0)


// If we are using Scanner we have to close the that Scanner at the end of program