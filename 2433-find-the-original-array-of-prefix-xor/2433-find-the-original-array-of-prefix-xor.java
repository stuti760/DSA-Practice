class Solution {
    public int[] findArray(int[] pref) {
        int n = pref.length;
        int[] ans = new int[n];
        ans[0] = pref[0];
        for(int i =1; i<n; i++){
            ans[i] = pref[i] ^ pref[i-1]; 
        }
        return ans;


        
    }
}

//similar to the idea or prefix sum..create and array..and at each element,XOR the current and prev element and that is the  new element in the ans array