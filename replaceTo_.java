import java.util.Scanner;
public class replaceTo_{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String replacedLine = line.replace(" ","_");
        System.out.println(replacedLine);
    }
}