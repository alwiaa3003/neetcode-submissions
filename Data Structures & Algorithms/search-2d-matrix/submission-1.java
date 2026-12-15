class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int[] row: matrix){
            if(binarySearch(row,target)) return true;
        }
        return false;
    }
    public boolean binarySearch(int[] row, int target){
        int n = row.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(row[mid]==target) return true;
            else if(row[mid]<target){
                low = mid+1;
            } else {
                high = mid-1;
            }
        }
        return false;
    }
}