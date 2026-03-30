import java.util.Scanner;
public class cbseCal{
    public static void main(String[] args){
        System.out.println("enter marks1: ");
        Scanner sc = new Scanner(System.in);
        float marks1 = sc.nextFloat();
        System.out.println("enter marks2: ");
        float marks2 = sc.nextFloat();
        System.out.println("enter marks3: ");
        float marks3 = sc.nextFloat();
        System.out.println("enter marks4: ");
        float marks4 = sc.nextFloat();
        System.out.println("enter marks5: ");
        float marks5 = sc.nextFloat();
        float total = marks1+marks2+marks3+marks4+marks5;
        System.out.println("the total marks is: " + total);
        float percentage = (total/500)*100;
        System.out.println("the percentage is: " + percentage);
        
    }
}