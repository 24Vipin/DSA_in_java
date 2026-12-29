class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list= new ArrayList<>();
        int srow=0;
        int scol=0;
        int erow=matrix.length-1;
        int ecol=matrix[0].length-1;

        while(srow<=erow && scol<=ecol){
            for(int j=scol; j<=ecol; j++){
                list.add(matrix[srow][j]);
            }

            for(int i=srow+1; i<=erow; i++){
                list.add(matrix[i][ecol]);
            }

            for(int j=ecol-1; j>=scol; j--){
                if(srow==erow){
                    break;
                }
                list.add(matrix[erow][j]);
            }

            for(int i=erow-1; i>=srow+1; i--){
                if(scol==ecol){
                    break;
                }
                list.add(matrix[i][scol]);
            }
            scol++;
            srow++;
            ecol--;
            erow--;
        }
        return list;
        
    }
}