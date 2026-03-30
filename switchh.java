import java.util.Scanner;
public class switchh{
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int age =  sc.nextInt();
         switch(age){
            case 18: 
            System.out.println("woww you can drive");
            break;
            case 22:
                System.out.println("you got the job");
                break;
            default:
                System.out.println("enjoy your life");    
         }


    }
   

}