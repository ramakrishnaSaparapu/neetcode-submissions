class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result;

        int i=0;
        int j=1;
        HashMap<String,List<String>> resultMap=new HashMap();
        while(i<strs.length){

            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String s_temp = new String(chars);
            if(resultMap.containsKey(s_temp)){
                List<String> anagramString=resultMap.get(s_temp);
                anagramString.add(strs[i]);
                resultMap.put(s_temp, anagramString);
            }
            else {
                List<String> anagramString = new ArrayList<>();
                anagramString.add(strs[i]);
                resultMap.put(s_temp, anagramString);
            }
            i++;
        }
        

        return new ArrayList<>(resultMap.values());
    }
}
