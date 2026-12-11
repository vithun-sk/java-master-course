package basics;
// 1) Get a input for variable a and b and pritn the number from a to b

// import java.util.Scanner;

// public class challenge3 {
//     public static void main(String[] args) {
//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter the Starting number : ");
//         int a = inp.nextInt();
//         System.out.print("Enter the Ending number : ");
//         int b = inp.nextInt();
//         inp.close();

//         for (int i = a; i <= b; i++) {
//             System.out.println(i);
//         }

//     }
// }

// 2) Print even number between 1 to 10 Using for loop and if else

// public class challenge3 {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 10; i++) {
//             if (i % 2 == 0) {
//                 System.out.println(i);
//             }
//         }

//     }
// }

// 3) Count even number and Odd number between 1 to 10 Using for loop and if else

// public class challenge3 {
//     public static void main(String[] args) {
//         int count_evn = 0;
//         int count_odd = 0;
//         for (int i = 1; i <= 10; i++) {
//             if (i % 2 != 0) {
//                 count_evn++;
//             }else{
//                 count_odd++;
//             }
//         }
//         System.out.println("Even Count : " +count_evn);
//         System.out.println("Odd Count : " +count_odd);

//     }
// }

// 4) Print the numbers Which are divisible by both 3 and 5 Range 1 to 100

// public class challenge3 {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 100; i++) {
//             if (i % 3 == 0 && i%5 ==0) {
//                 System.out.println(i);
//             }
//         }
//     }
// }

// 5) Get Input for 5 numbers Using Array and for loop

// import java.util.Arrays;
// import java.util.Scanner;

// public class challenge3 {
//     public static void main(String[] args) {

//         Scanner inp = new Scanner(System.in);
//         int[] arr = new int[5];

//         for (int i = 0; i < 5; i++) {
//             System.out.print("Enter the Number " + (i + 1) + " : ");
//             arr[i] = inp.nextInt();
//         }

//         System.out.println(Arrays.toString(arr));

//         //Using loop 
//         System.out.print( "[ ");
//         for (int i = 0; i < arr.length; i++) {
//           System.out.print(arr[i] + " ");
//         }
//          System.out.print( "]");

//         inp.close();
//     }
// }

// 6) Print tables

// import java.util.Scanner;
// public class challenge3 {
//     public static void main(String[] args) {

//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter the table : ");
//         int table = inp.nextInt();
//         System.out.print("Enter the no of Rows  : ");
//         int rows = inp.nextInt();

//         for (int i = 1; i <= rows; i++) {
//             System.out.println(i + " X " + table + " = " + (table * i));
//         }
//         inp.close();
//     }
// }

// 7) Get a input size of an array , Get input for each element in an array , Find and print middle element in an array

// import java.util.Scanner;
// public class challenge3 {
//     public static void main(String[] args) {

//         Scanner inp = new Scanner(System.in);
//         System.out.print("Enter the Size of the Array : ");
//         int size = inp.nextInt();

//         int[] arr = new int[size];

//         for (int i = 0; i < size; i++) {
//             System.out.print("Enter the Number "+ (i+1) +" : ");
//             arr[i] = inp.nextInt();
//         }
//         int start = 0 ;
//         int end = size -1;
//         int mid = start + (end - start) / 2; 
//         System.out.print("Middle Element : " + arr[mid]);
//         inp.close();
//     }
// }

// 8) 2D Array

public class challenge3 {
    public static void main(String[] args) {

        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.print("Matrix \n");
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.print("\n");
        }

    }
}

