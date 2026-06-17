import java.util.function.Function;

public class FunctionRewriteDemo {
	public static void main(String[] args) {
		Function<String, Integer> length1 = (String text) -> {
			return text.length();
		};
		
		Function<String, Integer> length2 = text -> text.length();
		
		System.out.println(length1.apply("Java"));
		System.out.println(length2.apply("Lambda"));
	}
}
