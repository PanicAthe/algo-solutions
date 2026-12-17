import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();

        int maxlen = 0;
        int left = 0;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            // 이미 전에 나온적 있는 문자열
            if(last.containsKey(c)
            && left <= last.get(c)){
                // 전에 나온 문자열 바로 다음부터
                left = last.get(c) + 1;
            }

            last.put(s.charAt(i), i);

            if(maxlen < i - left + 1) maxlen = i - left + 1;
        }

        return maxlen;
    }
}