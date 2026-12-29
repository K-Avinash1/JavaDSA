// String Methods and Basics

/*public class Strings {
    public static void main(String[] args) {

        String str = "Manvantar";
        String name = "MANVANTAR";

        System.out.println(str.length()); // length of the string
        System.out.println(name.charAt(0)); // print the character at ith index
        System.out.println(str.equals(name)); // compares two strings
        System.out.println(str.equalsIgnoreCase(name)); // compares two strings while ignoring the case

        //empty() -> length = 0;
        //blank() -> empty or only spaces
        String str1 = "  ";
        System.out.println(str1.length());
        System.out.println(str1.isBlank());
        System.out.println(str1.isEmpty());

        // trim() - removes the leading and trailing spaces of the string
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

        // SubString()
        String st3 = "Learning DSA in Java";
        System.out.println(st3.substring(2,10));
        System.out.println(st3.substring(2));
        System.out.println(st3.subSequence(2,10));

        // contains()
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

        //toCharArray() -- coverts a string to an character array where you can access it's characters as array elements
        String st7 = "DSA";
        char[] cr = st7.toCharArray();
        for(int i = 0; i < st7.length(); i++) {
            System.out.print(cr[i]);
        }
        System.out.println();

        //split() separate the words based on a special character or delimiter
        String st8 = "I, am, learning, DSA";
        String[] cr2 = st8.split(",");
        for(String word : cr2) {
            System.out.println(word);
        }

        //replace() -- replaces and old character of string with new one
        String name1 = "CSA";
        name1 = name1.replace('C','D');
        System.out.println(name1);
    }
}*/


// 1.print each character of string
/*public class Strings {
    static void printCharacter(String str) {
        for(int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
    }
    public static void main(String[] args) {
        String str = new String("Avinash");
        printCharacter(str);
    }
}*/

// 2.count the length of the string without the length() function
/*public  class Strings {
    static int printLength(String str) {
        int count = 0;
        for(int i = 0; i < str.length(); i++) {
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        String str = " Avinash ";
        int length = printLength(str);
        System.out.println("The length of string is : " + length);
    }
}*/

// 3.count vowels in a string
/*public class Strings {
    static int countVowels(String str) {
        int count = 0;
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == 'A' || ch == 'a' ||
                ch == 'E' || ch == 'e'||
                ch == 'I' || ch == 'i' ||
                ch == 'O' || ch == 'o'
                || ch == 'U' || ch == 'u')  {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "Learning DSA in java";
        int count = countVowels(str);
        System.out.println("No. of vowels in str is : " + count);
    }
}*/

//4.reverse a string by storing in new variable
/*public class Strings {
    static String reverseString(String str) {
        String reverse = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            reverse += ch;
        }
        return reverse;
    }
    public static void main(String[] args) {
        String str = "Avinash";
        System.out.println(reverseString(str));
    }
}*/

//5. check the string is palindrome or not
/*public class Strings {
    static boolean checkPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;
        while(start < end) {
            if(str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "car";
        if(checkPalindrome(str)) {
            System.out.println("String is palindrome");
        } else {
            System.out.println("String is not palindrome");
        }
    }
}*/

// String and StringBuilder

/*public class Strings {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");
        System.out.println(str);
        str.append(" Java");  // append()
        System.out.println(str);

        StringBuilder sb = new StringBuilder("Helo");
        System.out.println(sb);
        sb.insert(2,'l');  // insert()
        System.out.println(sb);

        sb.delete(1, 3);
        System.out.println(sb); // delete() - delete sequence of characters
        sb.deleteCharAt(1);  // deleteCharAt() -- delete the character at given index
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);  // reverse()

        String st10 = sb.toString();
        System.out.println(st10);  // toString() converts the stringBuilder to string
    }
}*/

// 1.count consonants in a string
/*public class Strings {
    static int countConsonants(String str) {
        int count = 0;
        for(int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if(ch >= 'a' && ch <= 'z') {
                if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "Hello java";
        System.out.print(countConsonants(str));
    }
}*/

// 2.convert string to uppercase
/*public class Strings {
    static String toUppercase(String str) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);
            }
            sb.append(ch);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "avinasH";
        System.out.println(toUppercase(str));
    }
}*/

// 3.count the frequency of character
/*public class Strings {
    static int countFreq(String str, char target) {
        int count = 0;
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == target) {  // if(String.valueOf(str.charAt(i)).equals(target))
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "Programming";
        char target = 'm';
        System.out.println(countFreq(str, target));
    }
}*/

// 4.remove spaces from the string
/*public class Strings {
    static String removeSpace(String str) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch != ' ') {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "My name is Avinash";
        System.out.println(removeSpace(str));
    }
}*/

// 5.Check if the string contains only digits
/*public class Strings {
    static boolean onlyDigits(String str) {
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch < '0' || ch > '9') {
                return false;
            }
        }
        return !str.isEmpty();
    }

    public static void main(String[] args) {
        String str = "123A56";
        System.out.println(onlyDigits(str));
    }
}*/

// 6.count the number of words in a string
public class Strings {
    static int countWords(String str) {
        str = str.trim();
        if(str.isEmpty()) {
            return 0;
        }
        int count = 1;
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "  I am Avinash  ";
        System.out.println(countWords(str));
    }
}