class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen=new HashMap<>();
        int left=0;
        int maxlen=0;

        for(int i=0; i<s.length(); i++){
            char c=s.charAt(i);
            if(lastSeen.containsKey(c) && lastSeen.get(c)>=left){
                left=lastSeen.get(c)+1;
            }
            lastSeen.put(c,i);
            int len=i-left+1;
            maxlen=Math.max(maxlen,len);
        }
        return maxlen;
    }
}