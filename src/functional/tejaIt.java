package functional;

	@FunctionalInterface
	public interface tejaIt{
		public abstract String tagline(String val);
		
		  public static void main(String[] args) {
			  tejaIt t1=new tejaIt() {
				
				@Override
				public String tagline(String val) {
					return " GkIT ".concat(val);
				}
			};
			
			
			 tejaIt t2= val->  " GkIT ".concat(val);
			String name1=t2.tagline("Sagar fullStack devp!");
			System.out.println(name1);
		// to achieve functional programming will use lambda
	}   // no need to provide object or new constructor to lambda
	}   // we no need to provide method and return type 
      // we no need to provide  curly braces