import java.util.Scanner;
public class integerOrNot{
    public static void main(String[] args){
        System.out.println("enter the number: ");
        Scanner sc = new Scanner(System.in);
        boolean b = sc.hasNextInt();
        System.out.println(b);
    }
}