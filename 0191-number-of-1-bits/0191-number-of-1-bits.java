public class Solution {
    public int hammingWeight(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            if (((n >> i) & 1) == 1) {
                res += 1;
            }
        }
        return res;        
    }
}





//we find the last bit of the number by using the AND operator..if the last bit is 1..we will update the count..if not 1 we wont update the count and the count remains the same..
//run a loop..use bitwise AND