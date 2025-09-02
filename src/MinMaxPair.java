import java.util.*;

// A simple generic Pair class for local testing
class Pair<K, V> {
    K first;
    V second;

    Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }
}

// Solution-like class (your local test class)
class MinMaxPair {

    // Function to get the minimum and maximum from the array
    Pair<Integer, Integer> getMinMax(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Return as a Pair (min, max)
        return new Pair<>(min, max);
    }

    // Main method for local testing
    public static void main(String[] args) {
        MinMaxPair ob = new MinMaxPair();
        int[] arr = {3, 2, 1, 56, 1000, 167};

        Pair<Integer, Integer> result = ob.getMinMax(arr);
        System.out.println("Minimum number is: " + result.first);
        System.out.println("Maximum number is: " + result.second);
    }
}
