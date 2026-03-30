import java.util.Scanner;
public class compare{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number: ");
        int a = sc.nextInt();
        System.out.println("enter a number by user: ");
        int b = sc.nextInt();
        System.out.println(b>a);
    }
}