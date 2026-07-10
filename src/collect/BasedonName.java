package collect;

import java.util.Comparator;

public class BasedonName implements Comparator<TataProduct>{

	@Override
	public int compare(TataProduct o1, TataProduct o2) {
		return o1.Name.compareTo(o2.Name);
	}

}
