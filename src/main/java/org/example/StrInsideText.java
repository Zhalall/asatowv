package org.example;

public class StrInsideText {
    static void main(String[] args) {
        String str1 = "one two and lets do";
        String str2 = "one";
        String str3 = "four";

        boolean check = str1.contains(str2);
        System.out.println(check);

        boolean check2 = str1.contains(str3);
        System.out.println(check2);

    }
}