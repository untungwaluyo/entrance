package p1;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f22013b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f22014c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f22015d;

    public /* synthetic */ i(Context context, String str, String str2, int i6) {
        this.f22012a = i6;
        this.f22013b = context;
        this.f22014c = str;
        this.f22015d = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b3, code lost:
        if (r7 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x011a A[SYNTHETIC, Splitter:B:79:0x011a] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0134 A[SYNTHETIC, Splitter:B:91:0x0134] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r11 = this;
            int r0 = r11.f22012a
            switch(r0) {
                case 0: goto L_0x0010;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.Context r0 = r11.f22013b
            java.lang.String r1 = r11.f22014c
            java.lang.String r2 = r11.f22015d
            p1.z r0 = p1.l.b(r0, r1, r2)
            return r0
        L_0x0010:
            android.content.Context r2 = r11.f22013b
            java.lang.String r3 = r11.f22014c
            java.lang.String r0 = r11.f22015d
            y1.e r1 = l1.C1393f.f20355a
            if (r1 != 0) goto L_0x0039
            java.lang.Class<y1.e> r4 = y1.C1868e.class
            monitor-enter(r4)
            y1.e r1 = l1.C1393f.f20355a     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0035
            y1.e r1 = new y1.e     // Catch:{ all -> 0x0033 }
            y1.d r5 = l1.C1393f.q(r2)     // Catch:{ all -> 0x0033 }
            y1.b r6 = new y1.b     // Catch:{ all -> 0x0033 }
            r6.<init>()     // Catch:{ all -> 0x0033 }
            r7 = 0
            r1.<init>(r5, r6, r7)     // Catch:{ all -> 0x0033 }
            l1.C1393f.f20355a = r1     // Catch:{ all -> 0x0033 }
            goto L_0x0035
        L_0x0033:
            r0 = move-exception
            goto L_0x0037
        L_0x0035:
            monitor-exit(r4)     // Catch:{ all -> 0x0033 }
            goto L_0x0039
        L_0x0037:
            monitor-exit(r4)     // Catch:{ all -> 0x0033 }
            throw r0
        L_0x0039:
            r4 = 2
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L_0x007f
            java.lang.Object r7 = r1.f24377b
            y1.d r7 = (y1.C1867d) r7
            java.io.File r7 = r7.w(r3)     // Catch:{ FileNotFoundException -> 0x007b }
            if (r7 != 0) goto L_0x004a
        L_0x0048:
            r7 = r6
            goto L_0x007d
        L_0x004a:
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x007b }
            r8.<init>(r7)     // Catch:{ FileNotFoundException -> 0x007b }
            java.lang.String r9 = r7.getAbsolutePath()
            java.lang.String r10 = ".zip"
            boolean r9 = r9.endsWith(r10)
            if (r9 == 0) goto L_0x005e
            y1.c r9 = y1.C1866c.ZIP
            goto L_0x006f
        L_0x005e:
            java.lang.String r9 = r7.getAbsolutePath()
            java.lang.String r10 = ".gz"
            boolean r9 = r9.endsWith(r10)
            if (r9 == 0) goto L_0x006d
            y1.c r9 = y1.C1866c.GZIP
            goto L_0x006f
        L_0x006d:
            y1.c r9 = y1.C1866c.JSON
        L_0x006f:
            r7.getAbsolutePath()
            B1.c.a()
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r9, r8)
            goto L_0x007d
        L_0x007b:
            goto L_0x0048
        L_0x007d:
            if (r7 != 0) goto L_0x0081
        L_0x007f:
            r7 = r6
            goto L_0x00b5
        L_0x0081:
            java.lang.Object r8 = r7.first
            y1.c r8 = (y1.C1866c) r8
            java.lang.Object r7 = r7.second
            java.io.InputStream r7 = (java.io.InputStream) r7
            int r8 = r8.ordinal()
            if (r8 == r5) goto L_0x00a8
            if (r8 == r4) goto L_0x0096
            p1.z r7 = p1.l.d(r7, r0)
            goto L_0x00b1
        L_0x0096:
            java.util.zip.GZIPInputStream r8 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x00a0 }
            r8.<init>(r7)     // Catch:{ IOException -> 0x00a0 }
            p1.z r7 = p1.l.d(r8, r0)     // Catch:{ IOException -> 0x00a0 }
            goto L_0x00b1
        L_0x00a0:
            r7 = move-exception
            p1.z r8 = new p1.z
            r8.<init>((java.lang.Throwable) r7)
            r7 = r8
            goto L_0x00b1
        L_0x00a8:
            java.util.zip.ZipInputStream r8 = new java.util.zip.ZipInputStream
            r8.<init>(r7)
            p1.z r7 = p1.l.g(r2, r8, r0)
        L_0x00b1:
            p1.h r7 = r7.f22134a
            if (r7 == 0) goto L_0x007f
        L_0x00b5:
            if (r7 == 0) goto L_0x00be
            p1.z r1 = new p1.z
            r1.<init>((p1.h) r7)
            goto L_0x0123
        L_0x00be:
            B1.c.a()
            java.lang.String r7 = "LottieFetchResult close failed "
            B1.c.a()
            y1.a r8 = y1.C1865b.a(r3)     // Catch:{ Exception -> 0x0112 }
            java.net.HttpURLConnection r6 = r8.f24368a
            r9 = 0
            int r10 = r6.getResponseCode()     // Catch:{ IOException -> 0x00d9 }
            int r10 = r10 / 100
            if (r10 != r4) goto L_0x00d6
            goto L_0x00d7
        L_0x00d6:
            r5 = 0
        L_0x00d7:
            r9 = r5
            goto L_0x00df
        L_0x00d9:
            goto L_0x00df
        L_0x00db:
            r6 = r8
            goto L_0x0132
        L_0x00dd:
            r6 = r8
            goto L_0x0113
        L_0x00df:
            if (r9 == 0) goto L_0x0100
            java.io.InputStream r4 = r6.getInputStream()     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            java.lang.String r5 = r6.getContentType()     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            r6 = r0
            p1.z r1 = r1.n(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            p1.h r2 = r1.f22134a     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            B1.c.a()     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            r8.close()     // Catch:{ IOException -> 0x00f7 }
            goto L_0x0123
        L_0x00f7:
            r2 = move-exception
            B1.c.c(r7, r2)
            goto L_0x0123
        L_0x00fc:
            r0 = move-exception
            goto L_0x00db
        L_0x00fe:
            r1 = move-exception
            goto L_0x00dd
        L_0x0100:
            p1.z r1 = new p1.z     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            java.lang.String r3 = r8.b()     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            r2.<init>(r3)     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            r1.<init>((java.lang.Throwable) r2)     // Catch:{ Exception -> 0x00fe, all -> 0x00fc }
            r8.close()     // Catch:{ IOException -> 0x00f7 }
            goto L_0x0123
        L_0x0112:
            r1 = move-exception
        L_0x0113:
            p1.z r2 = new p1.z     // Catch:{ all -> 0x0131 }
            r2.<init>((java.lang.Throwable) r1)     // Catch:{ all -> 0x0131 }
            if (r6 == 0) goto L_0x0122
            r6.close()     // Catch:{ IOException -> 0x011e }
            goto L_0x0122
        L_0x011e:
            r1 = move-exception
            B1.c.c(r7, r1)
        L_0x0122:
            r1 = r2
        L_0x0123:
            if (r0 == 0) goto L_0x0130
            p1.h r2 = r1.f22134a
            if (r2 == 0) goto L_0x0130
            u1.g r3 = u1.C1757g.f23444b
            H0.w0 r3 = r3.f23445a
            r3.k(r0, r2)
        L_0x0130:
            return r1
        L_0x0131:
            r0 = move-exception
        L_0x0132:
            if (r6 == 0) goto L_0x013c
            r6.close()     // Catch:{ IOException -> 0x0138 }
            goto L_0x013c
        L_0x0138:
            r1 = move-exception
            B1.c.c(r7, r1)
        L_0x013c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.i.call():java.lang.Object");
    }
}
