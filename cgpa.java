import java.util.Scanner;
public class cgpa{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter mark1: ");
        float a = sc.nextFloat();
         System.out.println("enter mark2: ");
          float b = sc.nextFloat();
           System.out.println("enter mark3: ");
           float c = sc.nextFloat();
           float sum = a+b+c;
           float cgpa = sum/30;
           System.out.println("cgpa: " +cgpa);


    }
}