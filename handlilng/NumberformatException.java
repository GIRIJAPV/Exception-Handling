package handlilng;

public class NumberformatException {
	public static void main(String[] args) {
		String value="abc";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("invalid format");
			System.out.println(e.getMessage());
		}
	}

}
