import java.util.Scanner;
public class takingInput{
    public static void main(String[] args){
        System.out.println("enter the number1: ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("enter the number 2: ");
        int b = sc.nextInt();
        int sum  = a+b;
        System.out.println("the sum of the numbers is: " + sum);
    }
}