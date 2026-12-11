package basics;
public class string_comp {
    public static void main(String[] args) {

        // Comparing Strings
        String name = "Vithun";
        String name2 = "Vithun";

        System.out.println("Comparing 2 varible using = : " + (name == name2)); // true
        // it will show true because both the address is same

        String obj1 = new String("Vithun");
        String obj2 = new String("Vithun");

        System.out.println("Comparing 2 objects using = : " + (obj1 == obj2)); // false
        // it will show false because both the address is not same for objects it will
        // have new address for each

        String obj3 = new String("vithun");
        String obj4 = new String("Vithun");
        String name3 = "vithun";
        String name4 = "Vithun";

        System.out.println("Comparing 2 objects using equals()-case sensitive: " + obj3.equals(obj4));// false
        System.out.println("Comparing 2 variables using equals()-case sensitive: " + name3.equals(name4));// false
        // (because there is a case differnece v and V are different) So for Comparing
        // Two Strings we will use .equals()

        System.out.println("Comparing 2 objects using equals()-case insensitive: " + name3.equalsIgnoreCase(name4)); // true
        // (it will ignore the case)

    }
}

// How the memory store string values

// 1) Inside memory we have 2 things stack and heap
// 2) Strings will be stored inside the Heap
// 3) Inside Heap we have string pool so there all the strings will be stored

// STACK
// ┌─────────────────────┐
// │ │
// name ───┼───────┐ │
// │ │ │
// name2 ──┼───────┘ │
// │ │
// └─────────────────────┘
// │
// │ references
// ▼
// HEAP
// ┌─────────────────────┐
// │ String Pool │
// │ │
// │ ┌─────────────┐ │
// │ │ "Vithun" │ │
// │ └─────────────┘ │
// │ ▲ │
// │ │ │
// │ same object │
// └─────────────────────┘

// so here both the variables have same address only

// So importent concept in String Comparision

// 1) if we use == for comparing the Primitive data types like comparing integer, double or char means
// we can use this and it will compare the content inside the variable

// 2) In Non Primitive Datatype it will not compare the content inside the variable it will comapare the 
// address of the variable so for string Comparision we will use  .equals()