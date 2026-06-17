import java.util.function.Supplier;

public class SupplierNoArgumentDemo {
	public static void main(String[] args) {
		Supplier<String> message = () -> "今日もJavaを進めます";
		System.out.println(message.get());
	}
}
