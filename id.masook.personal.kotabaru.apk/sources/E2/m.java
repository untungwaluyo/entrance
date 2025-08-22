package E2;

import K4.c;
import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class m implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f972b;

    public /* synthetic */ m(Object obj, int i6) {
        this.f971a = i6;
        this.f972b = obj;
    }

    private final boolean a(Message message) {
        if (message.what != 0) {
            return false;
        }
        c cVar = (c) this.f972b;
        if (message.obj == null) {
            synchronized (cVar.f3545b) {
                throw null;
            }
        }
        throw new ClassCastException();
    }

    /* JADX WARNING: type inference failed for: r5v4, types: [java.lang.Exception, E2.p] */
    /* JADX WARNING: type inference failed for: r0v13, types: [java.lang.Exception, E2.p] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        r5 = r5.getData();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0058, code lost:
        if (r5.getBoolean("unsupported", false) == false) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
        r2.b(new java.lang.Exception("Not supported by GmsCore", (java.lang.Throwable) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0068, code lost:
        switch(r2.f983e) {
            case 0: goto L_0x008a;
            default: goto L_0x006b;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006b, code lost:
        r5 = r5.getBundle("data");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0071, code lost:
        if (r5 != null) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0073, code lost:
        r5 = android.os.Bundle.EMPTY;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007c, code lost:
        if (android.util.Log.isLoggable("MessengerIpcClient", 3) == false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007e, code lost:
        r2.toString();
        java.lang.String.valueOf(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0084, code lost:
        r2.f980b.a(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0092, code lost:
        if (r5.getBoolean("ack", false) == false) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x009b, code lost:
        if (android.util.Log.isLoggable("MessengerIpcClient", 3) == false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x009d, code lost:
        r2.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a0, code lost:
        r2.f980b.a((java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a6, code lost:
        r2.b(new java.lang.Exception("Invalid response to one way request", (java.lang.Throwable) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            int r0 = r4.f971a
            switch(r0) {
                case 0: goto L_0x0029;
                case 1: goto L_0x0024;
                default: goto L_0x0005;
            }
        L_0x0005:
            int r0 = r5.what
            java.lang.Object r1 = r4.f972b
            U1.g r1 = (U1.g) r1
            r2 = 1
            if (r0 != r2) goto L_0x0016
            java.lang.Object r5 = r5.obj
            U1.e r5 = (U1.e) r5
            r1.b(r5)
            goto L_0x0023
        L_0x0016:
            r2 = 2
            if (r0 != r2) goto L_0x0022
            java.lang.Object r5 = r5.obj
            U1.e r5 = (U1.e) r5
            com.bumptech.glide.m r0 = r1.f5551d
            r0.b(r5)
        L_0x0022:
            r2 = 0
        L_0x0023:
            return r2
        L_0x0024:
            boolean r5 = r4.a(r5)
            return r5
        L_0x0029:
            java.lang.String r0 = "MessengerIpcClient"
            int r1 = r5.arg1
            r2 = 3
            android.util.Log.isLoggable(r0, r2)
            java.lang.Object r0 = r4.f972b
            E2.n r0 = (E2.n) r0
            monitor-enter(r0)
            android.util.SparseArray r2 = r0.f977e     // Catch:{ all -> 0x0042 }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x0042 }
            E2.o r2 = (E2.o) r2     // Catch:{ all -> 0x0042 }
            if (r2 != 0) goto L_0x0044
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            goto L_0x00b0
        L_0x0042:
            r5 = move-exception
            goto L_0x00b2
        L_0x0044:
            android.util.SparseArray r3 = r0.f977e     // Catch:{ all -> 0x0042 }
            r3.remove(r1)     // Catch:{ all -> 0x0042 }
            r0.c()     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            android.os.Bundle r5 = r5.getData()
            java.lang.String r0 = "unsupported"
            r1 = 0
            boolean r0 = r5.getBoolean(r0, r1)
            if (r0 == 0) goto L_0x0066
            java.lang.String r5 = "Not supported by GmsCore"
            E2.p r0 = new E2.p
            r1 = 0
            r0.<init>(r5, r1)
            r2.b(r0)
            goto L_0x00b0
        L_0x0066:
            int r0 = r2.f983e
            switch(r0) {
                case 0: goto L_0x008a;
                default: goto L_0x006b;
            }
        L_0x006b:
            java.lang.String r0 = "data"
            android.os.Bundle r5 = r5.getBundle(r0)
            if (r5 != 0) goto L_0x0075
            android.os.Bundle r5 = android.os.Bundle.EMPTY
        L_0x0075:
            java.lang.String r0 = "MessengerIpcClient"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L_0x0084
            r2.toString()
            java.lang.String.valueOf(r5)
        L_0x0084:
            f3.j r0 = r2.f980b
            r0.a(r5)
            goto L_0x00b0
        L_0x008a:
            java.lang.String r0 = "ack"
            r1 = 0
            boolean r5 = r5.getBoolean(r0, r1)
            r0 = 0
            if (r5 == 0) goto L_0x00a6
            java.lang.String r5 = "MessengerIpcClient"
            r1 = 3
            boolean r5 = android.util.Log.isLoggable(r5, r1)
            if (r5 == 0) goto L_0x00a0
            r2.toString()
        L_0x00a0:
            f3.j r5 = r2.f980b
            r5.a(r0)
            goto L_0x00b0
        L_0x00a6:
            E2.p r5 = new E2.p
            java.lang.String r1 = "Invalid response to one way request"
            r5.<init>(r1, r0)
            r2.b(r5)
        L_0x00b0:
            r5 = 1
            return r5
        L_0x00b2:
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.m.handleMessage(android.os.Message):boolean");
    }
}
