class Solution {
    public int search(int[] nums, int target) {
        //binary search - total 4 parts
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]==target) return mid;
            //if left part is sorted
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid]){ //1
                    high = mid-1;
                } else { //2
                    low = mid+1;
                }
            } else { //other side
                if(nums[mid]<=target && target<=nums[high]){ //3
                    low = mid+1;
                } else { //4
                    high = mid-1;
                }
            }
        }
        return -1;
    }
}
