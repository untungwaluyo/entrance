package I7;

import android.support.v4.media.session.h;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import k8.u;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

public final class A extends f implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f2802a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2803b;

    /* renamed from: c  reason: collision with root package name */
    public int f2804c;

    /* renamed from: d  reason: collision with root package name */
    public int f2805d;

    public A(int i6, Object[] objArr) {
        this.f2802a = objArr;
        if (i6 < 0) {
            throw new IllegalArgumentException(j.e(i6, "ring buffer filled size should not be negative but it is ").toString());
        } else if (i6 <= objArr.length) {
            this.f2803b = objArr.length;
            this.f2805d = i6;
        } else {
            StringBuilder r7 = h.r(i6, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            r7.append(objArr.length);
            throw new IllegalArgumentException(r7.toString().toString());
        }
    }

    public final int a() {
        return this.f2805d;
    }

    public final void b(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException(j.e(i6, "n shouldn't be negative but it is ").toString());
        } else if (i6 > this.f2805d) {
            StringBuilder r7 = h.r(i6, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            r7.append(this.f2805d);
            throw new IllegalArgumentException(r7.toString().toString());
        } else if (i6 > 0) {
            int i9 = this.f2804c;
            int i10 = this.f2803b;
            int i11 = (i9 + i6) % i10;
            Object[] objArr = this.f2802a;
            if (i9 > i11) {
                m.e0(objArr, (u) null, i9, i10);
                Arrays.fill(objArr, 0, i11, (Object) null);
            } else {
                m.e0(objArr, (u) null, i9, i11);
            }
            this.f2804c = i11;
            this.f2805d -= i6;
        }
    }

    public final Object get(int i6) {
        int a3 = a();
        if (i6 < 0 || i6 >= a3) {
            throw new IndexOutOfBoundsException(h.m(i6, a3, "index: ", ", size: "));
        }
        return this.f2802a[(this.f2804c + i6) % this.f2803b];
    }

    public final Iterator iterator() {
        return new z(this);
    }

    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        k.f(objArr, "array");
        int length = objArr.length;
        int i6 = this.f2805d;
        if (length < i6) {
            objArr = Arrays.copyOf(objArr, i6);
            k.e(objArr, "copyOf(...)");
        }
        int i9 = this.f2805d;
        int i10 = this.f2804c;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            objArr2 = this.f2802a;
            if (i12 < i9 && i10 < this.f2803b) {
                objArr[i12] = objArr2[i10];
                i12++;
                i10++;
            }
        }
        while (i12 < i9) {
            objArr[i12] = objArr2[i11];
            i12++;
            i11++;
        }
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
