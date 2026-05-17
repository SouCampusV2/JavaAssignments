import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 12: Challenge 12 (Arrays) ===");
        System.out.println();

        int[] arr = {5, 1, 7, 1, -2, 5, 3, 3, 10, -10, 4, 2, 49, 200, 70};
        int[] arr2 = {3, 4, 4, 7, 8, 10, -2};
        int[] arr3 = {49, 1, 3, 200, 2, 4, 70, 5};

        System.out.println("Original arr: " + Arrays.toString(arr));
        System.out.println("Original arr2: " + Arrays.toString(arr2));
        System.out.println();

        System.out.println("1) Desc sort:");
        System.out.println(Arrays.toString(sortDescending(arr)));
        System.out.println();

        System.out.println("2) Remove duplicates:");
        System.out.println(Arrays.toString(removeDuplicates(arr)));
        System.out.println();

        System.out.println("3) Common elements:");
        System.out.println(Arrays.toString(findCommonElements(arr, arr2)));
        System.out.println();

        System.out.println("4) Two elements with sum closest to zero:");
        System.out.println(Arrays.toString(findPairClosestToZero(arr)));
        System.out.println();

        System.out.println("5) Longest consecutive sequence:");
        System.out.println("Input: " + Arrays.toString(arr3));
        System.out.println("Longest: " + Arrays.toString(findLongestConsecutiveSequence(arr3)));
        System.out.println();

        System.out.println("=== End ===");
    }

    // 1) sort desc
    public static int[] sortDescending(int[] input) {
        int[] copy = Arrays.copyOf(input, input.length);
        Arrays.sort(copy); // по возрастанию

        // переворачиваем вручную
        for (int i = 0; i < copy.length / 2; i++) {
            int temp = copy[i];
            copy[i] = copy[copy.length - 1 - i];
            copy[copy.length - 1 - i] = temp;
        }
        return copy;
    }

    // 2) remove duplicates (сохраняю порядок первого появления)
    public static int[] removeDuplicates(int[] input) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int x : input) {
            set.add(x);
        }

        int[] out = new int[set.size()];
        int i = 0;
        for (int x : set) {
            out[i++] = x;
        }
        return out;
    }

    // 3) common elements (уникальные)
    public static int[] findCommonElements(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        for (int x : a) setA.add(x);

        LinkedHashSet<Integer> common = new LinkedHashSet<>();
        for (int y : b) {
            if (setA.contains(y)) {
                common.add(y);
            }
        }

        int[] out = new int[common.size()];
        int i = 0;
        for (int x : common) out[i++] = x;
        return out;
    }

    // 4) pair with sum closest to zero
    // возвращаю массив из 2 элементов [x, y]
    public static int[] findPairClosestToZero(int[] input) {
        if (input == null || input.length < 2) return new int[0];

        int bestA = input[0];
        int bestB = input[1];
        int bestAbs = Math.abs(bestA + bestB);

        // простой O(n^2), но понятный
        for (int i = 0; i < input.length; i++) {
            for (int j = i + 1; j < input.length; j++) {
                int sum = input[i] + input[j];
                int abs = Math.abs(sum);
                if (abs < bestAbs) {
                    bestAbs = abs;
                    bestA = input[i];
                    bestB = input[j];
                    System.out.println("Debug closest: new best pair (" + bestA + "," + bestB + "), sum=" + sum);
                }
            }
        }
        return new int[]{bestA, bestB};
    }

    // 5) longest consecutive sequence from unsorted array
    public static int[] findLongestConsecutiveSequence(int[] input) {
        if (input == null || input.length == 0) return new int[0];

        Set<Integer> set = new HashSet<>();
        for (int x : input) set.add(x);

        int bestStart = input[0];
        int bestLen = 1;

        for (int x : set) {
            // проверяем, является ли x началом последовательности
            if (!set.contains(x - 1)) {
                int len = 1;
                int current = x;
                while (set.contains(current + 1)) {
                    current++;
                    len++;
                }
                System.out.println("Debug seq: start=" + x + ", len=" + len);
                if (len > bestLen) {
                    bestLen = len;
                    bestStart = x;
                }
            }
        }

        int[] out = new int[bestLen];
        for (int i = 0; i < bestLen; i++) {
            out[i] = bestStart + i;
        }
        return out;
    }
}

