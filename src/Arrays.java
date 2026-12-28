// Maximum element of an array
//public class Arrays {
//    public static void main(String[] args) {
//        int arr[] = {1,25,26,24,38,89};
////        int max = arr[0];
//        int max = Integer.MIN_VALUE;
//        for(int i = 0; i < arr.length; i++) {
////            if(arr[i] > max) {
////                max = arr[i];
////            }
//            max = Math.max(max, arr[i]);
//        }
//        System.out.print(max);
//    }
//}

//public class Arrays {
//    public static void main(String[] args) {
//        int arr [][] = {
//                {1,2},
//                {3,4,5,6,7,8,9,10},
//                {5,6,19,56,674}
//        };
////        int colLength = arr[0].length;
//        for(int row = 0; row < arr.length; row++) {
//            int colLength = arr[row].length;// used in case of the column length varies.
//            for(int col = 0; col < colLength; col++) {
//                System.out.print(arr[row][col]);
//                if (col < colLength - 1) {
//                    System.out.print(", ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

// Jagged Array

//public class Arrays {
//    public static void main(String[] args) {
//        int arr[][] = new int[3][];
//
//        arr[0] = new int[2];
//        arr[1] = new int[3];
//        arr[2] = new int[4];
//
//        arr[0] = new int[]{1,2};
//        arr[1] = new int[]{11,34,56};
//        arr[2] = new int[]{7,8,9,12};
//
//        for(int rowIndex = 0; rowIndex < arr.length; rowIndex++) {
//            int colLength = arr[rowIndex].length;
//            for(int colIndex = 0; colIndex < colLength; colIndex++) {
//                System.out.print(arr[rowIndex][colIndex]);
//                if(colIndex < colLength - 1) {
//                    System.out.print(", ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

// Input of the 2D array

//import java.util.Scanner;
//public class Arrays {
//    public static void  main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int arr[][] = new int[3][3];
//
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                System.out.println("Input for row " + i + " column " + j);
//                arr[i][j] = sc.nextInt();
//            }
//        }
//        System.out.println();
//
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j] + " ");
//                if(j < arr[i].length - 1) {
//                    System.out.print(", ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

// Taking input of 2D array and printing it's sum.

//import java.util.Scanner;
//public class Arrays {
//    static Scanner sc = new Scanner(System.in);
//    static int sum2DArray(int arr[][]) {
//        int sum = 0;
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                sum += arr[i][j];
//            }
//        }
//        return sum;
//    }
//    static void input2DArray(int arr[][]){
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                System.out.println("Input for row " + i + " column " + j);
//                arr[i][j] = sc.nextInt();
//            }
//        }
//    }
//    static void print2DArray(int arr[][]) {
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j]);
//                if(j < arr[i].length - 1) {
//                    System.out.print(", ");
//                }
//            }
//            System.out.println();
//        }
//    }
//    public static void main(String[] args) {
//
//        int[][] arr = new int[2][2];
//        input2DArray(arr);
//        print2DArray(arr);
//        int sum = sum2DArray(arr);
//        System.out.println(sum);
//    }
//}

// Print the maximum value of the 2D Array.

//public class Arrays {
//    static int printMaximum(int arr[][]) {
//        int max = Integer.MIN_VALUE;
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                if(arr[i][j] > max) {
//                    max = arr[i][j];
//                }
//            }
//        }
//        return max;
//    }
//    public static void main(String[] args) {
//        int[][] arr = {
//                {1,2,3},
//                {4,88,90},
//                {25,97,100}
//        };
//        int maximum = printMaximum(arr);
//        System.out.println(maximum);
//    }
//}

// 1.print diagonal elements of an 2D array

//public class Arrays {
//    static void printDiagonal(int[][] arr) {
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                if(i == j) {
//                    System.out.println(arr[i][j]);
//                }
//            }
//        }
//    }
//    public static void main(String[] args) {
//        int[][] arr = {
//                {1,2,3},
//                {9,6,12},
//                {15,21,24}
//        };
//        printDiagonal(arr);
//    }
//}

// 2.Print the sum of diagonal elements in 2D array

//public class Arrays {
//    static int printDiagonalSum(int[][] arr) {
//        int sum = 0;
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                if(i == j) {
//                    sum += arr[i][j];
//                }
//            }
//        }
//        return sum;
//    }
//    public static void main(String[] args) {
//        int[][] arr = {
//                {1,2,3},
//                {9,6,12},
//                {15,21,24}
//        };
//        int sum = printDiagonalSum(arr);
//        System.out.print(sum);
//    }
//}

// 3.find the target element existence in 2D array

//public class Arrays {
//    static void searchElement(int[][] arr, int target) {
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                if(arr[i][j] == target) {
//                    System.out.print("Element found at position row " + i + " Column " + j);
//                    return;
//                }
//            }
//        }
//        System.out.print("Element Not Found");
//    }
//    public static void main(String[] args) {
//        int[][] arr = {
//                {1,2,3},
//                {9,6,12},
//                {15,21,24}
//        };
//        searchElement(arr,24);
//    }
//}

// 4.check if the matrix is symmetric or not.

//public class Arrays {
//    static boolean checkSymmetry(int[][] arr) {
//        for(int i = 0; i < arr.length; i++) {
//            for(int j = 0; j < arr[i].length; j++) {
//                if(arr[i][j] != arr[j][i]) {
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    public static void main(String[] args) {
//        int[][] arr = {
//                {1,12,15},
//                {12,6,12},
//                {15,12,24}
//        };
//        if(checkSymmetry(arr)) {
//            System.out.println("The matrix is symmetric");
//        } else {
//            System.out.println("The matrix is non-symmetric");
//        }
//    }
//}
