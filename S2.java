import java.util.Stack;

public class S2 {

	public static void main(String[] args) {
		
		Stack<String> s=new Stack<String>();
		
		s.push("Red");
		s.push("Green");
		s.push("Yellow");
		s.push("Blue");
		s.push("Orange");
		
		System.out.println("Stack Elements:-"+s);
		
		String s1=s.peek();
		
		
		System.out.println("Element at the top of the stack:"+s1);
		
	}

}
