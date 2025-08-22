package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.t2  reason: case insensitive filesystem */
public final class C0614t2 extends T1 implements RandomAccess, C0580m2, E2 {

    /* renamed from: d  reason: collision with root package name */
    public static final long[] f13643d;

    /* renamed from: e  reason: collision with root package name */
    public static final C0614t2 f13644e;

    /* renamed from: b  reason: collision with root package name */
    public long[] f13645b;

    /* renamed from: c  reason: collision with root package name */
    public int f13646c;

    static {
        long[] jArr = new long[0];
        f13643d = jArr;
        f13644e = new C0614t2(jArr, 0, false);
    }

    public C0614t2(long[] jArr, int i6, boolean z9) {
        super(z9);
        this.f13645b = jArr;
        this.f13646c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        long longValue = ((Long) obj).longValue();
        c();
        if (i6 < 0 || i6 > (i9 = this.f13646c)) {
            throw new IndexOutOfBoundsException(V1.a(this.f13646c, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i10 = i6 + 1;
        long[] jArr = this.f13645b;
        int length = jArr.length;
        if (i9 < length) {
            System.arraycopy(jArr, i6, jArr, i10, i9 - i6);
        } else {
            long[] jArr2 = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f13645b, 0, jArr2, 0, i6);
            System.arraycopy(this.f13645b, i6, jArr2, i10, this.f13646c - i6);
            this.f13645b = jArr2;
        }
        this.f13645b[i6] = longValue;
        this.f13646c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        c();
        Charset charset = C0590o2.f13600a;
        collection.getClass();
        if (!(collection instanceof C0614t2)) {
            return super.addAll(collection);
        }
        C0614t2 t2Var = (C0614t2) collection;
        int i6 = t2Var.f13646c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f13646c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            long[] jArr = this.f13645b;
            if (i10 > jArr.length) {
                this.f13645b = Arrays.copyOf(jArr, i10);
            }
            System.arraycopy(t2Var.f13645b, 0, this.f13645b, this.f13646c, t2Var.f13646c);
            this.f13646c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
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
        if (!(obj instanceof C0614t2)) {
            return super.equals(obj);
        }
        C0614t2 t2Var = (C0614t2) obj;
        if (this.f13646c != t2Var.f13646c) {
            return false;
        }
        long[] jArr = t2Var.f13645b;
        for (int i6 = 0; i6 < this.f13646c; i6++) {
            if (this.f13645b[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final long f(int i6) {
        j(i6);
        return this.f13645b[i6];
    }

    /* renamed from: g */
    public final C0614t2 t(int i6) {
        long[] jArr;
        if (i6 >= this.f13646c) {
            if (i6 == 0) {
                jArr = f13643d;
            } else {
                jArr = Arrays.copyOf(this.f13645b, i6);
            }
            return new C0614t2(jArr, this.f13646c, true);
        }
        throw new IllegalArgumentException();
    }

    public final /* synthetic */ Object get(int i6) {
        j(i6);
        return Long.valueOf(this.f13645b[i6]);
    }

    public final void h(long j) {
        c();
        int i6 = this.f13646c;
        int length = this.f13645b.length;
        if (i6 == length) {
            long[] jArr = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f13645b, 0, jArr, 0, this.f13646c);
            this.f13645b = jArr;
        }
        long[] jArr2 = this.f13645b;
        int i9 = this.f13646c;
        this.f13646c = i9 + 1;
        jArr2[i9] = j;
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f13646c; i9++) {
            long j = this.f13645b[i9];
            Charset charset = C0590o2.f13600a;
            i6 = (i6 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i6;
    }

    public final void i(int i6) {
        int length = this.f13645b.length;
        if (i6 > length) {
            if (length != 0) {
                while (length < i6) {
                    length = Math.max(((length * 3) / 2) + 1, 10);
                }
                this.f13645b = Arrays.copyOf(this.f13645b, length);
                return;
            }
            this.f13645b = new long[Math.max(i6, 10)];
        }
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f13646c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f13645b[i9] == longValue) {
                return i9;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 < 0 || i6 >= this.f13646c) {
            throw new IndexOutOfBoundsException(V1.a(this.f13646c, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        j(i6);
        long[] jArr = this.f13645b;
        long j = jArr[i6];
        int i9 = this.f13646c;
        if (i6 < i9 - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i9 - i6) - 1);
        }
        this.f13646c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    public final void removeRange(int i6, int i9) {
        c();
        if (i9 >= i6) {
            long[] jArr = this.f13645b;
            System.arraycopy(jArr, i9, jArr, i6, this.f13646c - i9);
            this.f13646c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        c();
        j(i6);
        long[] jArr = this.f13645b;
        long j = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.f13646c;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Long) obj).longValue());
        return true;
    }
}
