package H0;

import android.util.SparseArray;
import java.util.Set;

public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    public SparseArray f1637a;

    /* renamed from: b  reason: collision with root package name */
    public int f1638b;

    /* renamed from: c  reason: collision with root package name */
    public Set f1639c;

    public final c0 a(int i6) {
        SparseArray sparseArray = this.f1637a;
        c0 c0Var = (c0) sparseArray.get(i6);
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0();
        sparseArray.put(i6, c0Var2);
        return c0Var2;
    }
}
