import java.util.function.Consumer;

public class LambdaFullVersion {
	public static void walkArray(String[] data, Consumer<String> action) {
		for (String value : data) {
			action.accept(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"Java", "Silver", "Lambda"};
		
		walkArray(data, (String value) -> {
			System.out.println("[" + value + "]");
		});
	}
}
