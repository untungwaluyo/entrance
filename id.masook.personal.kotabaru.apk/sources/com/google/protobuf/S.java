package com.google.protobuf;

import android.support.v4.media.session.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

public final class S extends C0661d implements C0680j0, RandomAccess, V0 {

    /* renamed from: d  reason: collision with root package name */
    public static final S f14445d = new S(new float[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public float[] f14446b;

    /* renamed from: c  reason: collision with root package name */
    public int f14447c;

    public S(float[] fArr, int i6, boolean z9) {
        super(z9);
        this.f14446b = fArr;
        this.f14447c = i6;
    }

    public final void add(int i6, Object obj) {
        int i9;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i6 < 0 || i6 > (i9 = this.f14447c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14447c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        float[] fArr = this.f14446b;
        if (i9 < fArr.length) {
            System.arraycopy(fArr, i6, fArr, i6 + 1, i9 - i6);
        } else {
            float[] fArr2 = new float[(((i9 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i6);
            System.arraycopy(this.f14446b, i6, fArr2, i6 + 1, this.f14447c - i6);
            this.f14446b = fArr2;
        }
        this.f14446b[i6] = floatValue;
        this.f14447c++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        a();
        Charset charset = C0690n0.f14517a;
        collection.getClass();
        if (!(collection instanceof S)) {
            return super.addAll(collection);
        }
        S s3 = (S) collection;
        int i6 = s3.f14447c;
        if (i6 == 0) {
            return false;
        }
        int i9 = this.f14447c;
        if (Integer.MAX_VALUE - i9 >= i6) {
            int i10 = i9 + i6;
            float[] fArr = this.f14446b;
            if (i10 > fArr.length) {
                this.f14446b = Arrays.copyOf(fArr, i10);
            }
            System.arraycopy(s3.f14446b, 0, this.f14446b, this.f14447c, s3.f14447c);
            this.f14447c = i10;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(float f9) {
        a();
        int i6 = this.f14447c;
        float[] fArr = this.f14446b;
        if (i6 == fArr.length) {
            float[] fArr2 = new float[(((i6 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i6);
            this.f14446b = fArr2;
        }
        float[] fArr3 = this.f14446b;
        int i9 = this.f14447c;
        this.f14447c = i9 + 1;
        fArr3[i9] = f9;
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
        if (!(obj instanceof S)) {
            return super.equals(obj);
        }
        S s3 = (S) obj;
        if (this.f14447c != s3.f14447c) {
            return false;
        }
        float[] fArr = s3.f14446b;
        for (int i6 = 0; i6 < this.f14447c; i6++) {
            if (Float.floatToIntBits(this.f14446b[i6]) != Float.floatToIntBits(fArr[i6])) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f14447c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f14447c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final float g(int i6) {
        f(i6);
        return this.f14446b[i6];
    }

    public final Object get(int i6) {
        return Float.valueOf(g(i6));
    }

    public final float h(int i6, float f9) {
        a();
        f(i6);
        float[] fArr = this.f14446b;
        float f10 = fArr[i6];
        fArr[i6] = f9;
        return f10;
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i9 = 0; i9 < this.f14447c; i9++) {
            i6 = (i6 * 31) + Float.floatToIntBits(this.f14446b[i9]);
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i6 = this.f14447c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (this.f14446b[i9] == floatValue) {
                return i9;
            }
        }
        return -1;
    }

    public final C0688m0 n(int i6) {
        if (i6 >= this.f14447c) {
            return new S(Arrays.copyOf(this.f14446b, i6), this.f14447c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i6) {
        a();
        f(i6);
        float[] fArr = this.f14446b;
        float f9 = fArr[i6];
        int i9 = this.f14447c;
        if (i6 < i9 - 1) {
            System.arraycopy(fArr, i6 + 1, fArr, i6, (i9 - i6) - 1);
        }
        this.f14447c--;
        this.modCount++;
        return Float.valueOf(f9);
    }

    public final void removeRange(int i6, int i9) {
        a();
        if (i9 >= i6) {
            float[] fArr = this.f14446b;
            System.arraycopy(fArr, i9, fArr, i6, this.f14447c - i9);
            this.f14447c -= i9 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        return Float.valueOf(h(i6, ((Float) obj).floatValue()));
    }

    public final int size() {
        return this.f14447c;
    }

    public final boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }
}
