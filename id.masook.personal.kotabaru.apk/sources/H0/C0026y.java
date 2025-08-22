package H0;

import G.h;
import R.j;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* renamed from: H0.y  reason: case insensitive filesystem */
public final class C0026y implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public static final ThreadLocal f1857e = new ThreadLocal();

    /* renamed from: f  reason: collision with root package name */
    public static final h f1858f = new h(2);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f1859a;

    /* renamed from: b  reason: collision with root package name */
    public long f1860b;

    /* renamed from: c  reason: collision with root package name */
    public long f1861c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f1862d;

    public static o0 c(RecyclerView recyclerView, int i6, long j) {
        int v9 = recyclerView.f7761f.v();
        for (int i9 = 0; i9 < v9; i9++) {
            o0 L9 = RecyclerView.L(recyclerView.f7761f.t(i9));
            if (L9.f1739c == i6 && !L9.g()) {
                return null;
            }
        }
        e0 e0Var = recyclerView.f7758c;
        try {
            recyclerView.S();
            o0 k2 = e0Var.k(i6, j);
            if (k2 != null) {
                if (!k2.f() || k2.g()) {
                    e0Var.a(k2, false);
                } else {
                    e0Var.h(k2.f1737a);
                }
            }
            return k2;
        } finally {
            recyclerView.T(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i6, int i9) {
        if (recyclerView.f7776s) {
            if (RecyclerView.f7710O0 && !this.f1859a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            } else if (this.f1860b == 0) {
                this.f1860b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C0024w wVar = recyclerView.f7781u0;
        wVar.f1836b = i6;
        wVar.f1837c = i9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: H0.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: H0.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: H0.x} */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0090, code lost:
        r3 = (H0.C0025x) r5.get(r2);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(long r17) {
        /*
            r16 = this;
            r1 = r16
            r0 = 1
            java.util.ArrayList r2 = r1.f1859a
            int r3 = r2.size()
            r4 = 0
            r5 = 0
            r6 = 0
        L_0x000c:
            if (r5 >= r3) goto L_0x0024
            java.lang.Object r7 = r2.get(r5)
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            int r8 = r7.getWindowVisibility()
            if (r8 != 0) goto L_0x0022
            H0.w r8 = r7.f7781u0
            r8.c(r7, r4)
            int r7 = r8.f1838d
            int r6 = r6 + r7
        L_0x0022:
            int r5 = r5 + r0
            goto L_0x000c
        L_0x0024:
            java.util.ArrayList r5 = r1.f1862d
            r5.ensureCapacity(r6)
            r6 = 0
            r7 = 0
        L_0x002b:
            if (r6 >= r3) goto L_0x0084
            java.lang.Object r8 = r2.get(r6)
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            int r9 = r8.getWindowVisibility()
            if (r9 == 0) goto L_0x003a
            goto L_0x0082
        L_0x003a:
            H0.w r9 = r8.f7781u0
            int r10 = r9.f1836b
            int r10 = java.lang.Math.abs(r10)
            int r11 = r9.f1837c
            int r11 = java.lang.Math.abs(r11)
            int r11 = r11 + r10
            r10 = 0
        L_0x004a:
            int r12 = r9.f1838d
            int r12 = r12 * 2
            if (r10 >= r12) goto L_0x0082
            int r12 = r5.size()
            if (r7 < r12) goto L_0x005f
            H0.x r12 = new H0.x
            r12.<init>()
            r5.add(r12)
            goto L_0x0065
        L_0x005f:
            java.lang.Object r12 = r5.get(r7)
            H0.x r12 = (H0.C0025x) r12
        L_0x0065:
            java.lang.Object r13 = r9.f1839e
            int[] r13 = (int[]) r13
            int r14 = r10 + 1
            r14 = r13[r14]
            if (r14 > r11) goto L_0x0071
            r15 = 1
            goto L_0x0072
        L_0x0071:
            r15 = 0
        L_0x0072:
            r12.f1847a = r15
            r12.f1848b = r11
            r12.f1849c = r14
            r12.f1850d = r8
            r13 = r13[r10]
            r12.f1851e = r13
            int r7 = r7 + r0
            int r10 = r10 + 2
            goto L_0x004a
        L_0x0082:
            int r6 = r6 + r0
            goto L_0x002b
        L_0x0084:
            G.h r2 = f1858f
            java.util.Collections.sort(r5, r2)
            r2 = 0
        L_0x008a:
            int r3 = r5.size()
            if (r2 >= r3) goto L_0x0149
            java.lang.Object r3 = r5.get(r2)
            H0.x r3 = (H0.C0025x) r3
            androidx.recyclerview.widget.RecyclerView r6 = r3.f1850d
            if (r6 != 0) goto L_0x009c
            goto L_0x0149
        L_0x009c:
            boolean r7 = r3.f1847a
            if (r7 == 0) goto L_0x00a6
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x00a8
        L_0x00a6:
            r7 = r17
        L_0x00a8:
            int r9 = r3.f1851e
            H0.o0 r6 = c(r6, r9, r7)
            if (r6 == 0) goto L_0x0139
            java.lang.ref.WeakReference r7 = r6.f1738b
            if (r7 == 0) goto L_0x0139
            boolean r7 = r6.f()
            if (r7 == 0) goto L_0x0139
            boolean r7 = r6.g()
            if (r7 != 0) goto L_0x0139
            java.lang.ref.WeakReference r6 = r6.f1738b
            java.lang.Object r6 = r6.get()
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 != 0) goto L_0x00cb
            goto L_0x0139
        L_0x00cb:
            boolean r7 = r6.f7724C
            if (r7 == 0) goto L_0x00f4
            C.c r7 = r6.f7761f
            int r7 = r7.v()
            if (r7 == 0) goto L_0x00f4
            H0.V r7 = r6.f7742L
            if (r7 == 0) goto L_0x00de
            r7.e()
        L_0x00de:
            H0.Y r7 = r6.f7768n
            H0.e0 r8 = r6.f7758c
            if (r7 == 0) goto L_0x00ec
            r7.h0(r8)
            H0.Y r7 = r6.f7768n
            r7.i0(r8)
        L_0x00ec:
            java.util.ArrayList r7 = r8.f1642a
            r7.clear()
            r8.f()
        L_0x00f4:
            H0.w r7 = r6.f7781u0
            r7.c(r6, r0)
            int r8 = r7.f1838d
            if (r8 == 0) goto L_0x0139
            java.lang.String r8 = "RV Nested Prefetch"
            int r9 = R.j.f5017a     // Catch:{ all -> 0x012b }
            android.os.Trace.beginSection(r8)     // Catch:{ all -> 0x012b }
            H0.k0 r8 = r6.v0     // Catch:{ all -> 0x012b }
            H0.O r9 = r6.f7767m     // Catch:{ all -> 0x012b }
            r8.f1691d = r0     // Catch:{ all -> 0x012b }
            int r9 = r9.a()     // Catch:{ all -> 0x012b }
            r8.f1692e = r9     // Catch:{ all -> 0x012b }
            r8.f1694g = r4     // Catch:{ all -> 0x012b }
            r8.f1695h = r4     // Catch:{ all -> 0x012b }
            r8.f1696i = r4     // Catch:{ all -> 0x012b }
            r8 = 0
        L_0x0117:
            int r9 = r7.f1838d     // Catch:{ all -> 0x012b }
            int r9 = r9 * 2
            if (r8 >= r9) goto L_0x012d
            java.lang.Object r9 = r7.f1839e     // Catch:{ all -> 0x012b }
            int[] r9 = (int[]) r9     // Catch:{ all -> 0x012b }
            r9 = r9[r8]     // Catch:{ all -> 0x012b }
            r10 = r17
            c(r6, r9, r10)     // Catch:{ all -> 0x012b }
            int r8 = r8 + 2
            goto L_0x0117
        L_0x012b:
            r0 = move-exception
            goto L_0x0133
        L_0x012d:
            r10 = r17
            android.os.Trace.endSection()
            goto L_0x013b
        L_0x0133:
            int r2 = R.j.f5017a
            android.os.Trace.endSection()
            throw r0
        L_0x0139:
            r10 = r17
        L_0x013b:
            r3.f1847a = r4
            r3.f1848b = r4
            r3.f1849c = r4
            r6 = 0
            r3.f1850d = r6
            r3.f1851e = r4
            int r2 = r2 + r0
            goto L_0x008a
        L_0x0149:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0026y.b(long):void");
    }

    public final void run() {
        try {
            int i6 = j.f5017a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f1859a;
            if (arrayList.isEmpty()) {
                this.f1860b = 0;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i9 = 0; i9 < size; i9++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i9);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.f1860b = 0;
                Trace.endSection();
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(j) + this.f1861c);
            this.f1860b = 0;
            Trace.endSection();
        } catch (Throwable th) {
            this.f1860b = 0;
            int i10 = j.f5017a;
            Trace.endSection();
            throw th;
        }
    }
}
