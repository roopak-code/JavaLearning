package OptionalClassDemo;

import java.util.Optional;

public class OptionalIfPresentOrElseDemo {

	public static void main(String[] args) {

		Optional<String> nameContainer = getName();

		nameContainer.ifPresent(val -> {
			// Logic
			System.out.println(val.toUpperCase());
		});

		nameContainer.ifPresentOrElse((val) -> {
			System.out.println(val.toUpperCase());
		}, () -> {
			System.out.println("Value is not available");
		});

	}

	public static Optional<String> getName() {

		String name = null;

		Optional<String> value = null;

		if (name == null) {
			value = Optional.empty();
		} else {
			value = Optional.of(name);
		}
		return value;
	}

}
