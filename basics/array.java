package basics;

import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args) {

        // int[] arr = { 1, 2, 3, 4, 5, 6 };
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // sum += arr[i];
        // }
        // System.out.println("Total Sum : " + sum);

        Scanner inp = new Scanner(System.in);

        System.out.print("Enter the Length of the Array : ");
        int len = inp.nextInt();

        int[] arr = new int[len]; // declaring an array object

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter Number " + (i + 1) + " : ");
            arr[i] = inp.nextInt();
            sum += arr[i];
        }

        System.out.println("Total Sum : " + sum);
        inp.close();

        // Using Arrays.toString()
        System.out.println("Array : " + Arrays.toString(arr));
        // Sorting an array
        Arrays.sort(arr);
        // Using Loop
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
        // coping an array
        int[] newArr = Arrays.copyOf(arr, len);
        System.out.println("copy Array : " + Arrays.toString(newArr));

        // Comparing an array
        System.out.print(Arrays.equals(arr, newArr)); // true

        // Fill the array
        int[] arr2 = new int[3];
        Arrays.fill(arr2, 10);
        System.out.println("Array : " + Arrays.toString(arr2));


        // Merging 2 arrays 
        int[] nums1 = {1,5,2,4,0,0,0,0};
        int m = 4;
        int[] nums2 = {9,7,3,4};
        int[] ansArr = new int[m +nums2.length];

        System.arraycopy(nums1 ,0 , ansArr , 0 , m );
        System.arraycopy(nums2 ,0, ansArr , m , nums2.length );

        Arrays.sort(ansArr);

        for(int i = 0 ; i< ansArr.length ; i++){
            nums1[i] = ansArr[i]; 
        }

        System.out.print(Arrays.toString(ansArr));

        // System.arraycopy(                  - Used to merge to Arrays
        //         sourceArray,
        //         whereToStartInSource,
        //         destinationArray,
        //         whereToStartInDestination,
        //         howManyElements);

    }
}

// 2D Array
// public class challenge3 {
// public static void main(String[] args) {

// int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
// System.out.print("Matrix \n");
// for (int i = 0; i < arr.length; i++) {

// for (int j = 0; j < arr[i].length; j++) {
// System.out.print(arr[i][j] + " ");
// }
// System.out.print("\n");
// }

// }
// }

// Array

// Array is used to store multiple values with same datatype
// The elements can be accessed using index values
// Index value is always start from 0

// Important

// To Display the array we need to you

// Arrays.toString(arr) => So basically it will convert the entire array into
// string and it will display it
// Use For loop to diaplay all the elements