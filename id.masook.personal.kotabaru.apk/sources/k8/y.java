package k8;

import f8.L;
import f8.M;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.k;

public class y {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20315b = AtomicIntegerFieldUpdater.newUpdater(y.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a  reason: collision with root package name */
    public L[] f20316a;

    public final void a(L l5) {
        l5.d((M) this);
        L[] lArr = this.f20316a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20315b;
        if (lArr == null) {
            lArr = new L[4];
            this.f20316a = lArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= lArr.length) {
            Object[] copyOf = Arrays.copyOf(lArr, atomicIntegerFieldUpdater.get(this) * 2);
            k.e(copyOf, "copyOf(...)");
            lArr = (L[]) copyOf;
            this.f20316a = lArr;
        }
        int i6 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i6 + 1);
        lArr[i6] = l5;
        l5.f16206b = i6;
        d(i6);
    }

    public final void b(L l5) {
        synchronized (this) {
            if (l5.b() != null) {
                c(l5.f16206b);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0060, code lost:
        if (r6.compareTo(r7) < 0) goto L_0x0064;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final f8.L c(int r9) {
        /*
            r8 = this;
            f8.L[] r0 = r8.f20316a
            kotlin.jvm.internal.k.c(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = f20315b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L_0x007a
            int r2 = r1.get(r8)
            r8.e(r9, r2)
            int r2 = r9 + -1
            int r2 = r2 / 2
            if (r9 <= 0) goto L_0x003a
            r4 = r0[r9]
            kotlin.jvm.internal.k.c(r4)
            r5 = r0[r2]
            kotlin.jvm.internal.k.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L_0x003a
            r8.e(r9, r2)
            r8.d(r2)
            goto L_0x007a
        L_0x003a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L_0x0045
            goto L_0x007a
        L_0x0045:
            f8.L[] r5 = r8.f20316a
            kotlin.jvm.internal.k.c(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L_0x0063
            r6 = r5[r2]
            kotlin.jvm.internal.k.c(r6)
            r7 = r5[r4]
            kotlin.jvm.internal.k.c(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r2 = r4
        L_0x0064:
            r4 = r5[r9]
            kotlin.jvm.internal.k.c(r4)
            r5 = r5[r2]
            kotlin.jvm.internal.k.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            r8.e(r9, r2)
            r9 = r2
            goto L_0x003a
        L_0x007a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.k.c(r9)
            r2 = 0
            r9.d(r2)
            r9.f16206b = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.y.c(int):f8.L");
    }

    public final void d(int i6) {
        while (i6 > 0) {
            L[] lArr = this.f20316a;
            k.c(lArr);
            int i9 = (i6 - 1) / 2;
            L l5 = lArr[i9];
            k.c(l5);
            L l7 = lArr[i6];
            k.c(l7);
            if (l5.compareTo(l7) > 0) {
                e(i6, i9);
                i6 = i9;
            } else {
                return;
            }
        }
    }

    public final void e(int i6, int i9) {
        L[] lArr = this.f20316a;
        k.c(lArr);
        L l5 = lArr[i9];
        k.c(l5);
        L l7 = lArr[i6];
        k.c(l7);
        lArr[i6] = l5;
        lArr[i9] = l7;
        l5.f16206b = i6;
        l7.f16206b = i9;
    }
}
