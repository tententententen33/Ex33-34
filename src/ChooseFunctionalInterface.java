import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class ChooseFunctionalInterface {
	public static void main(String[] args) {
		Function<String, Integer> toLength = text -> text.length();
		Predicate<Integer> isPass = score -> score >= 60;
		Supplier<Double> pi = () -> 3.14;
		
		System.out.println("Javaの文字数: " + toLength.apply("Java"));
		System.out.println("75点は合格か: " + isPass.test(75));
		System.out.println("円周率の簡易値: " + pi.get());
	}
}
