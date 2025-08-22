package S4;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.j;

public final class p extends q implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5322a = new ArrayList();

    public final String a() {
        ArrayList arrayList = this.f5322a;
        int size = arrayList.size();
        if (size == 1) {
            return ((q) arrayList.get(0)).a();
        }
        throw new IllegalStateException(j.e(size, "Array must have size 1, but has size "));
    }

    public final boolean equals(Object obj) {
        if (obj == this || ((obj instanceof p) && ((p) obj).f5322a.equals(this.f5322a))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5322a.hashCode();
    }

    public final Iterator iterator() {
        return this.f5322a.iterator();
    }
}
