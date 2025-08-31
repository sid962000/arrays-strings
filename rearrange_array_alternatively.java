//max element = even idx
//min element = odd idx
//dividend = divisor*quo + rem
//dividend/divisor = quo
//dividend%divisor = rem
class Solution {
    public void rearrange(int arr[]) {
        if (arr.length <= 1) return;

        int n = arr.length;

        // Step 1: Sort the array
        Arrays.sort(arr);

        // Step 2: Initialize pointers for min and max
        int maxIdx = n - 1;
        int minIdx = 0;

        // Step 3: Choose a number greater than max element
        int maxElem = arr[n - 1] + 1;

        // Step 4: Encode two numbers at each index
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                // Even index: place max element
                arr[i] = arr[i] + (arr[maxIdx] % maxElem) * maxElem;
                maxIdx--;
            } else {
                // Odd index: place min element
                arr[i] = arr[i] + (arr[minIdx] % maxElem) * maxElem;
                minIdx++;
            }
        }

        // Step 5: Decode the new values
        for (int i = 0; i < n; i++) {
            arr[i] = arr[i] / maxElem;
        }
        
    }
}
