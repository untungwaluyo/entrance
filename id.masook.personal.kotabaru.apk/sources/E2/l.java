package E2;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f970b;

    public /* synthetic */ l(n nVar, int i6) {
        this.f969a = i6;
        this.f970b = nVar;
    }

    private final void a() {
        n nVar = this.f970b;
        synchronized (nVar) {
            if (nVar.f973a == 1) {
                nVar.a("Timed out while binding");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0055, code lost:
        if (android.util.Log.isLoggable("MessengerIpcClient", 3) == false) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0057, code lost:
        "Sending ".concat(java.lang.String.valueOf(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0060, code lost:
        r2 = r0.f978f;
        r3 = r0.f974b;
        r4 = r1.f981c;
        r5 = android.os.Message.obtain();
        r5.what = r4;
        r5.arg1 = r1.f979a;
        r5.replyTo = r3;
        r3 = new android.os.Bundle();
        r3.putBoolean("oneWay", r1.a());
        r3.putString("pkg", ((android.content.Context) r2.f986b).getPackageName());
        r3.putBundle("data", r1.f982d);
        r5.setData(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r1 = r0.f975c;
        r2 = (android.os.Messenger) r1.f18995b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009d, code lost:
        if (r2 == null) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        r2.send(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a4, code lost:
        r1 = (E2.h) r1.f18996c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a8, code lost:
        if (r1 == null) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00aa, code lost:
        r1 = r1.f955a;
        r1.getClass();
        r1.send(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00bb, code lost:
        throw new java.lang.IllegalStateException("Both messengers are null");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bc, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00bd, code lost:
        r0.a(r1.getMessage());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r7 = this;
            int r0 = r7.f969a
            switch(r0) {
                case 0: goto L_0x0011;
                case 1: goto L_0x000d;
                default: goto L_0x0005;
            }
        L_0x0005:
            E2.n r0 = r7.f970b
            java.lang.String r1 = "Service disconnected"
            r0.a(r1)
            return
        L_0x000d:
            r7.a()
            return
        L_0x0011:
            E2.n r0 = r7.f970b
            monitor-enter(r0)
            int r1 = r0.f973a     // Catch:{ all -> 0x001b }
            r2 = 2
            if (r1 == r2) goto L_0x001e
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            goto L_0x002a
        L_0x001b:
            r1 = move-exception
            goto L_0x00c6
        L_0x001e:
            java.util.ArrayDeque r1 = r0.f976d     // Catch:{ all -> 0x001b }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001b }
            if (r1 == 0) goto L_0x002b
            r0.c()     // Catch:{ all -> 0x001b }
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
        L_0x002a:
            return
        L_0x002b:
            java.util.ArrayDeque r1 = r0.f976d     // Catch:{ all -> 0x001b }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x001b }
            E2.o r1 = (E2.o) r1     // Catch:{ all -> 0x001b }
            android.util.SparseArray r2 = r0.f977e     // Catch:{ all -> 0x001b }
            int r3 = r1.f979a     // Catch:{ all -> 0x001b }
            r2.put(r3, r1)     // Catch:{ all -> 0x001b }
            E2.q r2 = r0.f978f     // Catch:{ all -> 0x001b }
            java.lang.Object r2 = r2.f987c     // Catch:{ all -> 0x001b }
            java.util.concurrent.ScheduledExecutorService r2 = (java.util.concurrent.ScheduledExecutorService) r2     // Catch:{ all -> 0x001b }
            U3.a r3 = new U3.a     // Catch:{ all -> 0x001b }
            r4 = 2
            r3.<init>((java.lang.Object) r0, (java.lang.Object) r1, (int) r4)     // Catch:{ all -> 0x001b }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x001b }
            r5 = 30
            r2.schedule(r3, r5, r4)     // Catch:{ all -> 0x001b }
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            java.lang.String r2 = "MessengerIpcClient"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L_0x0060
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "Sending "
            r3.concat(r2)
        L_0x0060:
            E2.q r2 = r0.f978f
            android.os.Messenger r3 = r0.f974b
            int r4 = r1.f981c
            java.lang.Object r2 = r2.f986b
            android.content.Context r2 = (android.content.Context) r2
            android.os.Message r5 = android.os.Message.obtain()
            r5.what = r4
            int r4 = r1.f979a
            r5.arg1 = r4
            r5.replyTo = r3
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            boolean r4 = r1.a()
            java.lang.String r6 = "oneWay"
            r3.putBoolean(r6, r4)
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r4 = "pkg"
            r3.putString(r4, r2)
            android.os.Bundle r1 = r1.f982d
            java.lang.String r2 = "data"
            r3.putBundle(r2, r1)
            r5.setData(r3)
            io.sentry.internal.debugmeta.c r1 = r0.f975c     // Catch:{ RemoteException -> 0x00bc }
            java.lang.Object r2 = r1.f18995b     // Catch:{ RemoteException -> 0x00bc }
            android.os.Messenger r2 = (android.os.Messenger) r2     // Catch:{ RemoteException -> 0x00bc }
            if (r2 == 0) goto L_0x00a4
            r2.send(r5)     // Catch:{ RemoteException -> 0x00bc }
            goto L_0x0011
        L_0x00a4:
            java.lang.Object r1 = r1.f18996c     // Catch:{ RemoteException -> 0x00bc }
            E2.h r1 = (E2.h) r1     // Catch:{ RemoteException -> 0x00bc }
            if (r1 == 0) goto L_0x00b4
            android.os.Messenger r1 = r1.f955a     // Catch:{ RemoteException -> 0x00bc }
            r1.getClass()     // Catch:{ RemoteException -> 0x00bc }
            r1.send(r5)     // Catch:{ RemoteException -> 0x00bc }
            goto L_0x0011
        L_0x00b4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ RemoteException -> 0x00bc }
            java.lang.String r2 = "Both messengers are null"
            r1.<init>(r2)     // Catch:{ RemoteException -> 0x00bc }
            throw r1     // Catch:{ RemoteException -> 0x00bc }
        L_0x00bc:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            r0.a(r1)
            goto L_0x0011
        L_0x00c6:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.l.run():void");
    }
}
