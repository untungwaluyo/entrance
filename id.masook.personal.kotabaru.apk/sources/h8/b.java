package h8;

import H7.r;
import I7.n;
import I7.s;
import V7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;

public final class b extends i implements z {

    /* renamed from: k  reason: collision with root package name */
    public final int f17153k = -1;

    /* renamed from: l  reason: collision with root package name */
    public final ReentrantLock f17154l = new ReentrantLock();

    /* renamed from: m  reason: collision with root package name */
    public Object f17155m = s.f2836a;

    /* renamed from: n  reason: collision with root package name */
    public Object f17156n = c.f17157a;

    public b() {
        super(0);
        new HashMap();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, java.lang.Iterable] */
    public final boolean f(Throwable th) {
        ReentrantLock reentrantLock = this.f17154l;
        reentrantLock.lock();
        try {
            for (i f9 : this.f17155m) {
                f9.f(th);
            }
            ? r12 = this.f17155m;
            ArrayList arrayList = new ArrayList();
            for (Object next : r12) {
                if (((i) next).w()) {
                    arrayList.add(next);
                }
            }
            this.f17155m = arrayList;
            boolean n5 = n(th, false);
            reentrantLock.unlock();
            return n5;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(L7.d r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof h8.C1063a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            h8.a r0 = (h8.C1063a) r0
            int r1 = r0.f17152i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17152i = r1
            goto L_0x0018
        L_0x0013:
            h8.a r0 = new h8.a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f17150g
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17152i
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.util.Iterator r8 = r0.f17149f
            java.lang.Object r2 = r0.f17148e
            h8.b r4 = r0.f17147d
            com.bumptech.glide.c.p(r7)
            goto L_0x0078
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            com.bumptech.glide.c.p(r7)
            java.util.concurrent.locks.ReentrantLock r7 = r6.f17154l
            r7.lock()
            boolean r2 = r6.m()     // Catch:{ all -> 0x004b }
            if (r2 != 0) goto L_0x0091
            int r2 = r6.f17153k     // Catch:{ all -> 0x004b }
            r4 = -1
            if (r2 != r4) goto L_0x004d
            r6.f17156n = r8     // Catch:{ all -> 0x004b }
            goto L_0x004d
        L_0x004b:
            r8 = move-exception
            goto L_0x0096
        L_0x004d:
            java.lang.Object r2 = r6.f17155m     // Catch:{ all -> 0x004b }
            r7.unlock()
            java.util.Iterator r7 = r2.iterator()
            r4 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x005a:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L_0x008e
            java.lang.Object r2 = r8.next()
            h8.i r2 = (h8.i) r2
            r0.f17147d = r4
            r0.f17148e = r7
            r0.f17149f = r8
            r0.f17152i = r3
            java.lang.Object r2 = r2.H(r7, r0)
            if (r2 != r1) goto L_0x0075
            return r1
        L_0x0075:
            r5 = r2
            r2 = r7
            r7 = r5
        L_0x0078:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L_0x008c
            boolean r7 = r4.m()
            if (r7 != 0) goto L_0x0087
            goto L_0x008c
        L_0x0087:
            java.lang.Throwable r7 = r4.u()
            throw r7
        L_0x008c:
            r7 = r2
            goto L_0x005a
        L_0x008e:
            H7.r r7 = H7.r.f2055a
            return r7
        L_0x0091:
            java.lang.Throwable r8 = r6.u()     // Catch:{ all -> 0x004b }
            throw r8     // Catch:{ all -> 0x004b }
        L_0x0096:
            r7.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.b.j(L7.d, java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.util.Collection, java.lang.Object, java.lang.Iterable] */
    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, java.lang.Iterable] */
    public final Object k(Object obj) {
        ReentrantLock reentrantLock = this.f17154l;
        reentrantLock.lock();
        try {
            if (m()) {
                return super.k(obj);
            }
            ? r12 = this.f17155m;
            if (!(r12 instanceof Collection) || !r12.isEmpty()) {
                for (i I5 : r12) {
                    if (I5.I()) {
                        o oVar = p.f17205b;
                        reentrantLock.unlock();
                        return oVar;
                    }
                }
            }
            if (this.f17153k == -1) {
                this.f17156n = obj;
            }
            for (i k2 : this.f17155m) {
                k2.k(obj);
            }
            r rVar = r.f2055a;
            reentrantLock.unlock();
            return rVar;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, java.lang.Iterable] */
    public final boolean l(CancellationException cancellationException) {
        ReentrantLock reentrantLock = this.f17154l;
        reentrantLock.lock();
        try {
            for (i l5 : this.f17155m) {
                l5.l(cancellationException);
            }
            this.f17156n = c.f17157a;
            boolean l7 = super.l(cancellationException);
            reentrantLock.unlock();
            return l7;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean m() {
        ReentrantLock reentrantLock = this.f17154l;
        reentrantLock.lock();
        try {
            return super.m();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f17156n != c.f17157a) {
            str = "CONFLATED_ELEMENT=" + this.f17156n + "; ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("BROADCAST=<");
        sb.append(super.toString());
        sb.append(">; SUBSCRIBERS=");
        sb.append(n.b0((Collection) this.f17155m, ";", "<", ">", (l) null, 56));
        return sb.toString();
    }
}
