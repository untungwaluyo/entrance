package T3;

import K5.e;
import java.util.AbstractMap;
import java.util.Objects;

public final class i extends d {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j f5468c;

    public i(j jVar) {
        this.f5468c = jVar;
    }

    public final Object get(int i6) {
        j jVar = this.f5468c;
        e.d(i6, jVar.f5471f);
        int i9 = i6 * 2;
        Object[] objArr = jVar.f5470e;
        Object obj = objArr[i9];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i9 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final int size() {
        return this.f5468c.f5471f;
    }
}
