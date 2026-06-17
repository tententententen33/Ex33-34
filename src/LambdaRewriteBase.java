import java.util.function.Consumer;

public class LambdaRewriteBase {
	public static void walkArray(String[] data, Consumer<String> action) {
		for(String value : data) {
			action.accept(value);
		}
	}
}
