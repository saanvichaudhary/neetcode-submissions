class Solution {
    public int longestConsecutive(int[] nums) {
       HashSet<Integer> seq= new HashSet();
       for (int n:nums){
        seq.add(n);
       } 
       int longest= 0;
       for (int x: seq){
        if(seq.contains(x-1)){
            //does nothing
        }else{
        int count= 1;
        int current= x;
        
        while(seq.contains(current+1)){
            count= count+1;
            current= current+1;
        }
        longest = Math.max(longest, count);
       }
       

       }
       return longest;
    }
    
}
