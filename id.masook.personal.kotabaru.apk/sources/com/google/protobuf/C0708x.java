package com.google.protobuf;

import android.support.v4.media.session.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.x  reason: case insensitive filesystem */
public final class C0708x extends C0661d implements C0671g0, RandomAccess, V0 {

    /* renamed from: d  reason: collision with root package name */
    public static final C0708x f14580d = new C0708x(new double[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public double[] f14581b;

    /* renamed from: c  reason: collision with root package name */
    public int f14582c;

    public C0708x(double[] dArr, int i6, boolean z9) {
        super(z9);
        this.f14581b = dArr;
        this.f14582c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        double doubleValue = ((Double) obj).doubleValue();
        a();
        if (i6 < 0 || i6 > (i9 = this.f14582c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14582c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        double[] dArr = this.f14581b;
        if (i9 < dArr.length) {
            System.arraycopy(dArr, i6, dArr, i6 + 1, i9 - i6);
        } else {
            double[] dArr2 = new double[(((i9 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i6);
            System.arraycopy(this.f14581b, i6, dArr2, i6 + 1, this.f14582c - i6);
            this.f14581b = dArr2;
        }
        this.f14581b[i6] = doubleValue;
        this.f14582c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        a();
        Charset charset = C0690n0.f14517a;
        collection.getClass();
        if (!(collection instanceof C0708x)) {
            return super.addAll(collection);
        }
        C0708x xVar = (C0708x) collection;
        int i6 = xVar.f14582c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f14582c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            double[] dArr = this.f14581b;
            if (i10 > dArr.length) {
                this.f14581b = Arrays.copyOf(dArr, i10);
            }
            System.arraycopy(xVar.f14581b, 0, this.f14581b, this.f14582c, xVar.f14582c);
            this.f14582c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(double d9) {
        a();
        int i6 = this.f14582c;
        double[] dArr = this.f14581b;
        if (i6 == dArr.length) {
            double[] dArr2 = new double[(((i6 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i6);
            this.f14581b = dArr2;
        }
        double[] dArr3 = this.f14581b;
        int i9 = this.f14582c;
        this.f14582c = i9 + 1;
        dArr3[i9] = d9;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0708x)) {
            return super.equals(obj);
        }
        C0708x xVar = (C0708x) obj;
        if (this.f14582c != xVar.f14582c) {
            return false;
        }
        double[] dArr = xVar.f14581b;
        for (int i6 = 0; i6 < this.f14582c; i6++) {
            if (Double.doubleToLongBits(this.f14581b[i6]) != Double.doubleToLongBits(dArr[i6])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f14582c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14582c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final double g(int i6) {
        f(i6);
        return this.f14581b[i6];
    }

    public final Object get(int i6) {
        return Double.valueOf(g(i6));
    }

    public final double h(int i6, double d9) {
        a();
        f(i6);
        double[] dArr = this.f14581b;
        double d10 = dArr[i6];
        dArr[i6] = d9;
        return d10;
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f14582c; i9++) {
            i6 = (i6 * 31) + C0690n0.b(Double.doubleToLongBits(this.f14581b[i9]));
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i6 = this.f14582c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f14581b[i9] == doubleValue) {
                return i9;
            }
        }
        return -1;
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14582c) {
            return new C0708x(Arrays.copyOf(this.f14581b, i6), this.f14582c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        f(i6);
        double[] dArr = this.f14581b;
        double d9 = dArr[i6];
        int i9 = this.f14582c;
        if (i6 < i9 - 1) {
            System.arraycopy(dArr, i6 + 1, dArr, i6, (i9 - i6) - 1);
        }
        this.f14582c--;
        this.modCount++;
        return Double.valueOf(d9);
    }

    public final void removeRange(int i6, int i9) {
        a();
        if (i9 >= i6) {
            double[] dArr = this.f14581b;
            System.arraycopy(dArr, i9, dArr, i6, this.f14582c - i9);
            this.f14582c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        return Double.valueOf(h(i6, ((Double) obj).doubleValue()));
    }

    public final int size() {
        return this.f14582c;
    }

    public final boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }
}
