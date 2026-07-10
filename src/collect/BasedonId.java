package collect;

import java.util.Comparator;

public class BasedonId implements Comparator<TataProduct> {

	@Override
	public int compare(TataProduct o1, TataProduct o2) {
	
		return o1.id-o2.id;
	}
	

}
