package Stack;

import java.util.Stack;

public class Basics {

	public static void main(String[] args) {
		Stack st = new Stack();
		Stack<Integer> st2=new Stack<>();
		
		st.push(4);
		st.push("gg");
		
		System.out.println(st);
		st.pop();
		System.out.println(st);
		
		st2.push(69);
		
	}

}
