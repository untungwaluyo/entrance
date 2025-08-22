package x8;

import V7.a;

public final class p implements a {

    /* renamed from: a  reason: collision with root package name */
    public final u f24260a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f24261b;

    public p(q qVar, u uVar) {
        this.f24261b = qVar;
        this.f24260a = uVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0027, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0028, code lost:
        r4 = r3;
        r3 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0035, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0027 A[ExcHandler: IOException (r3v4 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:1:0x0008] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r6 = this;
            x8.q r0 = r6.f24261b
            x8.u r1 = r6.f24260a
            x8.b r2 = x8.C1846b.INTERNAL_ERROR
            r3 = 1
            r4 = 0
            boolean r3 = r1.a(r3, r6)     // Catch:{ IOException -> 0x0027, all -> 0x0035 }
            if (r3 == 0) goto L_0x002b
        L_0x000e:
            r3 = 0
            boolean r3 = r1.a(r3, r6)     // Catch:{ IOException -> 0x0027, all -> 0x0024 }
            if (r3 != 0) goto L_0x000e
            x8.b r3 = x8.C1846b.NO_ERROR     // Catch:{ IOException -> 0x0027, all -> 0x0024 }
            x8.b r2 = x8.C1846b.CANCEL     // Catch:{ IOException -> 0x0022 }
            r0.a(r3, r2, r4)
        L_0x001c:
            r8.C1681c.b(r1)
            goto L_0x003d
        L_0x0020:
            r5 = move-exception
            goto L_0x0040
        L_0x0022:
            r4 = move-exception
            goto L_0x0037
        L_0x0024:
            r5 = move-exception
        L_0x0025:
            r3 = r2
            goto L_0x0040
        L_0x0027:
            r3 = move-exception
            r4 = r3
            r3 = r2
            goto L_0x0037
        L_0x002b:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ IOException -> 0x0027, all -> 0x0035 }
            java.lang.String r5 = "Required SETTINGS preface not received"
            r3.<init>(r5)     // Catch:{ IOException -> 0x0027, all -> 0x0035 }
            throw r3     // Catch:{ IOException -> 0x0027, all -> 0x0035 }
        L_0x0033:
            r5 = r3
            goto L_0x0025
        L_0x0035:
            r3 = move-exception
            goto L_0x0033
        L_0x0037:
            x8.b r2 = x8.C1846b.PROTOCOL_ERROR     // Catch:{ all -> 0x0020 }
            r0.a(r2, r2, r4)
            goto L_0x001c
        L_0x003d:
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x0040:
            r0.a(r3, r2, r4)
            r8.C1681c.b(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.p.invoke():java.lang.Object");
    }
}
