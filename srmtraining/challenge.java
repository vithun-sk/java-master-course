package srmtraining;

import java.util.Scanner;

public class challenge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Any Number : ");
        int inp = sc.nextInt();
        int sum = 0;

            while (inp > 0) {
                int rem = inp % 10;
                sum += rem;
                int divisor = inp / 10; 
                inp = divisor;
                if(sum > 9 && inp == 0 ){
                    inp = sum ;
                    sum =  0;
                }
            }
        System.out.print("The Answer : " + sum);

        sc.close();
    }
}

// public class challenge {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter First Dollar : ");
//         int dol1 = sc.nextInt();
//         System.out.print("Enter Second Dollar : ");
//         int dol2 = sc.nextInt();
//         System.out.print("Enter First Cents : ");
//         int cent1 = sc.nextInt();
//         System.out.print("Enter Second Cents : ");
//         int cent2 = sc.nextInt();
//         int dollars = dol1 + dol2;
//         int cents = cent1 + cent2;

//         dollars += cents /100;
//         cents = cents%100;

//         System.out.println("Total Dollars : " + dollars);
//         System.out.println("Total Cents : " + cents);

//         sc.close();
//     }
// }

// public class challenge {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter Any Number: ");
//         int num = sc.nextInt();
//         boolean prime = false;

//         for (int i = 2; i < num / 2; i++) {
//             if (num % i == 0) {
//                 prime = false;
//                 break;
//             }
//             prime= true;
//         }

//         if (prime) {
//             System.out.print("It is a Prime");
//         } else {
//             System.out.print("It is not a Prime");
//         }

//         sc.close();
//     }
// }
