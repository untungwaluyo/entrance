package I7;

import V3.b;
import android.support.v4.media.session.h;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import k8.u;
import kotlin.jvm.internal.k;

public final class j extends g {

    /* renamed from: d  reason: collision with root package name */
    public static final Object[] f2827d = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    public int f2828a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f2829b = f2827d;

    /* renamed from: c  reason: collision with root package name */
    public int f2830c;

    public final int a() {
        return this.f2830c;
    }

    public final void add(int i6, Object obj) {
        int i9;
        int i10 = this.f2830c;
        if (i6 < 0 || i6 > i10) {
            throw new IndexOutOfBoundsException(h.m(i6, i10, "index: ", ", size: "));
        } else if (i6 == i10) {
            addLast(obj);
        } else if (i6 == 0) {
            addFirst(obj);
        } else {
            k();
            f(this.f2830c + 1);
            int j = j(this.f2828a + i6);
            int i11 = this.f2830c;
            if (i6 < ((i11 + 1) >> 1)) {
                if (j == 0) {
                    Object[] objArr = this.f2829b;
                    k.f(objArr, "<this>");
                    j = objArr.length;
                }
                int i12 = j - 1;
                int i13 = this.f2828a;
                if (i13 == 0) {
                    Object[] objArr2 = this.f2829b;
                    k.f(objArr2, "<this>");
                    i9 = objArr2.length - 1;
                } else {
                    i9 = i13 - 1;
                }
                int i14 = this.f2828a;
                if (i12 >= i14) {
                    Object[] objArr3 = this.f2829b;
                    objArr3[i9] = objArr3[i14];
                    m.Z(i14, i14 + 1, i12 + 1, objArr3, objArr3);
                } else {
                    Object[] objArr4 = this.f2829b;
                    m.Z(i14 - 1, i14, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f2829b;
                    objArr5[objArr5.length - 1] = objArr5[0];
                    m.Z(0, 1, i12 + 1, objArr5, objArr5);
                }
                this.f2829b[i12] = obj;
                this.f2828a = i9;
            } else {
                int j5 = j(i11 + this.f2828a);
                if (j < j5) {
                    Object[] objArr6 = this.f2829b;
                    m.Z(j + 1, j, j5, objArr6, objArr6);
                } else {
                    Object[] objArr7 = this.f2829b;
                    m.Z(1, 0, j5, objArr7, objArr7);
                    Object[] objArr8 = this.f2829b;
                    objArr8[0] = objArr8[objArr8.length - 1];
                    m.Z(j + 1, j, objArr8.length - 1, objArr8, objArr8);
                }
                this.f2829b[j] = obj;
            }
            this.f2830c++;
        }
    }

    public final boolean addAll(int i6, Collection collection) {
        k.f(collection, "elements");
        int i9 = this.f2830c;
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        } else if (collection.isEmpty()) {
            return false;
        } else {
            if (i6 == this.f2830c) {
                return addAll(collection);
            }
            k();
            f(collection.size() + this.f2830c);
            int j = j(this.f2830c + this.f2828a);
            int j5 = j(this.f2828a + i6);
            int size = collection.size();
            if (i6 < ((this.f2830c + 1) >> 1)) {
                int i10 = this.f2828a;
                int i11 = i10 - size;
                if (j5 < i10) {
                    Object[] objArr = this.f2829b;
                    m.Z(i11, i10, objArr.length, objArr, objArr);
                    if (size >= j5) {
                        Object[] objArr2 = this.f2829b;
                        m.Z(objArr2.length - size, 0, j5, objArr2, objArr2);
                    } else {
                        Object[] objArr3 = this.f2829b;
                        m.Z(objArr3.length - size, 0, size, objArr3, objArr3);
                        Object[] objArr4 = this.f2829b;
                        m.Z(0, size, j5, objArr4, objArr4);
                    }
                } else if (i11 >= 0) {
                    Object[] objArr5 = this.f2829b;
                    m.Z(i11, i10, j5, objArr5, objArr5);
                } else {
                    Object[] objArr6 = this.f2829b;
                    i11 += objArr6.length;
                    int i12 = j5 - i10;
                    int length = objArr6.length - i11;
                    if (length >= i12) {
                        m.Z(i11, i10, j5, objArr6, objArr6);
                    } else {
                        m.Z(i11, i10, i10 + length, objArr6, objArr6);
                        Object[] objArr7 = this.f2829b;
                        m.Z(0, this.f2828a + length, j5, objArr7, objArr7);
                    }
                }
                this.f2828a = i11;
                c(h(j5 - size), collection);
            } else {
                int i13 = j5 + size;
                if (j5 < j) {
                    int i14 = size + j;
                    Object[] objArr8 = this.f2829b;
                    if (i14 <= objArr8.length) {
                        m.Z(i13, j5, j, objArr8, objArr8);
                    } else if (i13 >= objArr8.length) {
                        m.Z(i13 - objArr8.length, j5, j, objArr8, objArr8);
                    } else {
                        int length2 = j - (i14 - objArr8.length);
                        m.Z(0, length2, j, objArr8, objArr8);
                        Object[] objArr9 = this.f2829b;
                        m.Z(i13, j5, length2, objArr9, objArr9);
                    }
                } else {
                    Object[] objArr10 = this.f2829b;
                    m.Z(size, 0, j, objArr10, objArr10);
                    Object[] objArr11 = this.f2829b;
                    if (i13 >= objArr11.length) {
                        m.Z(i13 - objArr11.length, j5, objArr11.length, objArr11, objArr11);
                    } else {
                        m.Z(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                        Object[] objArr12 = this.f2829b;
                        m.Z(i13, j5, objArr12.length - size, objArr12, objArr12);
                    }
                }
                c(j5, collection);
            }
            return true;
        }
    }

    public final void addFirst(Object obj) {
        k();
        f(this.f2830c + 1);
        int i6 = this.f2828a;
        if (i6 == 0) {
            Object[] objArr = this.f2829b;
            k.f(objArr, "<this>");
            i6 = objArr.length;
        }
        int i9 = i6 - 1;
        this.f2828a = i9;
        this.f2829b[i9] = obj;
        this.f2830c++;
    }

    public final void addLast(Object obj) {
        k();
        f(a() + 1);
        this.f2829b[j(a() + this.f2828a)] = obj;
        this.f2830c = a() + 1;
    }

    public final Object b(int i6) {
        int i9 = this.f2830c;
        if (i6 < 0 || i6 >= i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        } else if (i6 == b.s(this)) {
            return removeLast();
        } else {
            if (i6 == 0) {
                return removeFirst();
            }
            k();
            int j = j(this.f2828a + i6);
            Object[] objArr = this.f2829b;
            Object obj = objArr[j];
            if (i6 < (this.f2830c >> 1)) {
                int i10 = this.f2828a;
                if (j >= i10) {
                    m.Z(i10 + 1, i10, j, objArr, objArr);
                } else {
                    m.Z(1, 0, j, objArr, objArr);
                    Object[] objArr2 = this.f2829b;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i11 = this.f2828a;
                    m.Z(i11 + 1, i11, objArr2.length - 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.f2829b;
                int i12 = this.f2828a;
                objArr3[i12] = null;
                this.f2828a = g(i12);
            } else {
                int j5 = j(b.s(this) + this.f2828a);
                if (j <= j5) {
                    Object[] objArr4 = this.f2829b;
                    m.Z(j, j + 1, j5 + 1, objArr4, objArr4);
                } else {
                    Object[] objArr5 = this.f2829b;
                    m.Z(j, j + 1, objArr5.length, objArr5, objArr5);
                    Object[] objArr6 = this.f2829b;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    m.Z(0, 1, j5 + 1, objArr6, objArr6);
                }
                this.f2829b[j5] = null;
            }
            this.f2830c--;
            return obj;
        }
    }

    public final void c(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f2829b.length;
        while (i6 < length && it.hasNext()) {
            this.f2829b[i6] = it.next();
            i6++;
        }
        int i9 = this.f2828a;
        for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
            this.f2829b[i10] = it.next();
        }
        this.f2830c = collection.size() + this.f2830c;
    }

    public final void clear() {
        if (!isEmpty()) {
            k();
            i(this.f2828a, j(a() + this.f2828a));
        }
        this.f2828a = 0;
        this.f2830c = 0;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final void f(int i6) {
        if (i6 >= 0) {
            Object[] objArr = this.f2829b;
            if (i6 > objArr.length) {
                if (objArr == f2827d) {
                    if (i6 < 10) {
                        i6 = 10;
                    }
                    this.f2829b = new Object[i6];
                    return;
                }
                int length = objArr.length;
                int i9 = length + (length >> 1);
                if (i9 - i6 < 0) {
                    i9 = i6;
                }
                if (i9 - 2147483639 > 0) {
                    if (i6 > 2147483639) {
                        i9 = Integer.MAX_VALUE;
                    } else {
                        i9 = 2147483639;
                    }
                }
                Object[] objArr2 = new Object[i9];
                m.Z(0, this.f2828a, objArr.length, objArr, objArr2);
                Object[] objArr3 = this.f2829b;
                int length2 = objArr3.length;
                int i10 = this.f2828a;
                m.Z(length2 - i10, 0, i10, objArr3, objArr2);
                this.f2828a = 0;
                this.f2829b = objArr2;
                return;
            }
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final int g(int i6) {
        Object[] objArr = this.f2829b;
        k.f(objArr, "<this>");
        if (i6 == objArr.length - 1) {
            return 0;
        }
        return i6 + 1;
    }

    public final Object get(int i6) {
        int a3 = a();
        if (i6 >= 0 && i6 < a3) {
            return this.f2829b[j(this.f2828a + i6)];
        }
        throw new IndexOutOfBoundsException(h.m(i6, a3, "index: ", ", size: "));
    }

    public final int h(int i6) {
        if (i6 < 0) {
            return i6 + this.f2829b.length;
        }
        return i6;
    }

    public final void i(int i6, int i9) {
        if (i6 < i9) {
            m.e0(this.f2829b, (u) null, i6, i9);
            return;
        }
        Object[] objArr = this.f2829b;
        Arrays.fill(objArr, i6, objArr.length, (Object) null);
        m.e0(this.f2829b, (u) null, 0, i9);
    }

    public final int indexOf(Object obj) {
        int i6;
        int j = j(a() + this.f2828a);
        int i9 = this.f2828a;
        if (i9 < j) {
            while (i9 < j) {
                if (k.a(obj, this.f2829b[i9])) {
                    i6 = this.f2828a;
                } else {
                    i9++;
                }
            }
            return -1;
        } else if (i9 < j) {
            return -1;
        } else {
            int length = this.f2829b.length;
            while (true) {
                if (i9 >= length) {
                    int i10 = 0;
                    while (i10 < j) {
                        if (k.a(obj, this.f2829b[i10])) {
                            i9 = i10 + this.f2829b.length;
                            i6 = this.f2828a;
                        } else {
                            i10++;
                        }
                    }
                    return -1;
                } else if (k.a(obj, this.f2829b[i9])) {
                    i6 = this.f2828a;
                    break;
                } else {
                    i9++;
                }
            }
        }
        return i9 - i6;
    }

    public final boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
    }

    public final int j(int i6) {
        Object[] objArr = this.f2829b;
        if (i6 >= objArr.length) {
            return i6 - objArr.length;
        }
        return i6;
    }

    public final void k() {
        this.modCount++;
    }

    public final int lastIndexOf(Object obj) {
        int i6;
        int i9;
        int j = j(this.f2830c + this.f2828a);
        int i10 = this.f2828a;
        if (i10 < j) {
            i6 = j - 1;
            if (i10 <= i6) {
                while (!k.a(obj, this.f2829b[i6])) {
                    if (i6 != i10) {
                        i6--;
                    }
                }
                i9 = this.f2828a;
            }
            return -1;
        }
        if (i10 > j) {
            int i11 = j - 1;
            while (true) {
                if (-1 >= i11) {
                    Object[] objArr = this.f2829b;
                    k.f(objArr, "<this>");
                    int length = objArr.length - 1;
                    int i12 = this.f2828a;
                    if (i12 <= length) {
                        while (!k.a(obj, this.f2829b[i6])) {
                            if (i6 != i12) {
                                length = i6 - 1;
                            }
                        }
                        i9 = this.f2828a;
                    }
                } else if (k.a(obj, this.f2829b[i11])) {
                    i6 = i11 + this.f2829b.length;
                    i9 = this.f2828a;
                    break;
                } else {
                    i11--;
                }
            }
        }
        return -1;
        return i6 - i9;
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean removeAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.k.f(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008f
            java.lang.Object[] r0 = r11.f2829b
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x008f
        L_0x0013:
            int r0 = r11.f2828a
            int r2 = r11.f2830c
            int r2 = r2 + r0
            int r0 = r11.j(r2)
            int r2 = r11.f2828a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0041
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003b
            java.lang.Object[] r6 = r11.f2829b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 != 0) goto L_0x0037
            java.lang.Object[] r7 = r11.f2829b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0038
        L_0x0037:
            r1 = 1
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003b:
            java.lang.Object[] r12 = r11.f2829b
            I7.m.e0(r12, r4, r5, r0)
            goto L_0x0081
        L_0x0041:
            java.lang.Object[] r5 = r11.f2829b
            int r5 = r5.length
            r6 = r2
            r7 = 0
        L_0x0046:
            if (r2 >= r5) goto L_0x0060
            java.lang.Object[] r8 = r11.f2829b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 != 0) goto L_0x005c
            java.lang.Object[] r8 = r11.f2829b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005d
        L_0x005c:
            r7 = 1
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0060:
            int r2 = r11.j(r6)
            r5 = r2
        L_0x0065:
            if (r1 >= r0) goto L_0x0080
            java.lang.Object[] r2 = r11.f2829b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 != 0) goto L_0x007c
            java.lang.Object[] r2 = r11.f2829b
            r2[r5] = r6
            int r5 = r11.g(r5)
            goto L_0x007d
        L_0x007c:
            r7 = 1
        L_0x007d:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0080:
            r1 = r7
        L_0x0081:
            if (r1 == 0) goto L_0x008f
            r11.k()
            int r12 = r11.f2828a
            int r5 = r5 - r12
            int r12 = r11.h(r5)
            r11.f2830c = r12
        L_0x008f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I7.j.removeAll(java.util.Collection):boolean");
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            k();
            Object[] objArr = this.f2829b;
            int i6 = this.f2828a;
            Object obj = objArr[i6];
            objArr[i6] = null;
            this.f2828a = g(i6);
            this.f2830c = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            k();
            int j = j(b.s(this) + this.f2828a);
            Object[] objArr = this.f2829b;
            Object obj = objArr[j];
            objArr[j] = null;
            this.f2830c = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final void removeRange(int i6, int i9) {
        O3.b.g(i6, i9, this.f2830c);
        int i10 = i9 - i6;
        if (i10 != 0) {
            if (i10 == this.f2830c) {
                clear();
            } else if (i10 == 1) {
                b(i6);
            } else {
                k();
                if (i6 < this.f2830c - i9) {
                    int j = j(this.f2828a + (i6 - 1));
                    int j5 = j(this.f2828a + (i9 - 1));
                    while (i6 > 0) {
                        int i11 = j + 1;
                        int min = Math.min(i6, Math.min(i11, j5 + 1));
                        Object[] objArr = this.f2829b;
                        int i12 = j5 - min;
                        int i13 = j - min;
                        m.Z(i12 + 1, i13 + 1, i11, objArr, objArr);
                        j = h(i13);
                        j5 = h(i12);
                        i6 -= min;
                    }
                    int j9 = j(this.f2828a + i10);
                    i(this.f2828a, j9);
                    this.f2828a = j9;
                } else {
                    int j10 = j(this.f2828a + i9);
                    int j11 = j(this.f2828a + i6);
                    int i14 = this.f2830c;
                    while (true) {
                        i14 -= i9;
                        if (i14 <= 0) {
                            break;
                        }
                        Object[] objArr2 = this.f2829b;
                        i9 = Math.min(i14, Math.min(objArr2.length - j10, objArr2.length - j11));
                        Object[] objArr3 = this.f2829b;
                        int i15 = j10 + i9;
                        m.Z(j11, j10, i15, objArr3, objArr3);
                        j10 = j(i15);
                        j11 = j(j11 + i9);
                    }
                    int j12 = j(this.f2830c + this.f2828a);
                    i(h(j12 - i10), j12);
                }
                this.f2830c -= i10;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean retainAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.k.f(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008f
            java.lang.Object[] r0 = r11.f2829b
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x008f
        L_0x0013:
            int r0 = r11.f2828a
            int r2 = r11.f2830c
            int r2 = r2 + r0
            int r0 = r11.j(r2)
            int r2 = r11.f2828a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0041
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003b
            java.lang.Object[] r6 = r11.f2829b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x0037
            java.lang.Object[] r7 = r11.f2829b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0038
        L_0x0037:
            r1 = 1
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003b:
            java.lang.Object[] r12 = r11.f2829b
            I7.m.e0(r12, r4, r5, r0)
            goto L_0x0081
        L_0x0041:
            java.lang.Object[] r5 = r11.f2829b
            int r5 = r5.length
            r6 = r2
            r7 = 0
        L_0x0046:
            if (r2 >= r5) goto L_0x0060
            java.lang.Object[] r8 = r11.f2829b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x005c
            java.lang.Object[] r8 = r11.f2829b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005d
        L_0x005c:
            r7 = 1
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0060:
            int r2 = r11.j(r6)
            r5 = r2
        L_0x0065:
            if (r1 >= r0) goto L_0x0080
            java.lang.Object[] r2 = r11.f2829b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L_0x007c
            java.lang.Object[] r2 = r11.f2829b
            r2[r5] = r6
            int r5 = r11.g(r5)
            goto L_0x007d
        L_0x007c:
            r7 = 1
        L_0x007d:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0080:
            r1 = r7
        L_0x0081:
            if (r1 == 0) goto L_0x008f
            r11.k()
            int r12 = r11.f2828a
            int r5 = r5 - r12
            int r12 = r11.h(r5)
            r11.f2830c = r12
        L_0x008f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I7.j.retainAll(java.util.Collection):boolean");
    }

    public final Object set(int i6, Object obj) {
        int a3 = a();
        if (i6 < 0 || i6 >= a3) {
            throw new IndexOutOfBoundsException(h.m(i6, a3, "index: ", ", size: "));
        }
        int j = j(this.f2828a + i6);
        Object[] objArr = this.f2829b;
        Object obj2 = objArr[j];
        objArr[j] = obj;
        return obj2;
    }

    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public final Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        int length = objArr.length;
        int i6 = this.f2830c;
        if (length < i6) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i6);
            k.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int j = j(this.f2830c + this.f2828a);
        int i9 = this.f2828a;
        if (i9 < j) {
            m.b0(i9, j, 2, this.f2829b, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f2829b;
            m.Z(0, this.f2828a, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f2829b;
            m.Z(objArr3.length - this.f2828a, 0, j, objArr3, objArr);
        }
        int i10 = this.f2830c;
        if (i10 < objArr.length) {
            objArr[i10] = null;
        }
        return objArr;
    }

    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        k();
        f(collection.size() + a());
        c(j(a() + this.f2828a), collection);
        return true;
    }
}
