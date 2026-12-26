// Calculating Percentage of 5 subjects marks.
/*import java.util.Scanner;
public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;

        System.out.println("Enter the marks for 5 subjects (0 - 100)");

        for(int i = 0; i < 5; i++) {
            System.out.print("Enter the marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            if(marks[i] < 0 || marks[i] > 100 ) {
                System.out.println("The entered marks are not valid! Please enter again");
                i--;
                continue;
            }
            total += marks[i];
        }
        double percentage = (total * 100.0)/500;
        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
} */
// Convert Uppercase character to Lowercase or Vice Versa.
/*import java.util.*;
public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Character : ");
        char ch = sc.next().charAt(0);  // char ch = sc.next().charAt(0);

        char lower = Character.toLowerCase(ch); // char upper = Character.toUpperCase(ch);

        System.out.println(lower);  //System.out.println(upper);

        sc.close();
    }
} */
// Convert Uppercase string to Lowercase or vice versa
/*import java.util.*;
public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string : ");
        String str = sc.nextLine();

        String upper = str.toUpperCase(); // String lower = str.toLowerCase();

        System.out.println("Uppercase String : " + upper); // System.out.println("Uppercase String : " + lower);

        sc.close();
    }
} */
// Take 5 sub marks and calculate % of best 4
/*import java.util.*;
public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int least = 100;
        int total = 0;

        for(int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " : ");
            marks[i] = sc.nextInt();

            if(marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Makrs !! Enter Again ");
                i--;
                continue;
            }

            total += marks[i];

            if(marks[i] < least) {
                least = marks[i];
            }
        }

        int bestFourTotal = total - least;
        double percentage = (bestFourTotal / 400.0)*100;

        System.out.println("\nLeast Marks : " + least);
        System.out.println("Best 4 Total = " + bestFourTotal);
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
} */
