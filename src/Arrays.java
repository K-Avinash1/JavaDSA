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

public class Arrays {
    public static void main(String[] args) {
        int arr[][] = new int[3][];

        arr[0] = new int[2];
        arr[1] = new int[3];
        arr[2] = new int[4];

        arr[0] = new int[]{1,2};
        arr[1] = new int[]{11,34,56};
        arr[2] = new int[]{7,8,9,12};

        for(int rowIndex = 0; rowIndex < arr.length; rowIndex++) {
            int colLength = arr[rowIndex].length;
            for(int colIndex = 0; colIndex < colLength; colIndex++) {
                System.out.print(arr[rowIndex][colIndex]);
                if(colIndex < colLength - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}

