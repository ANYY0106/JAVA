import java.util.Scanner;
public class replaceWord{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String line = "Dear <|name|>, thanks a lot! ";
        String name = sc.next();
        String replaced = line.replace("<|name|>" , name);
        System.out.println(replaced);
}
}
