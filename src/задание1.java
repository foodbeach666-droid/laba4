public class задание1 {
    public static void main(String[] args) {
        int width = 23;
        int height = 11;
        int row, col;
        int symbolCount;

        for (row = 0; row < height; row++) {
            symbolCount = 0;

            for (col = 0; col < width; col++) {

                if (row == 0 || row == height - 1) {
                    System.out.print("*");
                    symbolCount++;
                }

                else if (col == 0 || col == width - 1) {
                    System.out.print("*");
                    symbolCount++;
                }
                else {
                    System.out.print(" ");
                    symbolCount++;
                }
            }
            System.out.println(" Количество символов в строке: " + symbolCount);
        }
    }
}

