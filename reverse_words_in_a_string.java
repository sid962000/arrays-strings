//use stack
class Solution {
    public String reverseWords(String s) {
        String str = s.trim(); //REMOVES TRAILING AND LEADING ZEROS
        Stack<String> st = new Stack<>();
        int j=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' ' && str.charAt(i-1)!=' '){
                st.push(str.substring(j,i).trim());
                j=i+1;
            }
        }
        st.push(str.substring(j)); //to push the last word into the stack

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop()).append(" ");
        }
        return sb.toString().trim();
    }
    }