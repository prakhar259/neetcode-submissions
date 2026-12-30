class Solution {
    public boolean isPalindrome(String s) {    

        StringBuilder builder = new StringBuilder();

        for(int i= 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isLetterOrDigit(c)){
            builder.append(Character.toLowerCase(c));
            }
        }
        String result = builder.toString();

        String reverse = builder.reverse().toString();

        return result.equals(reverse);
        
    }
}
