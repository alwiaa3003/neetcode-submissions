class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int maxCount = 0;
        int maxLen = 0;
        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);

            maxCount = Math.max(maxCount,map.get(ch));
            if((right-left+1)-maxCount>k){
                char leftChar = s.charAt(left);
                map.put(leftChar,map.get(leftChar)-1);
                left++;
            }
            maxLen = Math.max(maxLen,(right-left+1));
        }
        return maxLen;
    }
}
