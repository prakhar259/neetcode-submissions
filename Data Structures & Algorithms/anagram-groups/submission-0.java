class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String, List<String>> result = new HashMap<>();

        for(int i=0; i< strs.length; i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String label = new String(chars);

            if(result.containsKey(label)){
                result.get(label).add(strs[i]);
            }
            else{
                result.put(label, new ArrayList<>());
                result.get(label).add(strs[i]);
            }

        }
        return new ArrayList<>(result.values());

    }
}
