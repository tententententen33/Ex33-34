import java.util.function.Consumer;

public class MethodLambdaCount {
	public static void walkArray(String[] data, Consumer<String> output) {
		for (String value : data) {
			output.accept(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"Java", "Silver", "Bronze"};
		
		walkArray(data, value -> System.out.println(value.length()));
		walkArray(data, value -> System.out.println(value.toUpperCase()));
	}
}
