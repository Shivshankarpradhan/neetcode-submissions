class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
  /*int n = nums.length;
        int res[] = new int[n-k+1];

      int left =0; 
   int right = k-1;
         
         while(right < n){
            int pMax = Integer.MIN_VALUE;

            for(int i=left; i<=right ; i++){
                pMax = Math.max(pMax , nums[i]);
            }
            res[left] = pMax;

            left++;
            right++;
         }
          return res;
          */
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // Stores indices
        
        int left = 0;
        
        for (int right = 0; right < n; right++) {
            // 1. Remove smaller elements from the back
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[right]) {
                deque.pollLast();
            }
            deque.offerLast(right);
            
            // 2. Remove front index if it slid out of the window
            if (deque.peekFirst() < left) {
                deque.pollFirst();
            }
            
            // 3. When window reaches size k, record max and slide left
            if (right - left + 1 == k) {
                res[left] = nums[deque.peekFirst()];
                left++;
            }
        }
        
        return res;
 

        
    }
}
