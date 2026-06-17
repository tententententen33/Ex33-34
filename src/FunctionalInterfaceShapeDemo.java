import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class FunctionalInterfaceShapeDemo {
	public static void main(String[] args) {
		Consumer<String> print = value -> System.out.println(value);
		Function<String, Integer> length = value -> value.length();
		Predicate<String> longWord = value -> value.length() >= 5;
		Supplier<String> message = () -> "Lambda Practice";
		
		print.accept("Java");
		System.out.println(length.apply("Silver"));
		System.out.println(longWord.test("Lambda"));
		System.out.println(message.get());
	}
}
