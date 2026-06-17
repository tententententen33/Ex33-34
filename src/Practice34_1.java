import java.util.function.Consumer;

public class Practice34_1 {
	public static void main(String[] args) {
		Consumer<String> output = value -> {
			System.out.println("[" + value + "]");
		};
		
		output.accept("Java");
		output.accept("Silver");
	}
}
