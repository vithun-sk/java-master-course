package dsa;

// import java.util.Collections;
// import java.util.HashSet;
// import java.util.Set;
import java.util.*;


public class set {
    public static void main(String[] args) {
        // HashSet<Integer> st= new HashSet<>(); (Both are correct and both will work
        // but the second one is the most commonly use method)


        //To Directly assing the values but without containing Duplicates
        // Set<Integer> st = Set.of(1,4,5,7,75);  

        // Set<Integer> set = new TreeSet<>(); // It will sort in ascending order
        // Set<Integer> set = new LinkedHashSet<>(); // Maintain the insertion order
        Set<Integer> arr= new HashSet<Integer>(); // order is not maintained 
        
        arr.add(58);
        arr.add(78);
        arr.add(18);
        arr.add(28);

        // printing the set
        System.out.print("After Adding the Elements : ");
        System.out.println(arr);

        // Remove element
        arr.remove(58);
        System.out.print("After Removing the Element : ");
        System.out.println(arr);


        // calculate the length of the Set
        System.out.println("Length of the Set : " + arr.size());

        // Searching
        if (arr.contains(18)) {
            System.out.println("18 is Present in the Set");
        }
        
        System.out.print("Is arr is Empty ? : ");
        System.out.println(arr.isEmpty());

        // Using Collections

        // Adding Multiple Elements
        Collections.addAll(arr, 89, 28, 88);
        System.out.print("Adding Multiple Elements : ");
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


// Set

// So basically it is similar to ArrayList but it doesnt allow Duplicates

// Like ArrayList we dont have index to access only way we can use enhanced for loop to access each element
// the only think we can able to check wheather the element is present in the set or not 


// and the order is not gurantee

// Sorting also not possible in set but if we are using Treeset means its possible 
// or else convert the set into ArrayList




// set.add()      - Add the element (it will skip the Duplicates)
// set.remove()   - Remove the Element
// set.size()     - Size of the Set 
// set.isEmpty()  - Check wheather the set is Empty 
// set.clear()    - It will delete all the elements in the set


// To iterate through each element 

// for (int num : set) {
//     System.out.println(num);
// }


// convert Set into Integer Array  - Integer[] arr = set.toArray(new Integer[0])


// set.removeAll()   -  remove another collection
// set.containsAll() -  check whether all elements exist
// set.addAll()      -  Add all elements from another set
// set.retainAll()   -  keep only common elements





// Important Tree Set Functions 

// first()     - first element of the set
// last()      - last element of the set
// lower(30)   - element less than 30 present in the Set
// higher(30)  - element higher than 30 present in the Set
// floor(35)   - returns the first lowest element in the Set than 35 
// ceiling(35) - returns the first highest element in the Set than 


// set.pollFirst()   - It will remove the smallest element from the Set 
// set.pollLast()   - It will remove the largest element from the Set 
