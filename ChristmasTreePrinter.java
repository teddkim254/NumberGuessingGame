public class ChristmasTreePrinter {
    public static void main(String[] args) {
       christmasTree(3);
       
    }

    public static void christmasTree(int height) {
        if (height < 3) {
            throw new IllegalArgumentException("Height must be at least 3");
        }

        for (int row = 1; row <= height; row++) {
            printRow(row, height);
        }
        printBase(height);
    } 

    public static void printRow(int row, int height) {
        spacePrinter(height - row);

        int starCount = 2 * row - 1;

        for (int i = 0; i < starCount; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static void printBase(int height) {
        spacePrinter(height - 2);
        System.out.println("***");
        spacePrinter(height - 2);
        System.out.println("***");
    }

    public static void spacePrinter(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print(" ");
        }
    }
}