import java.util.function.Consumer;

public class ConsumerBasic {
	public static void main(String[] args) {
		Consumer<String> printBracket = value -> System.out.println("[" + value + "]");
		
		printBracket.accept("Java");
		printBracket.accept("Silver");
	}
}
