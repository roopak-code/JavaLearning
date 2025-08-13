package OptionalClassDemo;

import java.util.Optional;

public class UpperCaseValues {

	public static void main(String[] args) {
		Optional<String> name = getName();
		if (name.isPresent()) {

			String str = name.get();
			str = str.toUpperCase();
			System.out.println(str);
		}

	}

	public static Optional<String> getName() {
		
		String name="Roopak";

		Optional<String> value = Optional.of(name);
		return value;
	}

}
