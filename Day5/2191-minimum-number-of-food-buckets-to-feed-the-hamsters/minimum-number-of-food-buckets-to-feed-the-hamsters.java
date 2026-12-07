class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;
        for(int ind = 0;ind < n;ind++){
            if(arr[ind] != 'H'){
                continue;
            }
            if(ind > 0 && arr[ind-1] == 'B'){
                continue;
            }
            if(ind+1 < n && arr[ind+1] == '.'){
                arr[ind+1] = 'B';
                count++;
            }
            else if(ind > 0 && arr[ind-1] == '.'){
                arr[ind-1] = 'B';
                count++;
            }
            else{
                return -1;
            }
        }
        return count;
    }
}