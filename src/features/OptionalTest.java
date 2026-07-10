package features;

import java.util.Optional;

public class OptionalTest {
public static void main(String[] args) {
	Optional<String>opt=Optional.of(".Sagar");
	System.out.println(opt);
	
	
	Optional<String>opt2=Optional.ofNullable("Gk");
	System.out.println(opt2);
	
	String s=null;
	if(s!=null) {
		System.out.println(s.toUpperCase());
	}else {
		System.out.println("Data ledu ayya ...");
	}
	if(opt2.isPresent()) {
		System.out.println(opt2.get().toUpperCase());
	}else {
		System.out.println("mayya data ledu raa");
	}
	
	Object opt3=Optional.ofNullable("nene rara").orElse("enni sarlu cheppali raa data ledu ani");
	System.out.println(opt3);
	Object opt4=Optional.ofNullable(null).orElseThrow(()->new RuntimeException("Data null raa mamaa"));
	System.out.println(opt4);
	Object otp5=Optional.ofNullable(null).orElseThrow(RuntimeException::new);
	System.out.println(otp5);
}
}
