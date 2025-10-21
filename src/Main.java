public class Main {
    public static void main(String[] args) {
        int[] a = {1, 3, 0, 0, 0, 0, 0, 0, 0};
        int[] b = {8, 7, 0, 0, 0, 0, 0, 0, 0};

        System.out.print("Summe ");
        BigNumberOperations.printArray(BigNumberOperations.add(a, b));

        int[] c = {8, 3, 0, 0, 0, 0, 0, 0, 0};
        int[] d = {5, 4, 0, 0, 0, 0, 0, 0, 0};
        System.out.print("Differenz ");
        BigNumberOperations.printArray(BigNumberOperations.subtract(c, d));

        int[] e = {2, 3, 6, 0, 0, 0, 0, 0, 0};
        System.out.print("Multiplikation mit 2 ");
        BigNumberOperations.printArray(BigNumberOperations.multiply(e, 2));

        System.out.print("Division durch 2 ");
        BigNumberOperations.printArray(BigNumberOperations.divide(e, 2));
    }
}