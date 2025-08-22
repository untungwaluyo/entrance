package S;

import U.a;

public final class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5243a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5244b;

    public /* synthetic */ g(Object obj, int i6) {
        this.f5243a = i6;
        this.f5244b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        if (r0 >= r2.size()) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        ((U.a) r2.get(r0)).a(r5);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f5243a
            switch(r0) {
                case 0: goto L_0x003a;
                default: goto L_0x0005;
            }
        L_0x0005:
            S.h r5 = (S.h) r5
            java.lang.Object r0 = S.i.f5249c
            monitor-enter(r0)
            u.i r1 = S.i.f5250d     // Catch:{ all -> 0x001a }
            java.lang.Object r2 = r4.f5244b     // Catch:{ all -> 0x001a }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x001a }
            java.lang.Object r2 = r1.get(r2)     // Catch:{ all -> 0x001a }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x001a }
            if (r2 != 0) goto L_0x001c
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            goto L_0x0037
        L_0x001a:
            r5 = move-exception
            goto L_0x0038
        L_0x001c:
            java.lang.Object r3 = r4.f5244b     // Catch:{ all -> 0x001a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x001a }
            r1.remove(r3)     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            r0 = 0
        L_0x0025:
            int r1 = r2.size()
            if (r0 >= r1) goto L_0x0037
            java.lang.Object r1 = r2.get(r0)
            U.a r1 = (U.a) r1
            r1.a(r5)
            int r0 = r0 + 1
            goto L_0x0025
        L_0x0037:
            return
        L_0x0038:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r5
        L_0x003a:
            S.h r5 = (S.h) r5
            if (r5 != 0) goto L_0x0044
            S.h r5 = new S.h
            r0 = -3
            r5.<init>((int) r0)
        L_0x0044:
            java.lang.Object r0 = r4.f5244b
            K5.h r0 = (K5.h) r0
            r0.z(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S.g.a(java.lang.Object):void");
    }
}
