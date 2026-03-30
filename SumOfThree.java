import java.util.Scanner;
public class SumOfThree{
    public static void main(String[] args){
        System.out.println("enter the num1:");
        Scanner sc = new Scanner(System.in);
        float num1 = sc.nextFloat();
        System.out.println("enter the num2:");
        float num2 = sc.nextFloat();
        System.out.println("enter the num3:");
        float num3 = sc.nextFloat();
        float sum = num1+num2+num3;
        System.out.println("the sum of the numbers is: " + sum);
    }
}