import java.util.function.Consumer;

public class AnonymousVersion {
	public static void walkArray(String[] data, Consumer<String> action) {
		for(String value : data) {
			action.accept(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"Java", "Silver", "Lambda"};
		
		walkArray(data, new Consumer<String>() {
			@Override
			public void accept(String value) {
				System.out.println("[" + value + "]");
			}
		});
	}
}
