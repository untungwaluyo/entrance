package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.h;
import java.util.Arrays;
import java.util.RandomAccess;

public final class S extends C0278b implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final S f7383d = new S(new Object[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public Object[] f7384b;

    /* renamed from: c  reason: collision with root package name */
    public int f7385c;

    public S(Object[] objArr, int i6, boolean z9) {
        this.f7409a = z9;
        this.f7384b = objArr;
        this.f7385c = i6;
    }

    public final boolean add(Object obj) {
        a();
        int i6 = this.f7385c;
        Object[] objArr = this.f7384b;
        if (i6 == objArr.length) {
            this.f7384b = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f7384b;
        int i9 = this.f7385c;
        this.f7385c = i9 + 1;
        objArr2[i9] = obj;
        this.modCount++;
        return true;
    }

    public final void b(int i6) {
        if (i6 < 0 || i6 >= this.f7385c) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f7385c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
    }

    public final S c(int i6) {
        if (i6 >= this.f7385c) {
            return new S(Arrays.copyOf(this.f7384b, i6), this.f7385c, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object get(int i6) {
        b(i6);
        return this.f7384b[i6];
    }

    public final Object remove(int i6) {
        a();
        b(i6);
        Object[] objArr = this.f7384b;
        Object obj = objArr[i6];
        int i9 = this.f7385c;
        if (i6 < i9 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i9 - i6) - 1);
        }
        this.f7385c--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        a();
        b(i6);
        Object[] objArr = this.f7384b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f7385c;
    }

    public final void add(int i6, Object obj) {
        int i9;
        a();
        if (i6 < 0 || i6 > (i9 = this.f7385c)) {
            StringBuilder r7 = h.r(i6, "Index:", ", Size:");
            r7.append(this.f7385c);
            throw new IndexOutOfBoundsException(r7.toString());
        }
        Object[] objArr = this.f7384b;
        if (i9 < objArr.length) {
            System.arraycopy(objArr, i6, objArr, i6 + 1, i9 - i6);
        } else {
            Object[] objArr2 = new Object[(((i9 * 3) / 2) + 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i6);
            System.arraycopy(this.f7384b, i6, objArr2, i6 + 1, this.f7385c - i6);
            this.f7384b = objArr2;
        }
        this.f7384b[i6] = obj;
        this.f7385c++;
        this.modCount++;
    }
}
