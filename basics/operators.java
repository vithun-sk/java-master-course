package basics;
public class operators {
    public static void main(String[] args) {
        int a = 20;
        int b = 30;
        int c = 40;
        
        // Arithmetic Operators
        System.out.println("Arithmetic Operators\n");
        System.out.println("Add : " + (a + b));
        System.out.println("Sub : " + (a - b));
        System.out.println("Mult : " + (a * b));
        System.out.println("Divi : " + (a / b));
        System.out.println("Mod : " + (a % b));

        // Relational Operators
        System.out.println("Relational Operators\n");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == c: " + (a == c));
        System.out.println("a != c: " + (a != c));

        // Logical Operators
        System.out.println("Logical Operators\n");
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        // Assignment Operators
        int num = 10;
        System.out.println("Assignment Operators\n");
        System.out.println("Initial: " + num);
        num += 5;
        System.out.println("After +5: " + num);
        num *= 2;
        System.out.println("After *2: " + num);
        num -= 5;
        System.out.println("After -5: " + num);
        num /= 2;
        System.out.println("After /2: " + num);
        num %= 3;
        System.out.println("After %3: " + num);

        // unary Operators
        System.out.println("Unary Operators\n");
        System.out.println("Postincrement : " + (a++));
        System.out.println("Preincrement : " + (++a));

        System.out.println("Postdecrement : " + (b--));
        System.out.println("Predecrement : " + (--b));
        // Instance Operator
        System.out.println("Instance Operators\n");
         String str = "Hello";
        System.out.println(str instanceof String); 
        Object obj = 10; 
        System.out.println(obj instanceof Integer); 
        System.out.println(obj instanceof String);  

    }
}

// 1) Arithmetic Operators -> + , - , * , / , %

// 2) Relational Operators -> == , <= , >= , != , < ,>
// (Comparision)

// 3) Logical Operators -> &&(AND) , ||(OR) , !(NOT)

// 4) Assignment Operators -> += , -= , *= , /= , %= , =

// 5) unary Operators -> ++ , --

// 6) Ternary Operators -> (Condition) ? true : false

// 7) Bitwise Operators -> << , >> , ^ , & , |

// 8) Instance Operator -> instanceof
