
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()){
            return false;
        }
        char[] a= s.toCharArray();
        char[] b= t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
        
        //HashMap<Character, Integer> check= new HashMap<>();
        // for(char c: s.toCharArray()){
        //     sort them and then compare
        //     cause we need same char that to same in number
        //     order doesnt matter

        // }
    }
}
