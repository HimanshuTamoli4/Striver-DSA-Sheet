public class 03kthLargest_Smallest_Element {
    
}


// 1. kth Largest
 
class Solution {
    public int findKthLargest(int[] nums, int k) {
            PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for(int i = 0; i<nums.length;i++){
            if(minheap.size()<k)
            minheap.add(nums[i]);
            else if(nums[i]>minheap.peek()){
                minheap.remove();
                minheap.add(nums[i]);
            }
            else
            continue;
        }
        return minheap.peek();
    }
}


// kth smallest

import java.util.*;

class Solution {
    public int findKthSmallest(int[] nums, int k) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0; i < nums.length; i++) {
            if(maxheap.size() < k) {
                maxheap.add(nums[i]);
            }
            else if(nums[i] < maxheap.peek()) {
                maxheap.poll();      // remove largest
                maxheap.add(nums[i]); // add new smaller element
            }
        }

        return maxheap.peek(); // kth smallest
    }
}
