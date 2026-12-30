class Solution {
    public boolean isAnagram(String s, String t) {

        int[] word1 = new int[26];
        int[] word2 = new int[26];

        if(s.length() != t.length()){
            return false;
        }

        for(int i=0; i< s.length();i++){
            char a = s.charAt(i);
            int offset = a - 'a';
            word1[offset] += 1;
        }

        for(int i=0; i< t.length();i++){
            char a = t.charAt(i);
            int offset = a - 'a';
            word2[offset] += 1;
        }

        for(int i=0; i< word1.length; i++){
            if(word1[i] != word2[i]){
                return false;
            }
            
            
        }
        

return true;

    }
}
