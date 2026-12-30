class Solution {
    public boolean isPalindrome(String s) {    

        String result = new String();

        StringBuilder builder = new StringBuilder();

        for(int i= 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isLetterOrDigit(c)){
            builder.append(Character.toLowerCase(c));
            }
        }
        result = builder.toString();

        String reverse = builder.reverse().toString();



        if(result.equals(reverse)){
            return true;
        }
         return false;
        
    }
}
