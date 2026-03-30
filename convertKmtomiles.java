import java.util.Scanner;
public class convertKmtomiles{
    public static void main(String[] args){
        System.out.println("enter in km: ");
        Scanner sc = new Scanner(System.in);
        float km = sc.nextFloat();
        float miles = km * 0.6f;
        System.out.println("in miles: " + miles);
    }

}
