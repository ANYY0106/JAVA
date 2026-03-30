import java.util.*;
public class stringMethods{
    public static void main(String[] args){
        String name  = "Anandita";
        int value = name.length();
        System.out.println(value);
        String lower = name.toLowerCase();
        System.out.println(lower);
        String upper = name.toUpperCase();
        System.out.println(upper);
        String nonTrim = "      anyyy      ";
        System.out.println(nonTrim);
        String trimmed = nonTrim.trim();
        System.out.println(trimmed);
        String substringg = name.substring(4);
        System.out.println(substringg);
        String newName = name.substring(2,5);
        System.out.println(newName);
        String replaced = name.replace('t','z');
        System.out.println(replaced);
        System.out.println(name.startsWith("An"));
        System.out.println(name.endsWith("An"));
        System.out.println(name.charAt(0));
        System.out.println(name.indexOf("An"));
        System.out.println(name.indexOf("An", 3));
        System.out.println(name.equals("Anyyy"));
        System.out.println(name.equalsIgnoreCase("anandita"));






    }
}