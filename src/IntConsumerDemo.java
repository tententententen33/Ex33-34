import java.util.function.IntConsumer;

public class IntConsumerDemo {
	public static void main(String[] args) {
		IntConsumer printDouble = value -> System.out.println(value * 2);
		
		printDouble.accept(10);
		printDouble.accept(25);
	}
}
