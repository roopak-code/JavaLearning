package OptionalClassDemo;

import java.util.Optional;

public class OptionalOrElseMethods {

	public static void main(String[] args) {

		Optional<String> name = getName();

		// Or()
		// If value is present, returns same optional object
		// If value is not present
		// Then supplier functionality will produce another optional with value

		String result = name.or(() -> {
			return Optional.of("Java Optional or Value");
		}

		).get();

		System.out.println(result);

		// orElse()
		// If value is present, return that value
		// If value is not present, we can configure another value and is returned

		name.orElse(result);

		// orElseGet()

		result = name.orElseGet(

				// Supplier : returning different values at different times
				() -> {
					return "This is orElseGet Value";
				});

		System.out.println(result);
		
		// OrElseThrow
		// If a value is present, return the value
		// otherwise throw no such element exception
		
		result=name.orElseThrow();
		
		System.out.println(result);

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
