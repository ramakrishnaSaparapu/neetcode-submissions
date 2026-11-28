class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s_array=s.toCharArray();
        Arrays.sort(s_array);
        String s_new=new String(s_array);
        char[] t_array=t.toCharArray();
        Arrays.sort(t_array);
        String t_new=new String(t_array);
        if(s_new.equals(t_new)){
            return true;
        }
        return false;


    }
}
