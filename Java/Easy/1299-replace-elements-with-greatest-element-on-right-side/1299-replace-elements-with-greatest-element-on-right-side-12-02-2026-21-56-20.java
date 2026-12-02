class Solution {
    public int[] replaceElements(int[] arr) {
        int [] result = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if (i == arr.length - 1) {
                result[i] = -1;
                continue;
            }
            int max = arr[i+1];
            for(int j=i+1;j<arr.length;j++){
               if(arr[j]> max){
                max=arr[j];
               }
               
            }
            result[i] =max;
        }
        return result;
    }
}