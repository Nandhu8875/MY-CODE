import java.util.PriorityQueue;

public class mergeso {

    static class Min {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();

        public int findthekthlargest(int[] arr, int k) {
            for (int num : arr) {
                minheap.offer(num);
                if (minheap.size() > k) {
                    minheap.poll();
                }
            }
            return minheap.peek(); // This is the k-th largest
        }
    }

    public static void main(String[] args) {
        int[] arr = {40, 30, 77, 40, 77};
        int k = 2;

        Min m = new Min();
        int result = m.findthekthlargest(arr, k);

        System.out.println(result);
    }
}
