@FunctionalInterface
interface Output {
	void print(String str);
}

public class Review32To33 {
	public static void walkArray(String[] data, Output output) {
		for(String value : data) {
			output.print(value);
		}
	}
	
	static void addQuote(String value) {
		System.out.println("[" + value + "]");
	}
	
	public static void main(String[] args) {
		String[] data = {"春はあけぼの", "夏は夜", "秋は夕暮れ"};
		walkArray(data, Review32To33::addQuote);
	}
}
