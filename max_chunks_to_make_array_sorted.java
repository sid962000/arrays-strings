// chaining technique - ek element apna impact konse index tak dikha skta hai

class Solution {
    public int maxChunksToSorted(int[] arr) {
        int chunks =0;
        int max =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(max==i){
                chunks++;
            }
        }
        return chunks;
    }
}