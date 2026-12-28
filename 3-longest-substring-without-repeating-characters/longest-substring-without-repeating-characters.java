class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int count = 0;

        // for(int i=0; i<s.length(); i++){
        //     Set<Character> set = new HashSet<>();

        //     for(int j=i; j<s.length(); j++){
        //         if(set.contains(s.charAt(j)))
        //         break;

        //         set.add(s.charAt(j));

        //         count = Math.max(count, j-i+1);
        //     }
        // }

        // return count;

        Set<Character> set = new HashSet<>();
        int i=0, j=0, count=0;

        while(j<s.length()){
            while(set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }

            set.add(s.charAt(j));

            count = Math.max(count, j-i+1);
            j++;
        }

        return count;
    }
}