package basics;
import java.util.Arrays;

public class string {
    public static void main(String[] args) {

        String str = "This is a Sentence";

        // To Find a Length of String
        System.out.println("Length : " + str.length());// 19 (all characters and whitespace also)

        // Access the Particular Character
        System.out.println("CharAt : " + str.charAt(5)); // i

        // Create a substring
        System.out.println("Substring : " + str.substring(4, 9)); // " is a"
        // (4 to 8 index only it will take the endindex it wont add )

        // To Convert all the characters to Upper and Lower Case
        System.out.println("Lower-case : " + str.toLowerCase()); // this is a sentence
        System.out.println("Upper-case : " + str.toUpperCase()); // THIS IS A SENTENCE

        // Check the Sentence contains a particular word or character
        System.out.println("Contains : " + str.contains(" s"));// false (its a case sensitive)
        System.out.println("Contains : " + str.contains(" S"));// true (its a case sensitive)

        // Startswith and Endswith
        System.out.println("Startswith T : " + str.startsWith("T"));// true
        System.out.println("Startswith M : " + str.startsWith("M"));// False

        System.out.println("Endswith T : " + str.endsWith("e"));// true
        System.out.println("Endswith M : " + str.endsWith(" "));// False

        // Find the Index of character

        System.out.println("Index : " + str.indexOf("h")); // 1
        System.out.println("Index : " + str.lastIndexOf("e")); // 17

        // Trim the Whitespace in the starting and ending of the sentence
        String myname = "    Vithun";
        System.out.println("without Trim : " + myname); // " Vithun"
        System.out.println("with Trim : " + myname.trim());// "Vithun"

        // Replace
        System.out.println("Replace : " + myname.trim().replace('v', 'M')); // Vithun (Case Sensitive)
        System.out.println("Replace : " + myname.trim().replace('V', 'M')); // Mithun

        // Check wheather the Sting is Empty or not
        String dept = " ";
        String dept2 = "";
        System.out.println("Empty : " + dept.isEmpty()); // false
        System.out.println("Empty : " + dept2.isEmpty()); // true
        // (So it will check the character if it whitespace also it will show false
        // only)

        // Check wheather is has characters or not
        String sec = "   ";
        String sec2 = "C - core";
        System.out.println("Blank : " + sec.isBlank()); // true
        System.out.println("Blank : " + sec2.isBlank()); // false

        // Here is will check the based on the characters present it wont consider
        // whitespace

        // Split()
        String[] splitEle = str.split(" "); // Now it will have like ["This" , "is" , "a" ,"sentence"]
        System.out.println("Split : " + Arrays.toString(splitEle));
        // So its a array now display how you will display an array

        // Character Array
        char[] charArray = str.toCharArray(); // Now it will have like [T, h, i, s, , i, s, , a, , S, e, n, t, e, n, c,
                                              // e]
        System.out.println("Character Array : " + Arrays.toString(charArray));

        
    int a = 20;
    String name = String.valueOf(a);
    System.err.println(name);
    }
}



// Character.isLetter(ch)
// Character.isDigit(ch)
// Character.isLetterOrDigit(ch)
// Character.isLowerCase(ch)
// Character.isUpperCase(ch)
// Character.isWhitespace(ch)