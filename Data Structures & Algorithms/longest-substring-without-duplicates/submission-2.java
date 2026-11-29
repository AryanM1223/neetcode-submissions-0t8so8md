class Solution {
    public int lengthOfLongestSubstring(String s) {
     char[] arr = s.toCharArray();
     HashSet<Character> set = new HashSet<>();
     int left = 0;
     int right = 0;
     int len = 0;
     int maxlen = 0;

     while(right < arr.length){
        while(set.contains(arr[right])){
            set.remove(arr[left]);
            left++;
        }
        maxlen = Math.max(maxlen,right - left + 1);
        set.add(arr[right]);
        right++;

     }

     return maxlen;

    }
}
