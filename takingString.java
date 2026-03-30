import java.util.Scanner;
public class takingString{
    public static void main(String[] args){
        System.out.println("enter the string: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println("The string is: " + str);
          sc.nextLine();
        System.out.println("Enter the line: ");
        String line = sc.nextLine();
        System.out.println("The line is: " + line);
    
    }

}