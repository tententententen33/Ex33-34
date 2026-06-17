import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionPredicateSupplierDemo {
	public static void main(String[] args) {
		Function<String, Integer> length = text -> text.length();
		Predicate<String> longWord = text -> text.length() >= 5;
		Supplier<String> greeting = () -> "こんにちは、ラムダ式";
		
		System.out.println(length.apply("Java"));
		System.out.println(longWord.test("Silver"));
		System.out.println(greeting.get());
	}
}
