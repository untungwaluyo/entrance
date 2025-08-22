package a8;

import V3.b;
import W7.a;
import java.util.Iterator;

/* renamed from: a8.a  reason: case insensitive filesystem */
public class C0271a implements Iterable, a {

    /* renamed from: a  reason: collision with root package name */
    public final int f6748a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6749b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6750c;

    public C0271a(int i6, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i10 != Integer.MIN_VALUE) {
            this.f6748a = i6;
            this.f6749b = b.u(i6, i9, i10);
            this.f6750c = i10;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        r3 = (a8.C0271a) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof a8.C0271a
            if (r0 == 0) goto L_0x0029
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x0013
            r0 = r3
            a8.a r0 = (a8.C0271a) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0027
        L_0x0013:
            a8.a r3 = (a8.C0271a) r3
            int r0 = r3.f6748a
            int r1 = r2.f6748a
            if (r1 != r0) goto L_0x0029
            int r0 = r2.f6749b
            int r1 = r3.f6749b
            if (r0 != r1) goto L_0x0029
            int r0 = r2.f6750c
            int r3 = r3.f6750c
            if (r0 != r3) goto L_0x0029
        L_0x0027:
            r3 = 1
            goto L_0x002a
        L_0x0029:
            r3 = 0
        L_0x002a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.C0271a.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6748a * 31) + this.f6749b) * 31) + this.f6750c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000c A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isEmpty() {
        /*
            r5 = this;
            int r0 = r5.f6750c
            r1 = 0
            r2 = 1
            int r3 = r5.f6749b
            int r4 = r5.f6748a
            if (r0 <= 0) goto L_0x000e
            if (r4 <= r3) goto L_0x0011
        L_0x000c:
            r1 = 1
            goto L_0x0011
        L_0x000e:
            if (r4 >= r3) goto L_0x0011
            goto L_0x000c
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.C0271a.isEmpty():boolean");
    }

    public final Iterator iterator() {
        return new C0272b(this.f6748a, this.f6749b, this.f6750c);
    }

    public String toString() {
        StringBuilder sb;
        int i6 = this.f6749b;
        int i9 = this.f6748a;
        int i10 = this.f6750c;
        if (i10 > 0) {
            sb.append(i9);
            sb.append("..");
            sb.append(i6);
            sb.append(" step ");
            sb.append(i10);
        } else {
            sb = new StringBuilder();
            sb.append(i9);
            sb.append(" downTo ");
            sb.append(i6);
            sb.append(" step ");
            sb.append(-i10);
        }
        return sb.toString();
    }
}
