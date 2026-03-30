import java.util.Scanner;
public class stringToLower{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String Lowername = name.toLowerCase();
        System.out.println(Lowername);
    }
}