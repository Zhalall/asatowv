package org.example;

public class IndexOfString {
    static void main(String[] args) {
        String str = "java";
        int indexof = str.indexOf('v');
        System.out.println("The index of 'v' is : "+ indexof);

        int indexoffirstA = str.indexOf('a'+1);
        System.out.println("the index of second 'A' equals to :" + indexoffirstA);

        int indexofsecondA = str.indexOf('a'+1);
        System.out.println("the index of second 'A' equals to :" + indexofsecondA);

    }
}

