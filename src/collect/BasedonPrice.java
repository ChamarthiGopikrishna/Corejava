package collect;

import java.util.Comparator;

public class BasedonPrice implements Comparator<TataProduct> {

	@Override
	public int compare(TataProduct o1, TataProduct o2) {
		// 
		return o1.price-o2.price;
	}

}
