// String Methods and Basics

public class Strings {
    public static void main(String[] args) {

        String str = "Manvantar";
        String name = "MANVANTAR";

        System.out.println(str.length()); // length of the string
        System.out.println(name.charAt(0)); // print the character at ith index
        System.out.println(str.equals(name)); // compares two strings
        System.out.println(str.equalsIgnoreCase(name)); // compares two strings while ignoring the case

        //empty -> length = 0;
        //blank -> empty or only spaces
        String str1 = "  ";
        System.out.println(str1.length());
        System.out.println(str1.isBlank());
        System.out.println(str1.isEmpty());

        // trim - removes the leading and trailing spaces of the string
        String st1 = "  Rod   ";
        System.out.println(st1);
        System.out.println(st1.length());
        st1 = st1.trim();
        System.out.println(st1);
        System.out.println(st1.length());

        //.toUpperCase() and .toLowerCase()
        String st2 = "AviNasH";
        System.out.println(st2.toLowerCase());
        System.out.println(st2.toUpperCase());

        // SubString
        String st3 = "Learning DSA in Java";
        System.out.println(st3.substring(2,10));
        System.out.println(st3.substring(2));
        System.out.println(st3.subSequence(2,10));
        // contains
        String st4 = "I am Learning DSA";
        System.out.println(st4.contains("DSA"));
        //valueOf()
        int num = 5324;
        String st5 = String.valueOf(num);
        System.out.println(num + 1);
        System.out.println(st5 + 1);
        //startsWith() and endsWith()
        String st6 = "My name is DSA";
        System.out.println(st6.startsWith("My"));
        System.out.println(st6.endsWith("DSA"));
    }
}
