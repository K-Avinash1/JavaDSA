// Count Number of subArrays
/*import java.util.Scanner;
public class Solutions {
    public static int countSubarrays(int arr[]) {

        int count = 0;

        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the arrays elements");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The array is : ");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("The number of subarrays are : "+ countSubarrays(arr));
    }
}
*/
// Print the Subarrays
/*public class Solutions {
    public static void printSubarrays(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++) {
                for(int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {10,20,30};
        printSubarrays(arr);
    }
}
*/

//Count Strictly increasing subarrays
/*public class Solutions {
    public static int countIncreasing(int arr[]) {

        int currentLength = 1;
        int count = 0;

        for(int i = 1; i < arr.length; i++) {
            if(arr[i] > arr[i - 1]) {
                currentLength++;
                count += currentLength - 1;
            } else {
                currentLength = 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int arr[] = {1,4,5,3,7,9};
        System.out.println("The number of Strictly Increasing subarrays are : " + countIncreasing(arr));
    }
}
*/
// Print the length of the largest strictly increasing array
/*public class Solutions {
    public static int lengthIncreasing(int arr[]) {

        int currentLength = 1;
        int maxLength = 1;

        for(int i = 0; i < arr.length - 1; i++) {
            if(arr[i + 1] > arr[i]) {
                currentLength++;
                maxLength = Math.max(currentLength, maxLength);
            } else {
                currentLength = 1;
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] arr = {1,4,5,3,7,9};
        System.out.println("The length of largest strictly increasing subarray is : "+lengthIncreasing(arr));
    }
}
*/
//Print all increasing subarrays
