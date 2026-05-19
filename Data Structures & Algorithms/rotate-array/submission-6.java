class Solution {
    public void rotate(int[] nums, int k) {
        
        int size = nums.length;
        int[] temp = new int[k];
        if(size < k){
            k = k % size;
        }
        int init = size - k - 1;
        int tempCount = 0;
        for (int i = size - 1; i >= 0; i--) {
            if (i <= init) {
                nums[i + k] = nums[i];
            } else {
                temp[tempCount++] = nums[i];
            }
        }
        for (int i = 0; i < tempCount; i++){
            nums[i] = temp[--k];
        }
    }
}