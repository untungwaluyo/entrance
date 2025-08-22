package I7;

import W7.b;
import java.util.AbstractList;
import java.util.List;

public abstract class g extends AbstractList implements List, b {
    public abstract int a();

    public abstract Object b(int i6);

    public final /* bridge */ Object remove(int i6) {
        return b(i6);
    }

    public final /* bridge */ int size() {
        return a();
    }
}
