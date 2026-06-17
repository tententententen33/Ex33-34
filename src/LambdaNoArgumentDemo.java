import java.util.function.Supplier;

public class LambdaNoArgumentDemo {
	public static void main(String[] args) {
		Supplier<String> message = () -> "Hello, Lambda";
		System.out.println(message.get());
	}
}
