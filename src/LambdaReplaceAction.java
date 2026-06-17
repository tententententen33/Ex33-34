import java.util.function.Consumer;

public class LambdaReplaceAction {
	public static void walkArray(String[] data, Consumer<String> action) {
		for(String value : data) {
			action.accept(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"Java", "Silver", "lambda"};
		
		walkArray(data, (String value) -> {
			System.out.println("[" + value + "]");
		});
		
		walkArray(data, (String value) -> {
			System.out.println(value.length());
		});
		
		walkArray(data, (String value) -> {
			System.out.println(value.toUpperCase());
		});
	}
}
