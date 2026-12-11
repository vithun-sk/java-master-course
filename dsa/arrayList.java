package dsa;

import java.util.ArrayList;
import java.util.Collections;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        // To directly assing the values
        // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 4, 5, 6, 7, 7));

        arr.add(58);
        arr.add(78);
        arr.add(18);
        arr.add(28);

        // printing the arr
        System.out.print("After Adding the Elements : ");
        System.out.println(arr);

        // Printing using loop
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println("\n");

        // Remove element using index
        arr.remove(1);
        System.out.print("After Removing the Element : ");
        System.out.println(arr);

        // to display the element using index
        System.out.print("Element at index 1 : ");
        System.out.println(arr.get(1));

        // calculate the length of the arr
        System.out.println("Length of the ArrayList : " + arr.size());

        // Updating the array
        System.out.print("After Updating the Elements  : ");
        arr.set(1, 10);
        System.out.println(arr);

        // Searching
        if (arr.contains(18)) {
            System.out.print("18 is Present in the ArrayList");
        }
        
        System.out.print("Is arr is Empty ? : ");
        System.out.println(arr.isEmpty());
        // Using Collections

        // Adding Multiple Elements
        Collections.addAll(arr, 89, 28, 88);
        System.out.print("Adding Multiple Elements : ");
        System.out.println(arr);

        // Sort the elements
        Collections.sort(arr);
        System.out.print("After Sorting : ");
        System.out.println(arr);

        // Remove Everything
        arr.clear();
        System.out.print("After Removing : ");
        System.out.println(arr);

        // Checking is it empty
        System.out.print("Is arr is Empty ? : ");
        System.out.println(arr.isEmpty());
    }
}

// ArrayList is similar to Array in c++

// to declare a ArrayList => ArrayList<Integer> arr = new arrayList<>()

// add(x)	                      - Add element
// add(index, x)	              - Insert at index
// get(index)	                  - Get element
// set(index, x)	              - Update element
// remove(index)	              - Remove by index
// remove(Integer.valueOf(x))	  - Remove by value
// contains(x)	                  - Check if exists
// size()	                      - Number of elements
// isEmpty()	                  - Check empty
// clear()	                      - Remove everything
// indexOf(x)	                  - Find first index
// lastIndexOf(x)	              - Find last index
