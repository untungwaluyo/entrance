package T3;

import Q2.e;
import java.util.Iterator;

public final class n extends f {

    /* renamed from: i  reason: collision with root package name */
    public static final Object[] f5484i;
    public static final n j;

    /* renamed from: d  reason: collision with root package name */
    public final transient Object[] f5485d;

    /* renamed from: e  reason: collision with root package name */
    public final transient int f5486e;

    /* renamed from: f  reason: collision with root package name */
    public final transient Object[] f5487f;

    /* renamed from: g  reason: collision with root package name */
    public final transient int f5488g;

    /* renamed from: h  reason: collision with root package name */
    public final transient int f5489h;

    static {
        Object[] objArr = new Object[0];
        f5484i = objArr;
        j = new n(0, 0, 0, objArr, objArr);
    }

    public n(int i6, int i9, int i10, Object[] objArr, Object[] objArr2) {
        this.f5485d = objArr;
        this.f5486e = i6;
        this.f5487f = objArr2;
        this.f5488g = i9;
        this.f5489h = i10;
    }

    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f5485d;
        int i6 = this.f5489h;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    public final Object[] b() {
        return this.f5485d;
    }

    public final int c() {
        return this.f5489h;
    }

    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f5487f;
            if (objArr.length != 0) {
                int z9 = e.z(obj.hashCode());
                while (true) {
                    int i6 = z9 & this.f5488g;
                    Object obj2 = objArr[i6];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    z9 = i6 + 1;
                }
            }
        }
        return false;
    }

    public final int f() {
        return 0;
    }

    public final int hashCode() {
        return this.f5486e;
    }

    public final Iterator iterator() {
        return g().listIterator(0);
    }

    public final d j() {
        return d.g(this.f5489h, this.f5485d);
    }

    public final int size() {
        return this.f5489h;
    }
}
