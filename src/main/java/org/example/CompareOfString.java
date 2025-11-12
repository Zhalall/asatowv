package org.example;

public class CompareOfString {
    static void main(String[] args) {
        String string= "IEMIT";
        String string1= "IEMIT";
        String string2= "Iemit";
        boolean compare = string.equals(string1);
        System.out.println(compare);
        boolean compare2 = string1.equals(string2);
        System.out.println(compare2);
        boolean compare3 = string.equals(string2);
        System.out.println(compare3);


    }
}
