package T3;

import K5.e;
import java.util.Objects;

public final class l extends d {

    /* renamed from: c  reason: collision with root package name */
    public final transient Object[] f5474c;

    /* renamed from: d  reason: collision with root package name */
    public final transient int f5475d;

    /* renamed from: e  reason: collision with root package name */
    public final transient int f5476e;

    public l(Object[] objArr, int i6, int i9) {
        this.f5474c = objArr;
        this.f5475d = i6;
        this.f5476e = i9;
    }

    public final Object get(int i6) {
        e.d(i6, this.f5476e);
        Object obj = this.f5474c[(i6 * 2) + this.f5475d];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final int size() {
        return this.f5476e;
    }
}
