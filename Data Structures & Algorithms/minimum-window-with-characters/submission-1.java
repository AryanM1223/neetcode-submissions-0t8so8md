class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length())
            return "";

        HashMap<Character, Integer> mp = new HashMap<>();
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : t.toCharArray()) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int formed = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char add = s.charAt(right);
            map.put(add, map.getOrDefault(add, 0) + 1);

            if (mp.containsKey(add) && map.get(add).equals(mp.get(add))) {
                formed++;
            }

            while (formed == mp.size()) {
                int len = right - left + 1;

                if (len < minLen) {
                    minLen = len;
                    start = left;
                }

                char rem = s.charAt(left);

                if (mp.containsKey(rem) && map.get(rem).equals(mp.get(rem))) {
                    formed--;
                }

                map.put(rem, map.get(rem) - 1);
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}