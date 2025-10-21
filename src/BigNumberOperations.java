public class BigNumberOperations {

    // 1
    public static int[] add(int[] a, int[] b) {
        int n = a.length;
        int[] result = new int[n + 1];
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = a[i] + b[i] + carry;
            result[i + 1] = sum % 10;
            carry = sum / 10;
        }
        result[0] = carry;

        //
        if (result[0] == 0) {
            int[] trimmed = new int[n];
            System.arraycopy(result, 1, trimmed, 0, n);
            return trimmed;
        }
        return result;
    }

    // 2
    public static int[] subtract(int[] a, int[] b) {
        int n = a.length;
        int[] result = new int[n];
        int borrow = 0;

        for (int i = n - 1; i >= 0; i--) {
            int diff = a[i] - b[i] - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            result[i] = diff;
        }

        //
        int start = 0;
        while (start < n - 1 && result[start] == 0) start++;
        int[] trimmed = new int[n - start];
        System.arraycopy(result, start, trimmed, 0, trimmed.length);
        return trimmed;
    }

    // 3
    public static int[] multiply(int[] a, int digit) {
        int n = a.length;
        int[] result = new int[n + 1];
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int prod = a[i] * digit + carry;
            result[i + 1] = prod % 10;
            carry = prod / 10;
        }
        result[0] = carry;

        //
        if (result[0] == 0) {
            int[] trimmed = new int[n];
            System.arraycopy(result, 1, trimmed, 0, n);
            return trimmed;
        }
        return result;
    }

    // 4
    public static int[] divide(int[] a, int divisor) {
        int n = a.length;
        int[] result = new int[n];
        int remainder = 0;

        for (int i = 0; i < n; i++) {
            int current = remainder * 10 + a[i];
            result[i] = current / divisor;
            remainder = current % divisor;
        }


        int start = 0;
        while (start < n - 1 && result[start] == 0) start++;
        int[] trimmed = new int[n - start];
        System.arraycopy(result, start, trimmed, 0, trimmed.length);
        return trimmed;
    }


    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num);
        System.out.println();
    }
}