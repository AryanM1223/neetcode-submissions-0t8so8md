class Solution {

    public String encode(List<String> strs) {
        StringBuilder ans = new StringBuilder();
        for(String s:strs){
            int n = s.length();
            ans.append(n).append("#").append(s);
        }
        return ans.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;

            while(str.charAt(j) != '#' ){
                j++;
            }

            int len = Integer.parseInt(str.substring(i,j));
            String code = str.substring(j+1,j+1+len);
            res.add(code);
            i = j + 1 + len;
        }

        return res;

    }
}
