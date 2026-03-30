import java.util.*;
public class operators{
    public static void main(String[] args){
        System.out.println("enter the num1: ");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.println("enter the num2: ");
        int num2 = sc.nextInt();
        int sum = num1+num2;
        System.out.println("the sum of the numbers is: " + sum);
        int sub  = num1-num2;
        System.out.println("the difference of the numbers is: " + sub);
        int mul = num1*num2;
        System.out.println("the product of the numbers is: " + mul);
        int div = num1/num2;
        System.out.println("the quotient of the numbers is: " + div);
        int mod = num1%num2;
        System.out.println("the remainder of the numbers is: " + mod);
    }
}