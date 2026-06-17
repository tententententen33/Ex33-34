
public class AnonymousTolambdaBefore {
	public static void walkArray(String[] data, Output output) {
		for(String value : data) {
			output.print(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"春はあけぼの", "夏は夜", "秋は夕暮れ"};
		
		walkArray(data, new Output() {
			@Override
			public void print(String str) {
				System.out.println("[" + str + "]");
			}
		});
	}
		
}
