package com.google.protobuf;

import android.support.v4.media.session.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.x0  reason: case insensitive filesystem */
public final class C0709x0 extends C0661d implements C0686l0, RandomAccess, V0 {

    /* renamed from: d  reason: collision with root package name */
    public static final C0709x0 f14583d = new C0709x0(new long[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public long[] f14584b;

    /* renamed from: c  reason: collision with root package name */
    public int f14585c;

    public C0709x0() {
        this(new long[10], 0, true);
    }

    public final void add(int i6, Object obj) {
        int i9;
        long longValue = ((Long) obj).longValue();
        a();
        if (i6 < 0 || i6 > (i9 = this.f14585c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14585c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        long[] jArr = this.f14584b;
        if (i9 < jArr.length) {
            System.arraycopy(jArr, i6, jArr, i6 + 1, i9 - i6);
        } else {
            long[] jArr2 = new long[(((i9 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            System.arraycopy(this.f14584b, i6, jArr2, i6 + 1, this.f14585c - i6);
            this.f14584b = jArr2;
        }
        this.f14584b[i6] = longValue;
        this.f14585c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        a();
        Charset charset = C0690n0.f14517a;
        collection.getClass();
        if (!(collection instanceof C0709x0)) {
            return super.addAll(collection);
        }
        C0709x0 x0Var = (C0709x0) collection;
        int i6 = x0Var.f14585c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f14585c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            long[] jArr = this.f14584b;
            if (i10 > jArr.length) {
                this.f14584b = Arrays.copyOf(jArr, i10);
            }
            System.arraycopy(x0Var.f14584b, 0, this.f14584b, this.f14585c, x0Var.f14585c);
            this.f14585c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(long j) {
        a();
        int i6 = this.f14585c;
        long[] jArr = this.f14584b;
        if (i6 == jArr.length) {
            long[] jArr2 = new long[(((i6 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            this.f14584b = jArr2;
        }
        long[] jArr3 = this.f14584b;
        int i9 = this.f14585c;
        this.f14585c = i9 + 1;
        jArr3[i9] = j;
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
        if (!(obj instanceof C0709x0)) {
            return super.equals(obj);
        }
        C0709x0 x0Var = (C0709x0) obj;
        if (this.f14585c != x0Var.f14585c) {
            return false;
        }
        long[] jArr = x0Var.f14584b;
        for (int i6 = 0; i6 < this.f14585c; i6++) {
            if (this.f14584b[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f14585c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14585c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final Object get(int i6) {
        f(i6);
        return Long.valueOf(this.f14584b[i6]);
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f14585c; i9++) {
            i6 = (i6 * 31) + C0690n0.b(this.f14584b[i9]);
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f14585c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f14584b[i9] == longValue) {
                return i9;
            }
        }
        return -1;
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14585c) {
            return new C0709x0(Arrays.copyOf(this.f14584b, i6), this.f14585c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        f(i6);
        long[] jArr = this.f14584b;
        long j = jArr[i6];
        int i9 = this.f14585c;
        if (i6 < i9 - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i9 - i6) - 1);
        }
        this.f14585c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    public final void removeRange(int i6, int i9) {
        a();
        if (i9 >= i6) {
            long[] jArr = this.f14584b;
            System.arraycopy(jArr, i9, jArr, i6, this.f14585c - i9);
            this.f14585c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        f(i6);
        long[] jArr = this.f14584b;
        long j = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.f14585c;
    }

    public C0709x0(long[] jArr, int i6, boolean z9) {
        super(z9);
        this.f14584b = jArr;
        this.f14585c = i6;
    }

    public final boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }
}
