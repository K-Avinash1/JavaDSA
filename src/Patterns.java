/*public class Patterns {
    public static void main(String[] args) {

        int n = 4;
        for(int row = 1; row <= n; row++) {
            // for each row n stars
            for(int col = 1; col <= n; col++) {
                // to print the star
                System.out.print("* ");
            }
            // to print in next line
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {


        for(int row = 1; row <= 3; row++) {
            // for each row n stars
            for(int col = 1; col <= 5; col++) {
                // to print the star
                System.out.print("* ");
            }
            // to print in next line
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {

        int n = 5;
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;

        for(int row = 1; row <= n; row++) {
            // for spaces
            for(int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }
            // for stars
            for(int col = 1; col <= n; col++) {
                System.out.print("* ");
            }
            // for next line
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;

        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;

        for(int row = 1; row <= n; row++) {
            // for spaces
            for(int col = 1; col <= n-row; col++) {
                System.out.print("  ");
            }
            // for stars
            for(int col = 1; col <= 2*row-1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 4;
        for(int row = 1; row <= n; row++) {
            for(int space = 1; space <= row - 1; space++) {
                System.out.print("  ");
            }
            for(int col = 1; col <= 2*n - 2*row + 1; col++ ) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {

        int n = 4;
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= 6; col++) {
                if(row == 1 || row == n) {
                    System.out.print("* ");
                }
                else {
                    if(col == 1 || col == 6) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;

        for(int row = 1; row <= n; row++) {
            if(row == 1 || row == 2 || row == n) {
                for(int col = 1; col <= row; col++) {
                    System.out.print("* ");
                }
            } else {
                //for 1 *
                System.out.print("* ");
                // for spaces
                for(int col = 1; col <= (row - 2); col++) {
                    System.out.print("  ");
                }
                // for 1 *
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= n-row; col++) {
                System.out.print("  ");
            }
            if(row == 1 || row == n) {
                for(int col = 1; col <= (2*row)-1; col++) {
                    System.out.print("* ");
                }
            }
            else {
                System.out.print("* ");
                for(int col = 1; col <= (2*row)-3; col++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/


/*public class Patterns {
    public static void main(String[] args) {
        int n = 4;

        for(int row = 1; row <= n; row++) {
            // for spaces
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }
            // for stars
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int row = 1; row <= n; row++) {
            if(row == 1) {
                continue;
            }
            for (int space = 1; space <= row - 1; space++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= 2 * n - 2 * row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}*/

/*public class Patterns {
    public static void main(String[] args) {
        int n = 5;
        for(int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  ");
            }
            if (row == 1) {
                for (int col = 1; col <= (2 * row) - 1; col++) {
                    System.out.print("* ");
                }
            } else {
                System.out.print("* ");
                for (int col = 1; col <= (2 * row) - 3; col++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int row = 1; row <= n - 1; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("  ");
            }
            if(row == (n - 1)) {
                System.out.print("* ");
            } else {
                System.out.print("* ");
                for(int col = 1; col <= 2*(n - row) - 3; col++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}*/

public class Patterns {

}