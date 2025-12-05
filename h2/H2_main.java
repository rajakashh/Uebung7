import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {

        int[] result1 = change(new int[]{2, 7, 1, 9}, new int[]{5, 6, 7}, 2, 4);
        System.out.println("Test 1: " + Arrays.toString(result1));


        int[] result2 = change(new int[]{2, 7, 1, 9}, new int[]{2, 7, 1, 9}, 2, 4);
        System.out.println("Test 2: " + Arrays.toString(result2));


        int[] result3 = change(new int[]{2, 7, 1, 9}, new int[]{2, 7, 1, 9}, 3, 2);
        System.out.println("Test 3: " + Arrays.toString(result3));
    }

    public static int[] change(int[] a, int[] b, int start, int end) {

        if (end <= start) {
            return new int[]{};
        }


        if (Arrays.equals(a, b)) {

            int[] sorted = new int[a.length];
            for (int i = 0; i < a.length; i++) {
                sorted[i] = a[i];
            }

            for (int i = 0; i < sorted.length; i++) {
                for (int j = i + 1; j < sorted.length; j++) {
                    if (sorted[i] > sorted[j]) {
                        int temp = sorted[i];
                        sorted[i] = sorted[j];
                        sorted[j] = temp;
                    }
                }
            }
            return Arrays.copyOfRange(sorted, start, end);
        } else {

            int[] copy = new int[a.length];
            for (int i = 0; i < a.length; i++) {
                copy[i] = a[i];
            }
            return copy;
        }
    }
}
