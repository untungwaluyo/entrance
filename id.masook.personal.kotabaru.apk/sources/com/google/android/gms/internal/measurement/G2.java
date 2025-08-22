package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.RandomAccess;

public final class G2 extends T1 implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final Object[] f13243d;

    /* renamed from: e  reason: collision with root package name */
    public static final G2 f13244e;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f13245b;

    /* renamed from: c  reason: collision with root package name */
    public int f13246c;

    static {
        Object[] objArr = new Object[0];
        f13243d = objArr;
        f13244e = new G2(objArr, 0, false);
    }

    public G2(Object[] objArr, int i6, boolean z9) {
        super(z9);
        this.f13245b = objArr;
        this.f13246c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        c();
        if (i6 < 0 || i6 > (i9 = this.f13246c)) {
            throw new IndexOutOfBoundsException(V1.a(this.f13246c, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i10 = i6 + 1;
        Object[] objArr = this.f13245b;
        int length = objArr.length;
        if (i9 < length) {
            System.arraycopy(objArr, i6, objArr, i10, i9 - i6);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f13245b, 0, objArr2, 0, i6);
            System.arraycopy(this.f13245b, i6, objArr2, i10, this.f13246c - i6);
            this.f13245b = objArr2;
        }
        this.f13245b[i6] = obj;
        this.f13246c++;
        this.modCount++;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f13246c) {
            throw new IndexOutOfBoundsException(V1.a(this.f13246c, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final Object get(int i6) {
        f(i6);
        return this.f13245b[i6];
    }

    public final Object remove(int i6) {
        c();
        f(i6);
        Object[] objArr = this.f13245b;
        Object obj = objArr[i6];
        int i9 = this.f13246c;
        if (i6 < i9 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i9 - i6) - 1);
        }
        this.f13246c--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        c();
        f(i6);
        Object[] objArr = this.f13245b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f13246c;
    }

    public final /* bridge */ /* synthetic */ C0585n2 t(int i6) {
        Object[] objArr;
        if (i6 >= this.f13246c) {
            if (i6 == 0) {
                objArr = f13243d;
            } else {
                objArr = Arrays.copyOf(this.f13245b, i6);
            }
            return new G2(objArr, this.f13246c, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean add(Object obj) {
        c();
        int i6 = this.f13246c;
        int length = this.f13245b.length;
        if (i6 == length) {
            this.f13245b = Arrays.copyOf(this.f13245b, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f13245b;
        int i9 = this.f13246c;
        this.f13246c = i9 + 1;
        objArr[i9] = obj;
        this.modCount++;
        return true;
    }
}
