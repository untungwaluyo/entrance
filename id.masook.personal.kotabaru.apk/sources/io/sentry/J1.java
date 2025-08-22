package io.sentry;

import java.io.File;
import java.util.concurrent.Callable;

public final /* synthetic */ class J1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18097a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18098b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1191c0 f18099c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f18100d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f18101e;

    public /* synthetic */ J1(C1156a aVar, long j, C1191c0 c0Var, ILogger iLogger) {
        this.f18100d = aVar;
        this.f18098b = j;
        this.f18099c = c0Var;
        this.f18101e = iLogger;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: byte[]} */
    /* JADX WARNING: Can't wrap try/catch for region: R(15:9|10|11|12|13|14|15|16|17|18|19|20|21|22|23) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0060, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0062, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0066, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006b, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r0.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0074, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r0.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008e, code lost:
        throw new java.lang.Exception("Failed to serialize profiling trace data\n" + r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008f, code lost:
        r3.delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0092, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x003e */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f18101e
            long r1 = r10.f18098b
            java.lang.Object r3 = r10.f18100d
            io.sentry.c0 r4 = r10.f18099c
            int r5 = r10.f18097a
            switch(r5) {
                case 0: goto L_0x00b4;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.String r5 = "Failed to serialize profiling trace data\n"
            java.io.File r3 = (java.io.File) r3
            boolean r6 = r3.exists()
            if (r6 == 0) goto L_0x00a2
            java.lang.String r6 = r3.getPath()
            byte[] r1 = com.bumptech.glide.d.y(r1, r6)
            java.lang.String r2 = new java.lang.String     // Catch:{ UnsupportedEncodingException -> 0x009b }
            byte[] r1 = io.sentry.vendor.a.a(r1)     // Catch:{ UnsupportedEncodingException -> 0x009b }
            java.lang.String r6 = "US-ASCII"
            r2.<init>(r1, r6)     // Catch:{ UnsupportedEncodingException -> 0x009b }
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L_0x0093
            io.sentry.d1 r0 = (io.sentry.C1196d1) r0
            r0.f18902B = r2
            java.util.concurrent.Callable r1 = r0.f18905b     // Catch:{ all -> 0x003e }
            java.lang.Object r1 = r1.call()     // Catch:{ all -> 0x003e }
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x003e }
            r0.f18914l = r1     // Catch:{ all -> 0x003e }
        L_0x003e:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x0062 }
            r1.<init>()     // Catch:{ IOException -> 0x0062 }
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch:{ all -> 0x0064 }
            java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0064 }
            java.nio.charset.Charset r7 = io.sentry.K1.f18104d     // Catch:{ all -> 0x0064 }
            r6.<init>(r1, r7)     // Catch:{ all -> 0x0064 }
            r2.<init>(r6)     // Catch:{ all -> 0x0064 }
            r4.e(r0, r2)     // Catch:{ all -> 0x0066 }
            byte[] r0 = r1.toByteArray()     // Catch:{ all -> 0x0066 }
            r2.close()     // Catch:{ all -> 0x0064 }
            r1.close()     // Catch:{ IOException -> 0x0062 }
            r3.delete()
            return r0
        L_0x0060:
            r0 = move-exception
            goto L_0x008f
        L_0x0062:
            r0 = move-exception
            goto L_0x0079
        L_0x0064:
            r0 = move-exception
            goto L_0x0070
        L_0x0066:
            r0 = move-exception
            r2.close()     // Catch:{ all -> 0x006b }
            goto L_0x006f
        L_0x006b:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch:{ all -> 0x0064 }
        L_0x006f:
            throw r0     // Catch:{ all -> 0x0064 }
        L_0x0070:
            r1.close()     // Catch:{ all -> 0x0074 }
            goto L_0x0078
        L_0x0074:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ IOException -> 0x0062 }
        L_0x0078:
            throw r0     // Catch:{ IOException -> 0x0062 }
        L_0x0079:
            io.sentry.exception.b r1 = new io.sentry.exception.b     // Catch:{ all -> 0x0060 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0060 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0060 }
            r2.<init>(r5)     // Catch:{ all -> 0x0060 }
            r2.append(r0)     // Catch:{ all -> 0x0060 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0060 }
            r1.<init>(r0)     // Catch:{ all -> 0x0060 }
            throw r1     // Catch:{ all -> 0x0060 }
        L_0x008f:
            r3.delete()
            throw r0
        L_0x0093:
            io.sentry.exception.b r0 = new io.sentry.exception.b
            java.lang.String r1 = "Profiling trace file is empty"
            r0.<init>(r1)
            throw r0
        L_0x009b:
            r0 = move-exception
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>(r0)
            throw r1
        L_0x00a2:
            io.sentry.exception.b r0 = new io.sentry.exception.b
            java.lang.String r1 = r3.getName()
            java.lang.String r2 = "Dropping profiling trace data, because the file '"
            java.lang.String r3 = "' doesn't exists"
            java.lang.String r1 = A1.c.k(r2, r1, r3)
            r0.<init>(r1)
            throw r0
        L_0x00b4:
            io.sentry.a r3 = (io.sentry.C1156a) r3
            byte[] r5 = r3.f18193a
            java.lang.String r6 = r3.f18196d
            if (r5 == 0) goto L_0x00c2
            int r0 = r5.length
            long r3 = (long) r0
            io.sentry.K1.a(r3, r1, r6)
            goto L_0x0124
        L_0x00c2:
            io.sentry.protocol.F r5 = r3.f18194b
            if (r5 == 0) goto L_0x0112
            java.nio.charset.Charset r3 = io.sentry.util.b.f19459a
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x00e8 }
            r3.<init>()     // Catch:{ all -> 0x00e8 }
            java.io.BufferedWriter r7 = new java.io.BufferedWriter     // Catch:{ all -> 0x00ea }
            java.io.OutputStreamWriter r8 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00ea }
            java.nio.charset.Charset r9 = io.sentry.util.b.f19459a     // Catch:{ all -> 0x00ea }
            r8.<init>(r3, r9)     // Catch:{ all -> 0x00ea }
            r7.<init>(r8)     // Catch:{ all -> 0x00ea }
            r4.e(r5, r7)     // Catch:{ all -> 0x00ec }
            byte[] r4 = r3.toByteArray()     // Catch:{ all -> 0x00ec }
            r7.close()     // Catch:{ all -> 0x00ea }
            r3.close()     // Catch:{ all -> 0x00e8 }
            r5 = r4
            goto L_0x010a
        L_0x00e8:
            r3 = move-exception
            goto L_0x00ff
        L_0x00ea:
            r4 = move-exception
            goto L_0x00f6
        L_0x00ec:
            r4 = move-exception
            r7.close()     // Catch:{ all -> 0x00f1 }
            goto L_0x00f5
        L_0x00f1:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch:{ all -> 0x00ea }
        L_0x00f5:
            throw r4     // Catch:{ all -> 0x00ea }
        L_0x00f6:
            r3.close()     // Catch:{ all -> 0x00fa }
            goto L_0x00fe
        L_0x00fa:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch:{ all -> 0x00e8 }
        L_0x00fe:
            throw r4     // Catch:{ all -> 0x00e8 }
        L_0x00ff:
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Could not serialize serializable"
            io.sentry.ILogger r0 = (io.sentry.ILogger) r0
            r0.q(r4, r5, r3)
            r0 = 0
            r5 = r0
        L_0x010a:
            if (r5 == 0) goto L_0x0125
            int r0 = r5.length
            long r3 = (long) r0
            io.sentry.K1.a(r3, r1, r6)
            goto L_0x0124
        L_0x0112:
            I4.i r0 = r3.f18195c
            if (r0 == 0) goto L_0x0125
            java.lang.Object r0 = r0.call()
            r5 = r0
            byte[] r5 = (byte[]) r5
            if (r5 == 0) goto L_0x0125
            int r0 = r5.length
            long r3 = (long) r0
            io.sentry.K1.a(r3, r1, r6)
        L_0x0124:
            return r5
        L_0x0125:
            io.sentry.exception.b r0 = new io.sentry.exception.b
            java.lang.String r1 = "Couldn't attach the attachment "
            java.lang.String r2 = ".\nPlease check that either bytes, serializable, path or provider is set."
            java.lang.String r1 = A1.c.k(r1, r6, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.J1.call():java.lang.Object");
    }

    public /* synthetic */ J1(File file, long j, C1196d1 d1Var, C1191c0 c0Var) {
        this.f18100d = file;
        this.f18098b = j;
        this.f18101e = d1Var;
        this.f18099c = c0Var;
    }
}
