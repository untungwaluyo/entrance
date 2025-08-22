package y1;

import java.io.Closeable;
import java.net.HttpURLConnection;

/* renamed from: y1.a  reason: case insensitive filesystem */
public final class C1864a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final HttpURLConnection f24368a;

    public C1864a(HttpURLConnection httpURLConnection) {
        this.f24368a = httpURLConnection;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:15|21|22|23|24) */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|18|19|27) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x005c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006d */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:18:0x005c=Splitter:B:18:0x005c, B:23:0x006d=Splitter:B:23:0x006d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r4 = this;
            java.net.HttpURLConnection r0 = r4.f24368a
            r1 = 0
            int r2 = r0.getResponseCode()     // Catch:{ IOException -> 0x000e }
            int r2 = r2 / 100
            r3 = 2
            if (r2 != r3) goto L_0x000f
            r1 = 1
            goto L_0x000f
        L_0x000e:
        L_0x000f:
            if (r1 == 0) goto L_0x0013
            r0 = 0
            goto L_0x0067
        L_0x0013:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0068 }
            r1.<init>()     // Catch:{ IOException -> 0x0068 }
            java.lang.String r2 = "Unable to fetch "
            r1.append(r2)     // Catch:{ IOException -> 0x0068 }
            java.net.URL r2 = r0.getURL()     // Catch:{ IOException -> 0x0068 }
            r1.append(r2)     // Catch:{ IOException -> 0x0068 }
            java.lang.String r2 = ". Failed with "
            r1.append(r2)     // Catch:{ IOException -> 0x0068 }
            int r2 = r0.getResponseCode()     // Catch:{ IOException -> 0x0068 }
            r1.append(r2)     // Catch:{ IOException -> 0x0068 }
            java.lang.String r2 = "\n"
            r1.append(r2)     // Catch:{ IOException -> 0x0068 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0068 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0068 }
            java.io.InputStream r0 = r0.getErrorStream()     // Catch:{ IOException -> 0x0068 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x0068 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0068 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0068 }
            r0.<init>()     // Catch:{ IOException -> 0x0068 }
        L_0x0048:
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0057 }
            if (r3 == 0) goto L_0x0059
            r0.append(r3)     // Catch:{ all -> 0x0057 }
            r3 = 10
            r0.append(r3)     // Catch:{ all -> 0x0057 }
            goto L_0x0048
        L_0x0057:
            r0 = move-exception
            goto L_0x006a
        L_0x0059:
            r2.close()     // Catch:{ Exception -> 0x005c }
        L_0x005c:
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0068 }
            r1.append(r0)     // Catch:{ IOException -> 0x0068 }
            java.lang.String r0 = r1.toString()     // Catch:{ IOException -> 0x0068 }
        L_0x0067:
            return r0
        L_0x0068:
            r0 = move-exception
            goto L_0x006e
        L_0x006a:
            r2.close()     // Catch:{ Exception -> 0x006d }
        L_0x006d:
            throw r0     // Catch:{ IOException -> 0x0068 }
        L_0x006e:
            java.lang.String r1 = "get error failed "
            B1.c.c(r1, r0)
            java.lang.String r0 = r0.getMessage()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1864a.b():java.lang.String");
    }

    public final void close() {
        this.f24368a.disconnect();
    }
}
