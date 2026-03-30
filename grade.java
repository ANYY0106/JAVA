import java.util.*;
public class grade{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the grade: ");
        char grade = sc.next().charAt(0);
        
        grade = (char)(grade+8);
        System.out.println("After encrypting: " + grade);
        grade= (char)(grade - 8);

        System.out.println("After decrypting: " + grade);


    }
}