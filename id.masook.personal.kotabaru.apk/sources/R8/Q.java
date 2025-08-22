package R8;

import D8.a;
import java.lang.reflect.InvocationHandler;

public final class Q implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5167a = new Object[0];

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f5168b;

    public Q(a aVar) {
        this.f5168b = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r1 = R8.C0180p.b(r0, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        ((java.util.concurrent.ConcurrentHashMap) r0.f671c).put(r9, r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.reflect.Method r9, java.lang.Object[] r10) {
        /*
            r7 = this;
            java.lang.Class r0 = r9.getDeclaringClass()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto L_0x000d
            java.lang.Object r8 = r9.invoke(r7, r10)
            return r8
        L_0x000d:
            if (r10 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            java.lang.Object[] r10 = r7.f5167a
        L_0x0012:
            R8.a r0 = R8.I.f5114b
            boolean r1 = r0.e(r9)
            if (r1 == 0) goto L_0x0020
            java.lang.Object r8 = r0.d(r9, r8, r10)
            goto L_0x0085
        L_0x0020:
            D8.a r0 = r7.f5168b
        L_0x0022:
            java.lang.Object r1 = r0.f671c
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r1 = r1.get(r9)
            boolean r2 = r1 instanceof R8.C0180p
            if (r2 == 0) goto L_0x0032
            R8.p r1 = (R8.C0180p) r1
        L_0x0030:
            r9 = r1
            goto L_0x0073
        L_0x0032:
            if (r1 != 0) goto L_0x0060
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            monitor-enter(r2)
            java.lang.Object r1 = r0.f671c     // Catch:{ all -> 0x0051 }
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch:{ all -> 0x0051 }
            java.lang.Object r1 = r1.putIfAbsent(r9, r2)     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x005c
            R8.p r1 = R8.C0180p.b(r0, r9)     // Catch:{ all -> 0x0053 }
            java.lang.Object r0 = r0.f671c     // Catch:{ all -> 0x0051 }
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch:{ all -> 0x0051 }
            r0.put(r9, r1)     // Catch:{ all -> 0x0051 }
            monitor-exit(r2)     // Catch:{ all -> 0x0051 }
            goto L_0x0030
        L_0x0051:
            r8 = move-exception
            goto L_0x005e
        L_0x0053:
            r8 = move-exception
            java.lang.Object r10 = r0.f671c     // Catch:{ all -> 0x0051 }
            java.util.concurrent.ConcurrentHashMap r10 = (java.util.concurrent.ConcurrentHashMap) r10     // Catch:{ all -> 0x0051 }
            r10.remove(r9)     // Catch:{ all -> 0x0051 }
            throw r8     // Catch:{ all -> 0x0051 }
        L_0x005c:
            monitor-exit(r2)     // Catch:{ all -> 0x0051 }
            goto L_0x0060
        L_0x005e:
            monitor-exit(r2)     // Catch:{ all -> 0x0051 }
            throw r8
        L_0x0060:
            monitor-enter(r1)
            java.lang.Object r2 = r0.f671c     // Catch:{ all -> 0x006d }
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2     // Catch:{ all -> 0x006d }
            java.lang.Object r2 = r2.get(r9)     // Catch:{ all -> 0x006d }
            if (r2 != 0) goto L_0x006f
            monitor-exit(r1)     // Catch:{ all -> 0x006d }
            goto L_0x0022
        L_0x006d:
            r8 = move-exception
            goto L_0x0086
        L_0x006f:
            r9 = r2
            R8.p r9 = (R8.C0180p) r9     // Catch:{ all -> 0x006d }
            monitor-exit(r1)     // Catch:{ all -> 0x006d }
        L_0x0073:
            R8.x r6 = new R8.x
            q8.h r4 = r9.f5196b
            R8.k r5 = r9.f5197c
            R8.O r1 = r9.f5195a
            r0 = r6
            r2 = r8
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r8 = r9.a(r6, r10)
        L_0x0085:
            return r8
        L_0x0086:
            monitor-exit(r1)     // Catch:{ all -> 0x006d }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: R8.Q.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
