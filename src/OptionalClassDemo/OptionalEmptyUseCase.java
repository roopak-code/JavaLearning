package OptionalClassDemo;

import java.util.Optional;

public class OptionalEmptyUseCase {

	public static void main(String[] args) {
		Optional<String> name = getName();
		if (name.isPresent()) {

			String str = name.get();
			str = str.toUpperCase();
			System.out.println(str);
		}else {
			System.out.println("Value is not available");
		}
		
		if (name.isEmpty()) {
			System.out.println("Yes, Empty");
		}else {
			System.out.println(name.get().toUpperCase());
		}

	}

	public static Optional<String> getName() {
		
		String name=null;
		

		Optional<String> value = null;
		
		if (name==null) {
			value=Optional.empty();
		}else {
			value=Optional.of(name);
		}
		return value;
	}

}
