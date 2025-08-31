class Solution {
    int missingNum(int arr[]) {
        //HASHMAP ->
        /*Arrays.sort(arr);
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=1;i<=arr[arr.length-1]+1;i++){
            map.put(i,1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], 0); 
            }
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                return entry.getKey();
            }
        }
        return -1;*/
        
        //MATHEMATICAL APPROACH ->
        /*int n = arr.length+1;
        long sum = (n)*(n+1)/2;
        for(int i=0;i<arr.length;i++){
            sum -= arr[i];
        }
        return (int)sum;*/
        
        //XOR ->
        //A^A = 0 
        //A^0 = A
        /*int result = 0;
        for (int i = 1; i <= arr.length + 1; i++) {
            result ^= i;        // XOR with 1 to n
        }
        for (int i = 0; i < arr.length; i++) {
            result ^= arr[i];   // XOR with elements in array
        }
        return result;*/
        
        //BINARY SEARCH
        Arrays.sort(arr);
        int lo=0;
        int hi=arr.length-1;
        int ans =arr.length + 1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]>mid+1){
                ans = mid+1;
                hi=mid-1;
            }else{
                lo=mid+1;
            }
        }
        return ans;
    }
}