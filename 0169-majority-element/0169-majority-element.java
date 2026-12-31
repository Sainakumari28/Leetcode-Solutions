class Solution {
    public int majorityElement(int[] nums) {
        int currNum = 0;
        int count = 0;

        for(int num : nums) {
            if(count == 0) {
                currNum = num;
            } 
            if(num == currNum) {
                count++;
            } else {
               count--;
            }
        }
        return currNum;
    }
}