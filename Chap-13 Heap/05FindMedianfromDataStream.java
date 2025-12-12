public class 05FindMedianfromDataStream {
    
}




class MedianFinder {
     PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // Max Heap (for smaller half)
     PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // Min Heap (for larger half)

    public void addNum(int num) {
        if(maxHeap.isEmpty() || maxHeap.peek()>=num)
        maxHeap.add(num);
        else 
        minHeap.add(num);
        


        // Balance the heaps
        if (maxHeap.size() > minHeap.size()+1) {
            minHeap.add(maxHeap.poll());
        }
           if (maxHeap.size() < minHeap.size()) {
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;   
        } else {
            return  maxHeap.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */