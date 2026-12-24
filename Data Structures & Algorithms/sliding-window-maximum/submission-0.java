class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque=new ArrayDeque<>();
        int n=nums.length;
        int index=0;
        int result[]=new int[n-k+1];
        for(int i=0;i<n;i++){
            if(!deque.isEmpty() && deque.peekLast()<=(i-k)){
                deque.removeLast();
            }
            while(!deque.isEmpty() && nums[deque.peekFirst()]<=nums[i]){
                deque.removeFirst();
            }
            deque.offerFirst(i);
            if(i>=(k-1)){
                result[index]=nums[deque.peekLast()];
                index++;
            }
        }
        return result;
        
    }
}
