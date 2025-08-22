package V2;

import java.util.Objects;
import l1.C1393f;

public final class w extends v {

    /* renamed from: e  reason: collision with root package name */
    public static final w f5955e = new w(0, new Object[0]);

    /* renamed from: c  reason: collision with root package name */
    public final transient Object[] f5956c;

    /* renamed from: d  reason: collision with root package name */
    public final transient int f5957d;

    public w(int i6, Object[] objArr) {
        this.f5956c = objArr;
        this.f5957d = i6;
    }

    public final Object[] a() {
        return this.f5956c;
    }

    public final int b() {
        return 0;
    }

    public final int c() {
        return this.f5957d;
    }

    public final boolean f() {
        return false;
    }

    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f5956c;
        int i6 = this.f5957d;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    public final Object get(int i6) {
        C1393f.y(i6, this.f5957d);
        Object obj = this.f5956c[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final int size() {
        return this.f5957d;
    }
}
