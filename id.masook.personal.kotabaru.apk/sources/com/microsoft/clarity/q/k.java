package com.microsoft.clarity.q;

import com.microsoft.clarity.models.LogLevel;
import d8.l;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

public final class k {
    public static HttpURLConnection a(String str, String str2, Map map) {
        kotlin.jvm.internal.k.f(str, "url");
        kotlin.jvm.internal.k.f(str2, "requestMethod");
        kotlin.jvm.internal.k.f(map, "requestProperties");
        URLConnection openConnection = new URL(str).openConnection();
        kotlin.jvm.internal.k.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestMethod(str2);
        String str3 = "3.4.1";
        int K9 = l.K(str3, '-', 0, 6);
        if (K9 != -1) {
            str3 = str3.substring(0, K9);
            kotlin.jvm.internal.k.e(str3, "substring(...)");
        }
        httpURLConnection.setRequestProperty("SDK-Version", str3);
        httpURLConnection.setRequestProperty("SDK-Framework", "android");
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        LogLevel logLevel = l.f15423a;
        l.b("Creating connection: " + httpURLConnection.getRequestMethod() + ' ' + httpURLConnection.getURL() + '.');
        return httpURLConnection;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0080, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0081, code lost:
        w.C1807a.d(r6, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(java.net.HttpURLConnection r6) {
        /*
            java.lang.String r0 = "urlConnection"
            kotlin.jvm.internal.k.f(r6, r0)
            int r0 = r6.getResponseCode()
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r0) goto L_0x0013
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 >= r1) goto L_0x0013
            r0 = 1
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Request response code ("
            r1.<init>(r2)
            java.net.URL r2 = r6.getURL()
            r1.append(r2)
            java.lang.String r2 = "): "
            r1.append(r2)
            int r2 = r6.getResponseCode()
            r1.append(r2)
            r2 = 46
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            if (r0 != 0) goto L_0x008e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r1 = 32
            r2.append(r1)
            java.io.InputStream r6 = r6.getErrorStream()
            if (r6 == 0) goto L_0x0085
            java.nio.charset.Charset r1 = d8.C0857a.f15772a
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            r3.<init>(r6, r1)
            java.io.BufferedReader r6 = new java.io.BufferedReader
            r1 = 8192(0x2000, float:1.14794E-41)
            r6.<init>(r3, r1)
            java.lang.String r1 = androidx.datastore.preferences.protobuf.i0.s(r6)     // Catch:{ all -> 0x007e }
            java.lang.String r3 = "\"detail\":\""
            java.lang.String r1 = d8.l.a0(r1, r3)     // Catch:{ all -> 0x007e }
            java.lang.String r3 = "\""
            r4 = 6
            r5 = 0
            int r3 = d8.l.L(r1, r3, r5, r5, r4)     // Catch:{ all -> 0x007e }
            r4 = -1
            if (r3 != r4) goto L_0x0070
            goto L_0x0079
        L_0x0070:
            java.lang.String r1 = r1.substring(r5, r3)     // Catch:{ all -> 0x007e }
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.k.e(r1, r3)     // Catch:{ all -> 0x007e }
        L_0x0079:
            r3 = 0
            w.C1807a.d(r6, r3)
            goto L_0x0087
        L_0x007e:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0080 }
        L_0x0080:
            r1 = move-exception
            w.C1807a.d(r6, r0)
            throw r1
        L_0x0085:
            java.lang.String r1 = ""
        L_0x0087:
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L_0x008e:
            com.microsoft.clarity.q.l.b(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.q.k.b(java.net.HttpURLConnection):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0037, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        w.C1807a.d(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long a(java.net.HttpURLConnection r2, boolean r3, V7.l r4) {
        /*
            java.lang.String r0 = "urlConnection"
            kotlin.jvm.internal.k.f(r2, r0)
            java.lang.String r0 = "writer"
            kotlin.jvm.internal.k.f(r4, r0)
            r0 = 1
            r2.setDoOutput(r0)
            com.microsoft.clarity.q.b r0 = new com.microsoft.clarity.q.b
            java.io.OutputStream r2 = r2.getOutputStream()
            java.lang.String r1 = "urlConnection.outputStream"
            kotlin.jvm.internal.k.e(r2, r1)
            r0.<init>(r2)
            if (r3 == 0) goto L_0x0024
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream
            r2.<init>(r0)
            goto L_0x0025
        L_0x0024:
            r2 = r0
        L_0x0025:
            r4.invoke(r2)     // Catch:{ all -> 0x0035 }
            r2.flush()     // Catch:{ all -> 0x0035 }
            r0.close()     // Catch:{ all -> 0x0035 }
            r3 = 0
            w.C1807a.d(r2, r3)
            long r2 = r0.f15409b
            return r2
        L_0x0035:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r4 = move-exception
            w.C1807a.d(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.q.k.a(java.net.HttpURLConnection, boolean, V7.l):long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        w.C1807a.d(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.net.HttpURLConnection r3) {
        /*
            java.lang.String r0 = "urlConnection"
            kotlin.jvm.internal.k.f(r3, r0)
            boolean r0 = b(r3)
            if (r0 == 0) goto L_0x0032
            java.io.InputStream r3 = r3.getInputStream()
            java.lang.String r0 = "urlConnection.inputStream"
            kotlin.jvm.internal.k.e(r3, r0)
            java.nio.charset.Charset r0 = d8.C0857a.f15772a
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r3, r0)
            java.io.BufferedReader r3 = new java.io.BufferedReader
            r0 = 8192(0x2000, float:1.14794E-41)
            r3.<init>(r1, r0)
            java.lang.String r0 = androidx.datastore.preferences.protobuf.i0.s(r3)     // Catch:{ all -> 0x002b }
            r1 = 0
            w.C1807a.d(r3, r1)
            return r0
        L_0x002b:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002d }
        L_0x002d:
            r1 = move-exception
            w.C1807a.d(r3, r0)
            throw r1
        L_0x0032:
            com.microsoft.clarity.c.b r0 = new com.microsoft.clarity.c.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsuccessful request: "
            r1.<init>(r2)
            java.lang.String r3 = r3.getResponseMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.q.k.a(java.net.HttpURLConnection):java.lang.String");
    }
}
