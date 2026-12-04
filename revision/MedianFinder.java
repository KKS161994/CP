
import java.util.*;

public class MedianFinder {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        // Initialize your data structures
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    public void addNum(int num) {
        // Your implementation
        maxHeap.add(num);
        if ((maxHeap.size() != 0 && minHeap.size()!=0) && maxHeap.peek() > minHeap.peek()) {
            minHeap.add(maxHeap.poll());
            maxHeap.add(minHeap.poll());
        }
        while (Math.abs(minHeap.size() - maxHeap.size()) > 1) {
            minHeap.add(maxHeap.poll());
        }
    }

    public double findMedian() {
        // Your implementation
        if ((minHeap.size() + maxHeap.size()) % 2 == 0) {
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        }

        return maxHeap.peek();
    }

    public static void main(String[] args) {

        // Test 4: Unsorted insertion order
        MedianFinder mf4 = new MedianFinder();
        mf4.addNum(10);
        mf4.addNum(2);
        mf4.addNum(8);
        mf4.addNum(4);
        System.out.println(mf4.findMedian());
        // Expected: 6.0

        // Test 5: Duplicate values
        MedianFinder mf5 = new MedianFinder();
        mf5.addNum(5);
        mf5.addNum(5);
        mf5.addNum(5);
        mf5.addNum(5);
        System.out.println(mf5.findMedian());
        // Expected: 5.0

        // Test 6: Increasing sequence
        MedianFinder mf6 = new MedianFinder();
        mf6.addNum(1);
        mf6.addNum(2);
        mf6.addNum(3);
        mf6.addNum(4);
        mf6.addNum(5);
        System.out.println(mf6.findMedian());
        // Expected: 3.0

        // Test 7: Decreasing sequence
        MedianFinder mf7 = new MedianFinder();
        mf7.addNum(9);
        mf7.addNum(7);
        mf7.addNum(5);
        mf7.addNum(3);
        System.out.println(mf7.findMedian());
        // Expected: 6.0

        // Test 8: Negative and positive numbers
        MedianFinder mf8 = new MedianFinder();
        mf8.addNum(-10);
        mf8.addNum(10);
        System.out.println(mf8.findMedian());
        // Expected: 0.0

        mf8.addNum(0);
        System.out.println(mf8.findMedian());
        // Expected: 0.0

        // Test 9: Alternating large and small values
        MedianFinder mf9 = new MedianFinder();
        mf9.addNum(100);
        mf9.addNum(1);
        mf9.addNum(99);
        mf9.addNum(2);
        mf9.addNum(98);
        System.out.println(mf9.findMedian());
        // Expected: 98.0

        // Test 10: Integer boundaries
        MedianFinder mf10 = new MedianFinder();
        mf10.addNum(Integer.MAX_VALUE);
        mf10.addNum(Integer.MAX_VALUE);
        System.out.println(mf10.findMedian());
        // Expected: 2147483647.0

        // Test 11: Multiple median queries
        MedianFinder mf11 = new MedianFinder();
        mf11.addNum(20);
        System.out.println(mf11.findMedian());
        // Expected: 20.0

        mf11.addNum(10);
        System.out.println(mf11.findMedian());
        // Expected: 15.0

        mf11.addNum(30);
        System.out.println(mf11.findMedian());
        // Expected: 20.0

        mf11.addNum(40);
        System.out.println(mf11.findMedian());
        // Expected: 25.0

    }
}
