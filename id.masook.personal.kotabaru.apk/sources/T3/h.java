package T3;

import K5.e;
import java.util.Objects;

public final class h extends d {

    /* renamed from: e  reason: collision with root package name */
    public static final h f5465e = new h(0, new Object[0]);

    /* renamed from: c  reason: collision with root package name */
    public final transient Object[] f5466c;

    /* renamed from: d  reason: collision with root package name */
    public final transient int f5467d;

    public h(int i6, Object[] objArr) {
        this.f5466c = objArr;
        this.f5467d = i6;
    }

    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f5466c;
        int i6 = this.f5467d;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    public final Object[] b() {
        return this.f5466c;
    }

    public final int c() {
        return this.f5467d;
    }

    public final int f() {
        return 0;
    }

    public final Object get(int i6) {
        e.d(i6, this.f5467d);
        Object obj = this.f5466c[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final int size() {
        return this.f5467d;
    }
}
