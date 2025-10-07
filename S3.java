import java.util.Stack;

public class S3 {

	public static void main(String[] args) {
		
		Stack<String> s=new Stack<String>();
		
		s.push("Red");
		s.push("Green");
		s.push("Yellow");
		s.push("Blue");
		s.push("Orange");
		
		System.out.println("Stack elements:-"+s);
		
		String s1=s.pop();
		
		System.out.println("After POp Operation:-"+s);
		System.out.println("Element is removed from stack:-"+s1);
	}

}
