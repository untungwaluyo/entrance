package io.sentry.transport;

import V2.n;
import a.C0252a;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.server.http.HttpHeaders;
import io.sentry.C1219j1;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

public final class e {

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f19429e = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final Proxy f19430a;

    /* renamed from: b  reason: collision with root package name */
    public final n f19431b;

    /* renamed from: c  reason: collision with root package name */
    public final m2 f19432c;

    /* renamed from: d  reason: collision with root package name */
    public final o f19433d;

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(io.sentry.m2 r5, V2.n r6, io.sentry.transport.o r7) {
        /*
            r4 = this;
            r4.<init>()
            r4.f19431b = r6
            r4.f19432c = r5
            r4.f19433d = r7
            io.sentry.j2 r6 = r5.getProxy()
            if (r6 == 0) goto L_0x003d
            java.lang.String r7 = r6.f19018b
            if (r7 == 0) goto L_0x003d
            java.lang.String r6 = r6.f19017a
            java.net.Proxy$Type r0 = java.net.Proxy.Type.HTTP     // Catch:{ NumberFormatException -> 0x0026 }
            java.net.InetSocketAddress r1 = new java.net.InetSocketAddress     // Catch:{ NumberFormatException -> 0x0026 }
            int r2 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x0026 }
            r1.<init>(r6, r2)     // Catch:{ NumberFormatException -> 0x0026 }
            java.net.Proxy r6 = new java.net.Proxy     // Catch:{ NumberFormatException -> 0x0026 }
            r6.<init>(r0, r1)     // Catch:{ NumberFormatException -> 0x0026 }
            goto L_0x003e
        L_0x0026:
            r6 = move-exception
            io.sentry.m2 r0 = r4.f19432c
            io.sentry.ILogger r0 = r0.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.ERROR
            java.lang.String r2 = "Failed to parse Sentry Proxy port: "
            java.lang.String r3 = ". Proxy is ignored"
            java.lang.String r7 = A1.c.k(r2, r7, r3)
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.m(r1, r6, r7, r2)
        L_0x003d:
            r6 = 0
        L_0x003e:
            r4.f19430a = r6
            if (r6 == 0) goto L_0x0060
            io.sentry.j2 r6 = r5.getProxy()
            if (r6 == 0) goto L_0x0060
            io.sentry.j2 r6 = r5.getProxy()
            java.lang.String r6 = r6.f19019c
            io.sentry.j2 r5 = r5.getProxy()
            java.lang.String r5 = r5.f19020d
            if (r6 == 0) goto L_0x0060
            if (r5 == 0) goto L_0x0060
            io.sentry.transport.k r7 = new io.sentry.transport.k
            r7.<init>(r6, r5)
            java.net.Authenticator.setDefault(r7)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.transport.e.<init>(io.sentry.m2, V2.n, io.sentry.transport.o):void");
    }

    public static void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
        httpURLConnection.disconnect();
    }

    public static String b(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader;
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f19429e));
                StringBuilder sb = new StringBuilder();
                boolean z9 = true;
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (!z9) {
                        sb.append("\n");
                    }
                    sb.append(readLine);
                    z9 = false;
                }
                String sb2 = sb.toString();
                bufferedReader.close();
                if (errorStream != null) {
                    errorStream.close();
                }
                return sb2;
            } catch (Throwable th) {
                if (errorStream != null) {
                    errorStream.close();
                }
                throw th;
            }
            throw th;
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    /* JADX INFO: finally extract failed */
    public final C0252a c(HttpURLConnection httpURLConnection) {
        m2 m2Var = this.f19432c;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            e(httpURLConnection, responseCode);
            if (responseCode == 200) {
                m2Var.getLogger().h(S1.DEBUG, "Envelope sent successfully.", new Object[0]);
                r rVar = r.f19453c;
                a(httpURLConnection);
                return rVar;
            }
            ILogger logger = m2Var.getLogger();
            S1 s12 = S1.ERROR;
            logger.h(s12, "Request failed, API returned %s", Integer.valueOf(responseCode));
            if (m2Var.isDebug()) {
                String b9 = b(httpURLConnection);
                m2Var.getLogger().h(s12, "%s", b9);
            }
            q qVar = new q(responseCode);
            a(httpURLConnection);
            return qVar;
        } catch (IOException e9) {
            m2Var.getLogger().m(S1.ERROR, e9, "Error reading and logging the response stream", new Object[0]);
            a(httpURLConnection);
            return new q(-1);
        } catch (Throwable th) {
            a(httpURLConnection);
            throw th;
        }
    }

