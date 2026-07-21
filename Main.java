import java.util.*;
// import java.lang.*;
// import java.io.*;

public class Main
{
	public static void main (String[] args) throws java.lang.Exception
	{
		String s = ")()()";
		System.out.print(longestValidParentheses(s));
	}

	public static int longestValidParentheses(String s) {
        if(s.length() <= 1) return 0;
        int max = 0;
        Stack<Integer> st = new Stack<>();
        st.push(-1);

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch == '(') st.push(i);
            else{
                st.pop();
                if(st.isEmpty()) st.push(i);
                else max = Math.max(max, i-st.peek());
            }
        }
        return max;
    }
}