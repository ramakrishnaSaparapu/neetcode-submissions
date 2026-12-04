class Solution {
    public boolean isValid(String s) {
        char[] parantheses=s.toCharArray();
        Stack<Character> t=new Stack<>();
        Map<Character,Character> closeToOpen=new HashMap<>();
        closeToOpen.put(')', '(');
        closeToOpen.put(']', '[');
        closeToOpen.put('}', '{');
        for(char c:parantheses){
            if(closeToOpen.containsKey(c)){
                if(!t.isEmpty()&&closeToOpen.get(c)==t.peek()){
                    t.pop();
                }
                else{
                    return false;
                }
            }
            else{
        t.push(c);
            }
        }
        return t.isEmpty();
    }
}
