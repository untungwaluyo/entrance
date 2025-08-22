package v2;

import p2.i;

/* renamed from: v2.e  reason: case insensitive filesystem */
public final /* synthetic */ class C1790e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1793h f23638a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f23639b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f23640c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f23641d;

    public /* synthetic */ C1790e(C1793h hVar, i iVar, int i6, Runnable runnable) {
        this.f23638a = hVar;
        this.f23639b = iVar;
        this.f23640c = i6;
        this.f23641d = runnable;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r3.f23651d.a(r0, r1 + 1, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r2.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0052, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0035, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0045 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            p2.i r0 = r8.f23639b
            int r1 = r8.f23640c
            java.lang.Runnable r2 = r8.f23641d
            v2.h r3 = r8.f23638a
            x2.c r4 = r3.f23653f
            w2.d r5 = r3.f23650c     // Catch:{ a -> 0x0045 }
            java.util.Objects.requireNonNull(r5)     // Catch:{ a -> 0x0045 }
            l6.d r6 = new l6.d     // Catch:{ a -> 0x0045 }
            r7 = 3
            r6.<init>(r5, r7)     // Catch:{ a -> 0x0045 }
            r5 = r4
            w2.h r5 = (w2.h) r5     // Catch:{ a -> 0x0045 }
            r5.o(r6)     // Catch:{ a -> 0x0045 }
            android.content.Context r5 = r3.f23648a     // Catch:{ a -> 0x0045 }
            java.lang.String r6 = "connectivity"
            java.lang.Object r5 = r5.getSystemService(r6)     // Catch:{ a -> 0x0045 }
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5     // Catch:{ a -> 0x0045 }
            android.net.NetworkInfo r5 = r5.getActiveNetworkInfo()     // Catch:{ a -> 0x0045 }
            if (r5 == 0) goto L_0x0037
            boolean r5 = r5.isConnected()     // Catch:{ a -> 0x0045 }
            if (r5 == 0) goto L_0x0037
            r3.a(r0, r1)     // Catch:{ a -> 0x0045 }
            goto L_0x0041
        L_0x0035:
            r0 = move-exception
            goto L_0x004f
        L_0x0037:
            v2.f r5 = new v2.f     // Catch:{ a -> 0x0045 }
            r5.<init>(r3, r0, r1)     // Catch:{ a -> 0x0045 }
            w2.h r4 = (w2.h) r4     // Catch:{ a -> 0x0045 }
            r4.o(r5)     // Catch:{ a -> 0x0045 }
        L_0x0041:
            r2.run()
            goto L_0x004e
        L_0x0045:
            v2.c r3 = r3.f23651d     // Catch:{ all -> 0x0035 }
            int r1 = r1 + 1
            r4 = 0
            r3.a(r0, r1, r4)     // Catch:{ all -> 0x0035 }
            goto L_0x0041
        L_0x004e:
            return
        L_0x004f:
            r2.run()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1790e.run():void");
    }
}
