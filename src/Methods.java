public class Methods {
    // call by value function.
    static void solve(int num) {
        System.out.println("Inside solve : " + num);
        num *= 10;
        System.out.println("Inside soleve : " + num);
    }

    public static void main(String[] args) {
        int num = 5;
        System.out.println("Inside main : " + num);
        solve(num);
        System.out.println("Inside main : " + num);
    }
}
