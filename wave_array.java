//wave - sort

class Solution {
    public void swap(int[] arr,int n1,int n2){
        int temp = arr[n1];
        arr[n1]=arr[n2];
        arr[n2]=temp;
    }
    public void sortInWave(int arr[]) {
        for(int i=1;i<arr.length;i+=2){
            if(arr[i]>arr[i-1]){
                swap(arr,i,i-1);
            }
            if(i<=arr.length-2 && arr[i]>arr[i+1]){
                swap(arr,i,i+1);
            }
        }
    }
