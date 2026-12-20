class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length, n=matrix[0].length;
        int startRow=0;
        int endRow=m-1;
        int targetRow=-1;

        while(startRow<=endRow){
            int midRow= startRow+(endRow-startRow)/2;

            if(target>=matrix[midRow][0] && target<=matrix[midRow][n-1]){
                targetRow=midRow;
                break;
            }
            else if(target<matrix[midRow][0]){
                endRow=midRow-1;
            }
            else{
                startRow=midRow+1;
            }
        }
        if(targetRow==-1){
            return false;
        }

        int start=0;
        int end=n-1;

        while(start<=end){
            int mid=start+(end-start)/2;

            if(matrix[targetRow][mid]==target){
                return true;
            }
            else if(matrix[targetRow][mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return false;
    }
}