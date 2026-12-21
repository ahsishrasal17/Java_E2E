package org.ashish.learning.DataStructure.String;

public class StringMethods {

    static void main() {

        String name = "Ashish";
        String name2 = "Ashish";
        String name3 = "Pratik";
        String name4 = "ashish";

        int length = name.length();
        System.out.println("String length is: " + length);

        String lower = name.toLowerCase();
        System.out.println("LowerCase String: " + lower);

        String upper = name.toUpperCase();
        System.out.println("UpperCase String: " + upper);

        char c = name.charAt(2);
        System.out.println("Character at index 2 is: " + c);
        System.out.println("Character at last index is: " + name.charAt(length - 1));

        System.out.println("Reference equality check: " + ":" + name == name2);
        System.out.println("Check String equality: " + name.equals(name2));
        System.out.println("Check String equality: " + name.equals(name3));
        System.out.println("Check String equality: " + name.equals(name4));
        System.out.println("Check String equality: " + name.equalsIgnoreCase(name4));

        String str1 = "remote";
        String str2 = "ramote";
        System.out.println('e' + 0);
        System.out.println('a' + 0);
        System.out.println(str1.compareTo(str2));

        String str3 = "Apple";
        String str4 = "apple";
        System.out.println(str3.compareToIgnoreCase(str4));

        String str5 = "abc";
        String str6 = "abcde";
        System.out.println(str5.compareTo(str6));

        System.out.println("java".compareTo("jav"));
        System.out.println("hello".compareTo("help"));
        System.out.println("Zebra".compareTo("apple"));

        String myName  = "Ashish Rasal";
        System.out.println(myName.substring(4));
        System.out.println(myName.substring(3,8));

        String space = "  Ashish Rasal   ";
        System.out.println(space.trim());
        System.out.println(space.strip());
        System.out.println(space.stripTrailing());
        System.out.println(space.replaceAll("\\s+",""));


        String replace = "  Ashish   Rasal     Infosys  ";
        System.out.println(replace.trim().replaceAll("\\s+"," "));

        String myName2 = "Ashish Rasal";
        System.out.println(myName2.replace("Rasal", "Pratik"));

        System.out.println(myName2.contains("Ras"));
        System.out.println(myName2.startsWith("As"));
        System.out.println(myName2.endsWith("ar"));

        String empty = "";
        System.out.println(empty.isEmpty());

        System.out.println(myName2.indexOf('s'));
        System.out.println(myName2.lastIndexOf('s'));
        System.out.println(myName2.indexOf('s',2));

        int a = 10;
        String s = String.valueOf(a);
        System.out.println(s);

        String foramttedStr = String.format("My name is %s and age is %d","Ashish", 29);
        System.out.println(foramttedStr);
    }
}
