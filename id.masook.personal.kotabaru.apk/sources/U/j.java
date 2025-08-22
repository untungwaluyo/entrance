package u;

import I7.m;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import v.C1781a;

public final class j implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public /* synthetic */ int[] f23409a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object[] f23410b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ int f23411c;

    public j() {
        int i6;
        int i9 = 4;
        while (true) {
            i6 = 40;
            if (i9 >= 32) {
                break;
            }
            int i10 = (1 << i9) - 12;
            if (40 <= i10) {
                i6 = i10;
                break;
            }
            i9++;
        }
        int i11 = i6 / 4;
        this.f23409a = new int[i11];
        this.f23410b = new Object[i11];
    }

    public final void a(int i6, Object obj) {
        int i9 = this.f23411c;
        if (i9 == 0 || i6 > this.f23409a[i9 - 1]) {
            if (i9 >= this.f23409a.length) {
                int i10 = (i9 + 1) * 4;
                int i11 = 4;
                while (true) {
                    if (i11 >= 32) {
                        break;
                    }
                    int i12 = (1 << i11) - 12;
                    if (i10 <= i12) {
                        i10 = i12;
                        break;
                    }
                    i11++;
                }
                int i13 = i10 / 4;
                int[] copyOf = Arrays.copyOf(this.f23409a, i13);
                k.e(copyOf, "copyOf(this, newSize)");
                this.f23409a = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f23410b, i13);
                k.e(copyOf2, "copyOf(this, newSize)");
                this.f23410b = copyOf2;
            }
            this.f23409a[i9] = i6;
            this.f23410b[i9] = obj;
            this.f23411c = i9 + 1;
            return;
        }
        d(i6, obj);
    }

    /* renamed from: b */
    public final j clone() {
        Object clone = super.clone();
        k.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        j jVar = (j) clone;
        jVar.f23409a = (int[]) this.f23409a.clone();
        jVar.f23410b = (Object[]) this.f23410b.clone();
        return jVar;
    }

    public final Object c(int i6) {
        Object obj;
        int a3 = C1781a.a(this.f23411c, i6, this.f23409a);
        if (a3 < 0 || (obj = this.f23410b[a3]) == h.f23405b) {
            return null;
        }
        return obj;
    }

    public final void d(int i6, Object obj) {
        int a3 = C1781a.a(this.f23411c, i6, this.f23409a);
        if (a3 >= 0) {
            this.f23410b[a3] = obj;
            return;
        }
        int i9 = ~a3;
        int i10 = this.f23411c;
        if (i9 < i10) {
            Object[] objArr = this.f23410b;
            if (objArr[i9] == h.f23405b) {
                this.f23409a[i9] = i6;
                objArr[i9] = obj;
                return;
            }
        }
        if (i10 >= this.f23409a.length) {
            int i11 = (i10 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] copyOf = Arrays.copyOf(this.f23409a, i14);
            k.e(copyOf, "copyOf(this, newSize)");
            this.f23409a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23410b, i14);
            k.e(copyOf2, "copyOf(this, newSize)");
            this.f23410b = copyOf2;
        }
        int i15 = this.f23411c;
        if (i15 - i9 != 0) {
            int[] iArr = this.f23409a;
            int i16 = i9 + 1;
            m.Y(i16, i9, i15, iArr, iArr);
            Object[] objArr2 = this.f23410b;
            m.Z(i16, i9, this.f23411c, objArr2, objArr2);
        }
        this.f23409a[i9] = i6;
        this.f23410b[i9] = obj;
        this.f23411c++;
    }

    public final String toString() {
        int i6 = this.f23411c;
        if (i6 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i6 * 28);
        sb.append('{');
        int i9 = this.f23411c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(this.f23409a[i10]);
            sb.append('=');
            Object obj = this.f23410b[i10];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k.e(sb2, "buffer.toString()");
        return sb2;
    }
}
