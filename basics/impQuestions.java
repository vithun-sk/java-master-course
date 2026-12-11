package basics;

import java.util.Scanner;

public class impQuestions {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
    int count = inp.nextInt();

    // Fibonacci Series
    int a = 0;
    int b = 1;
    int currCount = 1;
    if(count == 0)
    {
        System.out.print(a);
        return;
    }
    if(count==1)
    {
        System.out.print(b);
        return;
    }

    while(currCount <= count ){
        int temp = a+b;
        a = b;
        b = temp;
        currCount++;
    }

    System.out.print(a);
    }
}
