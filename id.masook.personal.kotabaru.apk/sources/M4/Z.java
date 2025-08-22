package M4;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import f8.C0964u;

public final class Z extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4012e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f4013f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z(String str, d dVar) {
        super(2, dVar);
        this.f4013f = str;
    }

    public final d d(d dVar, Object obj) {
        return new Z(this.f4013f, dVar);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:17|(2:19|20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x006a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r6) {
        /*
            r5 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r5.f4012e
            r2 = 1
            if (r1 == 0) goto L_0x0015
            if (r1 != r2) goto L_0x000d
            com.bumptech.glide.c.p(r6)
            goto L_0x0023
        L_0x000d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0015:
            com.bumptech.glide.c.p(r6)
            N4.c r6 = N4.c.f4282a
            r5.f4012e = r2
            java.lang.Object r6 = r6.b(r5)
            if (r6 != r0) goto L_0x0023
            return r0
        L_0x0023:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Collection r6 = r6.values()
            java.lang.String r0 = r5.f4013f
            java.util.Iterator r6 = r6.iterator()
        L_0x002f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0078
            java.lang.Object r1 = r6.next()
            h4.j r1 = (h4.j) r1
            N4.e r2 = new N4.e
            r2.<init>(r0)
            r1.getClass()
            java.util.Objects.toString(r2)
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 3
            android.util.Log.isLoggable(r2, r3)
            h4.i r1 = r1.f16954b
            monitor-enter(r1)
            java.lang.String r2 = r1.f16952c     // Catch:{ all -> 0x006d }
            boolean r2 = java.util.Objects.equals(r2, r0)     // Catch:{ all -> 0x006d }
            if (r2 != 0) goto L_0x006f
            n4.b r2 = r1.f16950a     // Catch:{ all -> 0x006d }
            java.lang.String r3 = r1.f16951b     // Catch:{ all -> 0x006d }
            java.lang.String r4 = "aqs."
            if (r3 == 0) goto L_0x006a
            java.lang.String r4 = r4.concat(r0)     // Catch:{ IOException -> 0x006a }
            java.io.File r2 = r2.b(r3, r4)     // Catch:{ IOException -> 0x006a }
            r2.createNewFile()     // Catch:{ IOException -> 0x006a }
        L_0x006a:
            r1.f16952c = r0     // Catch:{ all -> 0x006d }
            goto L_0x006f
        L_0x006d:
            r6 = move-exception
            goto L_0x0076
        L_0x006f:
            monitor-exit(r1)
            N4.d r1 = N4.d.f4284a
            r1.toString()
            goto L_0x002f
        L_0x0076:
            monitor-exit(r1)     // Catch:{ all -> 0x006d }
            throw r6
        L_0x0078:
            H7.r r6 = H7.r.f2055a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.Z.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((Z) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
