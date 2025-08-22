package T0;

import L8.h;
import S0.b;
import android.database.DatabaseErrorHandler;

public final /* synthetic */ class d implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f5422a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f5423b;

    public /* synthetic */ d(b bVar, h hVar) {
        this.f5422a = bVar;
        this.f5423b = hVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002d, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r2 != null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        r1 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        if (r1.hasNext() != false) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        r2 = ((android.util.Pair) r1.next()).second;
        kotlin.jvm.internal.k.e(r2, "second");
        S0.b.a((java.lang.String) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004b, code lost:
        r0 = r1.getPath();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004f, code lost:
        if (r0 != null) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0051, code lost:
        S0.b.a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
        throw r4;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0029 */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d A[ExcHandler: all (r4v2 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r2 
      PHI: (r2v2 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) = (r2v1 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r2v8 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r2v8 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) binds: [B:6:0x0025, B:8:0x0029, B:9:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:6:0x0025] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCorruption(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            int r0 = T0.g.f5432h
            kotlin.jvm.internal.k.c(r4)
            L8.h r0 = r3.f5423b
            T0.c r4 = O2.a.g(r0, r4)
            S0.b r0 = r3.f5422a
            r0.getClass()
            java.lang.String r0 = "second"
            android.database.sqlite.SQLiteDatabase r1 = r4.f5421a
            boolean r2 = r1.isOpen()
            if (r2 != 0) goto L_0x0024
            java.lang.String r4 = r1.getPath()
            if (r4 == 0) goto L_0x007c
            S0.b.a(r4)
            goto L_0x007c
        L_0x0024:
            r2 = 0
            java.util.List r2 = r1.getAttachedDbs()     // Catch:{ SQLiteException -> 0x0029, all -> 0x002d }
        L_0x0029:
            r4.close()     // Catch:{ IOException -> 0x0055, all -> 0x002d }
            goto L_0x0056
        L_0x002d:
            r4 = move-exception
            if (r2 == 0) goto L_0x004b
            java.util.Iterator r1 = r2.iterator()
        L_0x0034:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0054
            java.lang.Object r2 = r1.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.second
            kotlin.jvm.internal.k.e(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            S0.b.a(r2)
            goto L_0x0034
        L_0x004b:
            java.lang.String r0 = r1.getPath()
            if (r0 == 0) goto L_0x0054
            S0.b.a(r0)
        L_0x0054:
            throw r4
        L_0x0055:
        L_0x0056:
            if (r2 == 0) goto L_0x0073
            java.util.Iterator r4 = r2.iterator()
        L_0x005c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x007c
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.second
            kotlin.jvm.internal.k.e(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            S0.b.a(r1)
            goto L_0x005c
        L_0x0073:
            java.lang.String r4 = r1.getPath()
            if (r4 == 0) goto L_0x007c
            S0.b.a(r4)
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.d.onCorruption(android.database.sqlite.SQLiteDatabase):void");
    }
}
