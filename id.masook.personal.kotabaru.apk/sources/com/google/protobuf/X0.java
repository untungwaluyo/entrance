package com.google.protobuf;

import android.support.v4.media.session.h;
import java.util.Arrays;
import java.util.RandomAccess;

public final class X0 extends C0661d implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final X0 f14453d = new X0(new Object[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public Object[] f14454b;

    /* renamed from: c  reason: collision with root package name */
    public int f14455c;

    public X0(Object[] objArr, int i6, boolean z9) {
        super(z9);
        this.f14454b = objArr;
        this.f14455c = i6;
    }

    public final boolean add(Object obj) {
        a();
        int i6 = this.f14455c;
        Object[] objArr = this.f14454b;
        if (i6 == objArr.length) {
            this.f14454b = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f14454b;
        int i9 = this.f14455c;
        this.f14455c = i9 + 1;
        objArr2[i9] = obj;
        this.modCount++;
        return true;
    }

    public final void c(int i6) {
        if (i6 < 0 || i6 >= this.f14455c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14455c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final Object get(int i6) {
        c(i6);
        return this.f14454b[i6];
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14455c) {
            return new X0(Arrays.copyOf(this.f14454b, i6), this.f14455c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        c(i6);
        Object[] objArr = this.f14454b;
        Object obj = objArr[i6];
        int i9 = this.f14455c;
        if (i6 < i9 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i9 - i6) - 1);
        }
        this.f14455c--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        a();
        c(i6);
        Object[] objArr = this.f14454b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f14455c;
    }

    public final void add(int i6, Object obj) {
        int i9;
        a();
        if (i6 < 0 || i6 > (i9 = this.f14455c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14455c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        Object[] objArr = this.f14454b;
        if (i9 < objArr.length) {
            System.arraycopy(objArr, i6, objArr, i6 + 1, i9 - i6);
        } else {
            Object[] objArr2 = new Object[(((i9 * 3) / 2) + 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i6);
            System.arraycopy(this.f14454b, i6, objArr2, i6 + 1, this.f14455c - i6);
            this.f14454b = objArr2;
        }
        this.f14454b[i6] = obj;
        this.f14455c++;
        this.modCount++;
    }
}
