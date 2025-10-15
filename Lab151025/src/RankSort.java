import java.util.Arrays;

// This is not entirely my code, some parts are from W3Resource, I'm still trying to understand it, fairly hard tbh
public class RankSort {
    // Let's put final numbers here so we don't use magic numbers through the coding
    private static final int ARRAY_SIZE = 13;
    // Maybe 3 threads would be a good number?
    private static final int NUM_THREADS = 3;

    public static void main(String[] args) {
        int array[] = {4, 7, 1, 56, 78, 23, 5, 69, 85, 90, 45, 81, 10};

        Thread[] threads = new Thread[NUM_THREADS];
        int segmentSize = ARRAY_SIZE / NUM_THREADS;

        for (int i = 0; i < NUM_THREADS; i++) {
            int startIndex = i * segmentSize;
            int endIndex = (i == NUM_THREADS - 1) ? ARRAY_SIZE - 1 : (startIndex + segmentSize - 1);
            threads[i] = new Thread(new SortTask(array, startIndex, endIndex));
            threads[i].start();
        }

        for (Thread thread: threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        mergeSort(array, 0, ARRAY_SIZE - 1);

        System.out.println("Sorted: " + Arrays.toString(array));
    }

    // This is fully from W3, standard merge sort code
    private static void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    // Maybe using a concept similar to a tree I guess? Using the principles of nodes and stuff
    private static void merge(int[] array, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (array[i] <= array[j]) {
                temp[k++] = array[i++];
            } else {
                temp[k++] = array[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = array[i++];
        }

        while (j <= right) {
            temp[k++] = array[j++];
        }

        System.arraycopy(temp, 0, array, left, temp.length);
    }

    static class SortTask implements Runnable {
        private final int[] array;
        private final int startIndex;
        private final int endIndex;

        public SortTask(int[] array, int startIndex, int endIndex) {
            this.array = array;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

        @Override
        public void run() {
            Arrays.sort(array, startIndex, endIndex + 1);
        }
    }
}
