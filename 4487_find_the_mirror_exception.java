class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            hs.add(nums[i]);
        }

        for(int num:hs){
            int n=num;
            int rev=0;
            while(n!=0){
                rev=rev*10+n%10;
                n=n/10;
            }
            if(!hs.contains(rev)){
                return num;
            }
        }
        return -1;
    }
}