package basics;
class variables{
    public static void main(String[] args) {
        int a = 5;
        System.out.print(a+ "\n");
        
        String name = "vithun\n";
        System.out.print(name);

        double pi = 3.14;
        System.out.print(pi+"\n");

        float pi2 = 3.142F;
        System.out.print(pi2+"\n");

        long long_int = 33988989489L;
        System.out.print(long_int+"\n");

        boolean bool = true;
        System.out.print(bool+"\n");

        char character = 'V';
        System.out.print(character+"\n");

        int num1 = 34;
        int num2 = 5388;
        int num3 = 8989389;
        int ans = num1+num2+num3;

        System.out.print("The Addition of all 3 numbers :" + ans);
    }
}



// Variables and Datatypes in Java 


// Variables = Variables are Cointainers That will help you to store the data


// Variables Declarations rules:

// 1) no two Variables should have same name 
// 2) Cannot be a Java keyword or reserved word like int, main,..etc..,
// 3) Case-sensitive      eg: age and Age are different variables.
// 4) No spaces allowed      eg: total amount(Invalid) use totalAmount
// 5) Variables must start with a letter, underscore (_), or dollar sign ($)


// Datatypes = A data type tells Java what kind of value a variable can store.


// Two Types of data Types


// Primitive data types:

// 1) byte - (-128 to 127) [2^7 to 2^7-1]
// 2) short - (-32768 to 32677) [ 2^15 to 2^15 -1]
// 3) int - (-2147483648 to 2147483647 )[2^31 to 2^31 -1]
// 4) long - (-9223372036854775808 to  9223372036854775807 )[2^63 to 2^63 -1]
// 5) float - after decimal can store upto 6 digits (10.67794f) here f is compulsory without this it will show error 
//            if we have more than 6 digits after decimal float will round off to 6 digits
// 6) double - after decimal can store upto 15 digits
// 7) boolean - (true or false)
// 8) char - It represents only one character    

// Non-Primitive data Types:

// 1) String
// 2) Array
// 3) Class and Objects



// Most Common Datatypes are :

// int - it represents Integer  (eg: int a = 4) range from -2,147,483,648 to 2,147,483,647
// long - it also represents integer but above that range of int and at the end we need to put L  (eg: long a = 898938989389L)
// double - it represents Decimal number (eg:double b = 3.14)
// char - It stores a single character
// String - it represents string   (eg:string name = "Vithun")
// boolean - it represents boolean values like (true or false )