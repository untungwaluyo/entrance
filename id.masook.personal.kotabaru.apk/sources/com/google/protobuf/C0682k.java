package com.google.protobuf;

import android.support.v4.media.session.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.k  reason: case insensitive filesystem */
public final class C0682k extends C0661d implements C0668f0, RandomAccess, V0 {

    /* renamed from: d  reason: collision with root package name */
    public static final C0682k f14510d = new C0682k(new boolean[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public boolean[] f14511b;

    /* renamed from: c  reason: collision with root package name */
    public int f14512c;

    public C0682k(boolean[] zArr, int i6, boolean z9) {
        super(z9);
        this.f14511b = zArr;
        this.f14512c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i6 < 0 || i6 > (i9 = this.f14512c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14512c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        boolean[] zArr = this.f14511b;
        if (i9 < zArr.length) {
            System.arraycopy(zArr, i6, zArr, i6 + 1, i9 - i6);
        } else {
            boolean[] zArr2 = new boolean[(((i9 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i6);
            System.arraycopy(this.f14511b, i6, zArr2, i6 + 1, this.f14512c - i6);
            this.f14511b = zArr2;
        }
        this.f14511b[i6] = booleanValue;
        this.f14512c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        a();
        Charset charset = C0690n0.f14517a;
        collection.getClass();
        if (!(collection instanceof C0682k)) {
            return super.addAll(collection);
        }
        C0682k kVar = (C0682k) collection;
        int i6 = kVar.f14512c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f14512c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            boolean[] zArr = this.f14511b;
            if (i10 > zArr.length) {
                this.f14511b = Arrays.copyOf(zArr, i10);
            }
            System.arraycopy(kVar.f14511b, 0, this.f14511b, this.f14512c, kVar.f14512c);
            this.f14512c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(boolean z9) {
        a();
        int i6 = this.f14512c;
        boolean[] zArr = this.f14511b;
        if (i6 == zArr.length) {
            boolean[] zArr2 = new boolean[(((i6 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i6);
            this.f14511b = zArr2;
        }
        boolean[] zArr3 = this.f14511b;
        int i9 = this.f14512c;
        this.f14512c = i9 + 1;
        zArr3[i9] = z9;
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
        if (!(obj instanceof C0682k)) {
            return super.equals(obj);
        }
        C0682k kVar = (C0682k) obj;
        if (this.f14512c != kVar.f14512c) {
            return false;
        }
        boolean[] zArr = kVar.f14511b;
        for (int i6 = 0; i6 < this.f14512c; i6++) {
            if (this.f14511b[i6] != zArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f14512c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14512c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final Object get(int i6) {
        f(i6);
        return Boolean.valueOf(this.f14511b[i6]);
    }

    public final int hashCode() {
        int i6;
        int i9 = 1;
        for (int i10 = 0; i10 < this.f14512c; i10++) {
            int i11 = i9 * 31;
            boolean z9 = this.f14511b[i10];
            Charset charset = C0690n0.f14517a;
            if (z9) {
                i6 = 1231;
            } else {
                i6 = 1237;
            }
            i9 = i11 + i6;
        }
        return i9;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i6 = this.f14512c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f14511b[i9] == booleanValue) {
                return i9;
            }
        }
        return -1;
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14512c) {
            return new C0682k(Arrays.copyOf(this.f14511b, i6), this.f14512c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        f(i6);
        boolean[] zArr = this.f14511b;
        boolean z9 = zArr[i6];
        int i9 = this.f14512c;
        if (i6 < i9 - 1) {
            System.arraycopy(zArr, i6 + 1, zArr, i6, (i9 - i6) - 1);
        }
        this.f14512c--;
        this.modCount++;
        return Boolean.valueOf(z9);
    }

    public final void removeRange(int i6, int i9) {
        a();
        if (i9 >= i6) {
            boolean[] zArr = this.f14511b;
            System.arraycopy(zArr, i9, zArr, i6, this.f14512c - i9);
            this.f14512c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        f(i6);
        boolean[] zArr = this.f14511b;
        boolean z9 = zArr[i6];
        zArr[i6] = booleanValue;
        return Boolean.valueOf(z9);
    }

    public final int size() {
        return this.f14512c;
    }

    public final boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }
}
