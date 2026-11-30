class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())return false;
        HashMap<Character,Integer> mp = new HashMap<>();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:s1.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0)+1);
        }
        int n = s1.length();
        int left = 0;
        
        while(left!=n){
            char s = s2.charAt(left);
            map.put(s,map.getOrDefault(s,0)+1);
            left++;
        }
        if(map.equals(mp)){
            return true;
        } 
        for(int right = n;right < s2.length();right++){
            char add = s2.charAt(right);
            map.put(add,map.getOrDefault(add,0) + 1);

            char rem = s2.charAt(right - n);
            map.put(rem,map.getOrDefault(rem,0) - 1);

            if(map.get(rem) == 0){
                map.remove(rem);
            }

            if(map.equals(mp)){
                return true;
            }


        }


        return false;
        
    }
}