    public final C0252a d(C1219j1 j1Var) {
        URLConnection uRLConnection;
        OutputStream outputStream;
        GZIPOutputStream gZIPOutputStream;
        m2 m2Var = this.f19432c;
        m2Var.getSocketTagger().b();
        n nVar = this.f19431b;
        URL url = (URL) nVar.f5930b;
        Proxy proxy = this.f19430a;
        if (proxy == null) {
            uRLConnection = url.openConnection();
        } else {
            uRLConnection = url.openConnection(proxy);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        for (Map.Entry entry : ((HashMap) nVar.f5931c).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.setConnectTimeout(m2Var.getConnectionTimeoutMillis());
        httpURLConnection.setReadTimeout(m2Var.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = m2Var.getSslSocketFactory();
        if ((httpURLConnection instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnection.connect();
        try {
            outputStream = httpURLConnection.getOutputStream();
            gZIPOutputStream = new GZIPOutputStream(outputStream);
            m2Var.getSerializer().b(j1Var, gZIPOutputStream);
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (Throwable th) {
            c(httpURLConnection);
            m2Var.getSocketTagger().a();
            throw th;
        }
        C0252a c9 = c(httpURLConnection);
        m2Var.getSocketTagger().a();
        return c9;
        throw th;
        throw th;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ae A[Catch:{ IllegalArgumentException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b9 A[Catch:{ IllegalArgumentException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00f3 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(java.net.HttpURLConnection r23, int r24) {
        /*
            r22 = this;
            r0 = r23
            r1 = 0
            r2 = 1
            java.lang.String r3 = "Retry-After"
            java.lang.String r3 = r0.getHeaderField(r3)
            java.lang.String r4 = "X-Sentry-Rate-Limits"
            java.lang.String r0 = r0.getHeaderField(r4)
            r4 = r22
            io.sentry.transport.o r5 = r4.f19433d
            java.lang.Object r6 = r5.f19446c
            io.sentry.m2 r6 = (io.sentry.m2) r6
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            java.lang.Object r11 = r5.f19445b
            io.sentry.transport.d r11 = (io.sentry.transport.d) r11
            if (r0 == 0) goto L_0x011c
            java.lang.String r3 = ","
            r12 = -1
            java.lang.String[] r3 = r0.split(r3, r12)
            int r13 = r3.length
            r14 = 0
        L_0x002c:
            if (r14 >= r13) goto L_0x0146
            r0 = r3[r14]
            java.lang.String r15 = " "
            java.lang.String r7 = ""
            java.lang.String r0 = r0.replace(r15, r7)
            java.lang.String r7 = ":"
            java.lang.String[] r0 = r0.split(r7, r12)
            int r7 = r0.length
            if (r7 <= 0) goto L_0x00fd
            r7 = r0[r1]
            if (r7 == 0) goto L_0x004e
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ NumberFormatException -> 0x004d }
            double r7 = r7 * r9
            long r7 = (long) r7
            goto L_0x0051
        L_0x004d:
        L_0x004e:
            r7 = 60000(0xea60, double:2.9644E-319)
        L_0x0051:
            int r15 = r0.length
            if (r15 <= r2) goto L_0x00fd
            r0 = r0[r2]
            java.util.Date r15 = new java.util.Date
            r11.getClass()
            long r16 = java.lang.System.currentTimeMillis()
            long r7 = r16 + r7
            r15.<init>(r7)
            if (r0 == 0) goto L_0x0103
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L_0x0103
            java.lang.String r7 = ";"
            java.lang.String[] r7 = r0.split(r7, r12)
            int r8 = r7.length
            r9 = 0
        L_0x0074:
            if (r9 >= r8) goto L_0x00fd
            r10 = r7[r9]
            io.sentry.m r18 = io.sentry.C1226m.Unknown
            java.nio.charset.Charset r0 = io.sentry.util.j.f19469a     // Catch:{ IllegalArgumentException -> 0x00b5 }
            if (r10 == 0) goto L_0x00ab
            boolean r0 = r10.isEmpty()     // Catch:{ IllegalArgumentException -> 0x00b5 }
            if (r0 == 0) goto L_0x0085
            goto L_0x00ab
        L_0x0085:
            java.util.regex.Pattern r0 = io.sentry.util.j.f19470b     // Catch:{ IllegalArgumentException -> 0x00b5 }
            java.lang.String[] r0 = r0.split(r10, r12)     // Catch:{ IllegalArgumentException -> 0x00b5 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r12.<init>()     // Catch:{ IllegalArgumentException -> 0x00b5 }
            int r1 = r0.length     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r2 = 0
        L_0x0092:
            if (r2 >= r1) goto L_0x00a6
            r21 = r0[r2]     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r24 = r0
            java.lang.String r0 = io.sentry.util.j.a(r21)     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r12.append(r0)     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r20 = 1
            int r2 = r2 + 1
            r0 = r24
            goto L_0x0092
        L_0x00a6:
            java.lang.String r0 = r12.toString()     // Catch:{ IllegalArgumentException -> 0x00b5 }
            goto L_0x00ac
        L_0x00ab:
            r0 = r10
        L_0x00ac:
            if (r0 == 0) goto L_0x00b9
            io.sentry.m r18 = io.sentry.C1226m.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x00b5 }
            r24 = r3
            goto L_0x00cc
        L_0x00b5:
            r0 = move-exception
            r24 = r3
            goto L_0x00d3
        L_0x00b9:
            io.sentry.ILogger r0 = r6.getLogger()     // Catch:{ IllegalArgumentException -> 0x00b5 }
            io.sentry.S1 r1 = io.sentry.S1.ERROR     // Catch:{ IllegalArgumentException -> 0x00b5 }
            java.lang.String r2 = "Couldn't capitalize: %s"
            r24 = r3
            r12 = 1
            java.lang.Object[] r3 = new java.lang.Object[r12]     // Catch:{ IllegalArgumentException -> 0x00d2 }
            r12 = 0
            r3[r12] = r10     // Catch:{ IllegalArgumentException -> 0x00d2 }
            r0.h(r1, r2, r3)     // Catch:{ IllegalArgumentException -> 0x00d2 }
        L_0x00cc:
            r0 = r18
            r12 = 1
            r19 = 0
            goto L_0x00e7
        L_0x00d2:
            r0 = move-exception
        L_0x00d3:
            io.sentry.ILogger r1 = r6.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.INFO
            java.lang.String r3 = "Unknown category: %s"
            r12 = 1
            java.lang.Object[] r4 = new java.lang.Object[r12]
            r19 = 0
            r4[r19] = r10
            r1.m(r2, r0, r3, r4)
            r0 = r18
        L_0x00e7:
            io.sentry.m r1 = io.sentry.C1226m.Unknown
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00f0
            goto L_0x00f3
        L_0x00f0:
            r5.a(r0, r15)
        L_0x00f3:
            int r9 = r9 + r12
            r4 = r22
            r3 = r24
            r1 = 0
            r2 = 1
            r12 = -1
            goto L_0x0074
        L_0x00fd:
            r24 = r3
            r12 = 1
            r19 = 0
            goto L_0x010d
        L_0x0103:
            r24 = r3
            r12 = 1
            r19 = 0
            io.sentry.m r0 = io.sentry.C1226m.All
            r5.a(r0, r15)
        L_0x010d:
            int r14 = r14 + r12
            r4 = r22
            r3 = r24
            r1 = 0
            r2 = 1
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r12 = -1
            goto L_0x002c
        L_0x011c:
            r0 = 429(0x1ad, float:6.01E-43)
            r1 = r24
            if (r1 != r0) goto L_0x0146
            if (r3 == 0) goto L_0x0131
            double r0 = java.lang.Double.parseDouble(r3)     // Catch:{ NumberFormatException -> 0x0131 }
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r2
            long r7 = (long) r0
            goto L_0x0134
        L_0x0131:
            r7 = 60000(0xea60, double:2.9644E-319)
        L_0x0134:
            java.util.Date r0 = new java.util.Date
            r11.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 + r7
            r0.<init>(r1)
            io.sentry.m r1 = io.sentry.C1226m.All
            r5.a(r1, r0)
        L_0x0146:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.transport.e.e(java.net.HttpURLConnection, int):void");
    }
}
