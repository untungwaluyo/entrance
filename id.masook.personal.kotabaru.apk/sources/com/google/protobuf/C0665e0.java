package com.google.protobuf;

import android.support.v4.media.session.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.e0  reason: case insensitive filesystem */
public final class C0665e0 extends C0661d implements C0683k0, RandomAccess, V0 {

    /* renamed from: d  reason: collision with root package name */
    public static final C0665e0 f14491d = new C0665e0(new int[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public int[] f14492b;

    /* renamed from: c  reason: collision with root package name */
    public int f14493c;

    public C0665e0() {
        this(new int[10], 0, true);
    }

    public final void add(int i6, Object obj) {
        int i9;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i6 < 0 || i6 > (i9 = this.f14493c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14493c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        int[] iArr = this.f14492b;
        if (i9 < iArr.length) {
            System.arraycopy(iArr, i6, iArr, i6 + 1, i9 - i6);
        } else {
            int[] iArr2 = new int[(((i9 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            System.arraycopy(this.f14492b, i6, iArr2, i6 + 1, this.f14493c - i6);
            this.f14492b = iArr2;
        }
        this.f14492b[i6] = intValue;
        this.f14493c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        a();
        Charset charset = C0690n0.f14517a;
        collection.getClass();
        if (!(collection instanceof C0665e0)) {
            return super.addAll(collection);
        }
        C0665e0 e0Var = (C0665e0) collection;
        int i6 = e0Var.f14493c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f14493c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            int[] iArr = this.f14492b;
            if (i10 > iArr.length) {
                this.f14492b = Arrays.copyOf(iArr, i10);
            }
            System.arraycopy(e0Var.f14492b, 0, this.f14492b, this.f14493c, e0Var.f14493c);
            this.f14493c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(int i6) {
        a();
        int i9 = this.f14493c;
        int[] iArr = this.f14492b;
        if (i9 == iArr.length) {
            int[] iArr2 = new int[(((i9 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            this.f14492b = iArr2;
        }
        int[] iArr3 = this.f14492b;
        int i10 = this.f14493c;
        this.f14493c = i10 + 1;
        iArr3[i10] = i6;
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
        if (!(obj instanceof C0665e0)) {
            return super.equals(obj);
        }
        C0665e0 e0Var = (C0665e0) obj;
        if (this.f14493c != e0Var.f14493c) {
            return false;
        }
        int[] iArr = e0Var.f14492b;
        for (int i6 = 0; i6 < this.f14493c; i6++) {
            if (this.f14492b[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f14493c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14493c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final int g(int i6) {
        f(i6);
        return this.f14492b[i6];
    }

    public final Object get(int i6) {
        return Integer.valueOf(g(i6));
    }

    public final int h(int i6, int i9) {
        a();
        f(i6);
        int[] iArr = this.f14492b;
        int i10 = iArr[i6];
        iArr[i6] = i9;
        return i10;
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f14493c; i9++) {
            i6 = (i6 * 31) + this.f14492b[i9];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f14493c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f14492b[i9] == intValue) {
                return i9;
            }
        }
        return -1;
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14493c) {
            return new C0665e0(Arrays.copyOf(this.f14492b, i6), this.f14493c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        f(i6);
        int[] iArr = this.f14492b;
        int i9 = iArr[i6];
        int i10 = this.f14493c;
        if (i6 < i10 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i10 - i6) - 1);
        }
        this.f14493c--;
        this.modCount++;
        return Integer.valueOf(i9);
    }

    public final void removeRange(int i6, int i9) {
        a();
        if (i9 >= i6) {
            int[] iArr = this.f14492b;
            System.arraycopy(iArr, i9, iArr, i6, this.f14493c - i9);
            this.f14493c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        return Integer.valueOf(h(i6, ((Integer) obj).intValue()));
    }

    public final int size() {
        return this.f14493c;
    }

    public C0665e0(int[] iArr, int i6, boolean z9) {
        super(z9);
        this.f14492b = iArr;
        this.f14493c = i6;
    }

    public final boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
