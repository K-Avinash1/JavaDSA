public class Methods {
    // call by value function.
    static void solve(int num) {
        System.out.println("Inside solve : " + num);
        num *= 10;
        System.out.println("Inside solve : " + num);
    }
    //static int value = 2;
    static void printMultiply() {
        // scope of a variable.
        int value = 2;
        for(int i = 1; i <= 10; i++) {
            System.out.println(2*i);
        }
    }
    //1.
    static void printWelcomeMessage() {
        System.out.println("Welcome to my GitHub Profile");
        System.out.println("Thanks for visiting");
    }
    //2.
    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
    //3.
    static boolean isEven(int num) {
        if(num % 2 == 0) {
            System.out.println("yes " + num + " is even number ");
            return true;
        }
        else {
            return false;
        }
    }
    //4.
    static int getMaximum(int a , int b) {
//        int max = a;
//        if(b > a) {
//            max = b;
//        }
        return Math.max(a,b);
    }
    //5.
    static double calculatePercentage(int obtained, int total) {
        double percentage = (obtained * 100) / total;
        return percentage;
    }
    //6.
    static void display(int num) {
        System.out.println("Integer : " + num);
    }
    static void display(String str) {
        System.out.println("String : " + str);
    }
    //7.
    static void updateValue(int x) {
        System.out.println("Value of x in update method : " + x);
        x += 10;
        System.out.println("Updated value of x in update method : " + x);
    }
    public static void main(String[] args) {
//        int num = 5;
//        System.out.println("Inside main : " + num);
//        solve(num);
//        System.out.println("Inside main : " + num);
        //System.out.println(value);
        //printMultiply();
        //1.
        //printWelcomeMessage();
        //2.
        //System.out.println("Sum of two numbers is : " + add(10,20));
        //3.
//        boolean check = isEven(10);
//        System.out.println(check);
        //4.
        //System.out.println(getMaximum(10,21));
        //5.
//        double percentge = calculatePercentage(400, 500);
//        System.out.println(percentge);
        //6.
//        display(10);
//        display("Java DSA");
        //7.
//        int x = 10;
//        System.out.println("The value of x in main method : " + x);
//        updateValue(x);
//        System.out.println("The values of x in main method after the call of upadteValue() method : " + x);
    }
}
