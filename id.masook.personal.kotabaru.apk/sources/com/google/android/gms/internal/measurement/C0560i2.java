package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.i2  reason: case insensitive filesystem */
public final class C0560i2 extends T1 implements RandomAccess, C0575l2, E2 {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f13558d;

    /* renamed from: e  reason: collision with root package name */
    public static final C0560i2 f13559e;

    /* renamed from: b  reason: collision with root package name */
    public int[] f13560b;

    /* renamed from: c  reason: collision with root package name */
    public int f13561c;

    static {
        int[] iArr = new int[0];
        f13558d = iArr;
        f13559e = new C0560i2(iArr, 0, false);
    }

    public C0560i2(int[] iArr, int i6, boolean z9) {
        super(z9);
        this.f13560b = iArr;
        this.f13561c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        int intValue = ((Integer) obj).intValue();
        c();
        if (i6 < 0 || i6 > (i9 = this.f13561c)) {
            throw new IndexOutOfBoundsException(V1.a(this.f13561c, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i10 = i6 + 1;
        int[] iArr = this.f13560b;
        int length = iArr.length;
        if (i9 < length) {
            System.arraycopy(iArr, i6, iArr, i10, i9 - i6);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f13560b, 0, iArr2, 0, i6);
            System.arraycopy(this.f13560b, i6, iArr2, i10, this.f13561c - i6);
            this.f13560b = iArr2;
        }
        this.f13560b[i6] = intValue;
        this.f13561c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        c();
        Charset charset = C0590o2.f13600a;
        collection.getClass();
        if (!(collection instanceof C0560i2)) {
            return super.addAll(collection);
        }
        C0560i2 i2Var = (C0560i2) collection;
        int i6 = i2Var.f13561c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f13561c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            int[] iArr = this.f13560b;
            if (i10 > iArr.length) {
                this.f13560b = Arrays.copyOf(iArr, i10);
            }
            System.arraycopy(i2Var.f13560b, 0, this.f13560b, this.f13561c, i2Var.f13561c);
            this.f13561c = i10;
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
        if (!(obj instanceof C0560i2)) {
            return super.equals(obj);
        }
        C0560i2 i2Var = (C0560i2) obj;
        if (this.f13561c != i2Var.f13561c) {
            return false;
        }
        int[] iArr = i2Var.f13560b;
        for (int i6 = 0; i6 < this.f13561c; i6++) {
            if (this.f13560b[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C0560i2 t(int i6) {
        int[] iArr;
        if (i6 >= this.f13561c) {
            if (i6 == 0) {
                iArr = f13558d;
            } else {
                iArr = Arrays.copyOf(this.f13560b, i6);
            }
            return new C0560i2(iArr, this.f13561c, true);
        }
        throw new IllegalArgumentException();
    }

    public final int g(int i6) {
        j(i6);
        return this.f13560b[i6];
    }

    public final /* synthetic */ Object get(int i6) {
        j(i6);
        return Integer.valueOf(this.f13560b[i6]);
    }

    public final void h(int i6) {
        c();
        int i9 = this.f13561c;
        int length = this.f13560b.length;
        if (i9 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f13560b, 0, iArr, 0, this.f13561c);
            this.f13560b = iArr;
        }
        int[] iArr2 = this.f13560b;
        int i10 = this.f13561c;
        this.f13561c = i10 + 1;
        iArr2[i10] = i6;
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f13561c; i9++) {
            i6 = (i6 * 31) + this.f13560b[i9];
        }
        return i6;
    }

    public final void i(int i6) {
        int length = this.f13560b.length;
        if (i6 > length) {
            if (length != 0) {
                while (length < i6) {
                    length = Math.max(((length * 3) / 2) + 1, 10);
                }
                this.f13560b = Arrays.copyOf(this.f13560b, length);
                return;
            }
            this.f13560b = new int[Math.max(i6, 10)];
        }
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f13561c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f13560b[i9] == intValue) {
                return i9;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 < 0 || i6 >= this.f13561c) {
            throw new IndexOutOfBoundsException(V1.a(this.f13561c, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        j(i6);
        int[] iArr = this.f13560b;
        int i9 = iArr[i6];
        int i10 = this.f13561c;
        if (i6 < i10 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i10 - i6) - 1);
        }
        this.f13561c--;
        this.modCount++;
        return Integer.valueOf(i9);
    }

    public final void removeRange(int i6, int i9) {
        c();
        if (i9 >= i6) {
            int[] iArr = this.f13560b;
            System.arraycopy(iArr, i9, iArr, i6, this.f13561c - i9);
            this.f13561c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        c();
        j(i6);
        int[] iArr = this.f13560b;
        int i9 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i9);
    }

    public final int size() {
        return this.f13561c;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
