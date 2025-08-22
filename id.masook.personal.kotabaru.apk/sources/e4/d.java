package E4;

import B4.b;
import C4.f;
import I2.D;
import android.content.Context;
import android.util.JsonReader;
import com.facebook.stetho.common.Utf8Charset;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f1015d = Pattern.compile("[0-9]+s");

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f1016e = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final Context f1017a;

    /* renamed from: b  reason: collision with root package name */
    public final b f1018b;

    /* renamed from: c  reason: collision with root package name */
    public final e f1019c = new e();

    public d(Context context, b bVar) {
        this.f1017a = context;
        this.f1018b = bVar;
    }

    public static URL a(String str) {
        try {
            return new URL("https://firebaseinstallations.googleapis.com/v1/" + str);
        } catch (MalformedURLException e9) {
            throw new f(e9.getMessage());
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0048 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.net.HttpURLConnection r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.io.InputStream r7 = r5.getErrorStream()
            r8 = 0
            if (r7 != 0) goto L_0x0008
            goto L_0x0052
        L_0x0008:
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = f1016e
            r1.<init>(r7, r2)
            r0.<init>(r1)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r7.<init>()     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
        L_0x0019:
            java.lang.String r1 = r0.readLine()     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            if (r1 == 0) goto L_0x002a
            r7.append(r1)     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r1 = 10
            r7.append(r1)     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            goto L_0x0019
        L_0x0028:
            r5 = move-exception
            goto L_0x004e
        L_0x002a:
            java.lang.String r1 = "Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]"
            int r2 = r5.getResponseCode()     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            java.lang.String r5 = r5.getResponseMessage()     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r4 = 0
            r3[r4] = r2     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r2 = 1
            r3[r2] = r5     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            r5 = 2
            r3[r5] = r7     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
            java.lang.String r8 = java.lang.String.format(r1, r3)     // Catch:{ IOException -> 0x0048, all -> 0x0028 }
        L_0x0048:
            r0.close()     // Catch:{ IOException -> 0x004c }
            goto L_0x0052
        L_0x004c:
            goto L_0x0052
        L_0x004e:
            r0.close()     // Catch:{ IOException -> 0x0051 }
        L_0x0051:
            throw r5
        L_0x0052:
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 != 0) goto L_0x0069
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 == 0) goto L_0x005f
            goto L_0x0069
        L_0x005f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = ", "
            r5.<init>(r7)
            r5.append(r6)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.d.b(java.net.HttpURLConnection, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static long d(String str) {
        D.a("Invalid Expiration Timestamp.", f1015d.matcher(str).matches());
        if (str == null || str.length() == 0) {
            return 0;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    public static a e(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f1016e));
        b a3 = c.a();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        c cVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("name")) {
                str = jsonReader.nextString();
            } else if (nextName.equals("fid")) {
                str2 = jsonReader.nextString();
            } else if (nextName.equals("refreshToken")) {
                str3 = jsonReader.nextString();
            } else if (nextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if (nextName2.equals("token")) {
                        a3.f1010c = jsonReader.nextString();
                    } else if (nextName2.equals("expiresIn")) {
                        a3.f1011d = Long.valueOf(d(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                c a7 = a3.a();
                jsonReader.endObject();
                cVar = a7;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return new a(str, str2, str3, cVar, 1);
    }

    public static c f(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f1016e));
        b a3 = c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("token")) {
                a3.f1010c = jsonReader.nextString();
            } else if (nextName.equals("expiresIn")) {
                a3.f1011d = Long.valueOf(d(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        a3.f1009b = 1;
        return a3.a();
    }

    public static void g(HttpURLConnection httpURLConnection, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            i(httpURLConnection, jSONObject.toString().getBytes(Utf8Charset.NAME));
        } catch (JSONException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static void h(HttpURLConnection httpURLConnection) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            i(httpURLConnection, jSONObject2.toString().getBytes(Utf8Charset.NAME));
        } catch (JSONException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static void i(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            try {
                gZIPOutputStream.write(bArr);
            } finally {
                try {
                    gZIPOutputStream.close();
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
        } else {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0094 A[Catch:{ NameNotFoundException -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0098 A[Catch:{ NameNotFoundException -> 0x00c0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.net.HttpURLConnection c(java.net.URL r9, java.lang.String r10) {
        /*
            r8 = this;
            java.net.URLConnection r9 = r9.openConnection()     // Catch:{ IOException -> 0x00ce }
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch:{ IOException -> 0x00ce }
            r0 = 10000(0x2710, float:1.4013E-41)
            r9.setConnectTimeout(r0)
            r1 = 0
            r9.setUseCaches(r1)
            r9.setReadTimeout(r0)
            java.lang.String r0 = "Content-Type"
            java.lang.String r2 = "application/json"
            r9.addRequestProperty(r0, r2)
            java.lang.String r0 = "Accept"
            r9.addRequestProperty(r0, r2)
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r2 = "gzip"
            r9.addRequestProperty(r0, r2)
            java.lang.String r0 = "Cache-Control"
            java.lang.String r2 = "no-cache"
            r9.addRequestProperty(r0, r2)
            android.content.Context r0 = r8.f1017a
            java.lang.String r2 = r0.getPackageName()
            java.lang.String r3 = "X-Android-Package"
            r9.addRequestProperty(r3, r2)
            B4.b r2 = r8.f1018b
            java.lang.Object r2 = r2.get()
            z4.e r2 = (z4.e) r2
            if (r2 == 0) goto L_0x005a
            java.lang.String r3 = "x-firebase-client"
            z4.c r2 = (z4.c) r2     // Catch:{ ExecutionException -> 0x005a, InterruptedException -> 0x0053 }
            f3.p r2 = r2.b()     // Catch:{ ExecutionException -> 0x005a, InterruptedException -> 0x0053 }
            java.lang.Object r2 = a.C0252a.e(r2)     // Catch:{ ExecutionException -> 0x005a, InterruptedException -> 0x0053 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ ExecutionException -> 0x005a, InterruptedException -> 0x0053 }
            r9.addRequestProperty(r3, r2)     // Catch:{ ExecutionException -> 0x005a, InterruptedException -> 0x0053 }
            goto L_0x005a
        L_0x0053:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.interrupt()
        L_0x005a:
            r2 = 0
            java.lang.String r3 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x00c0 }
            L1.d r4 = O2.b.a(r0)     // Catch:{ NameNotFoundException -> 0x00c0 }
            r5 = 64
            android.content.pm.PackageInfo r3 = r4.b(r5, r3)     // Catch:{ NameNotFoundException -> 0x00c0 }
            android.content.pm.Signature[] r4 = r3.signatures     // Catch:{ NameNotFoundException -> 0x00c0 }
            if (r4 == 0) goto L_0x0091
            int r4 = r4.length     // Catch:{ NameNotFoundException -> 0x00c0 }
            r5 = 1
            if (r4 != r5) goto L_0x0091
            java.lang.String r4 = "SHA1"
            r5 = 0
        L_0x0074:
            r6 = 2
            if (r5 >= r6) goto L_0x0080
            java.security.MessageDigest r6 = java.security.MessageDigest.getInstance(r4)     // Catch:{ NoSuchAlgorithmException -> 0x007d }
            if (r6 != 0) goto L_0x0081
        L_0x007d:
            int r5 = r5 + 1
            goto L_0x0074
        L_0x0080:
            r6 = r2
        L_0x0081:
            if (r6 != 0) goto L_0x0084
            goto L_0x0091
        L_0x0084:
            android.content.pm.Signature[] r3 = r3.signatures     // Catch:{ NameNotFoundException -> 0x00c0 }
            r3 = r3[r1]     // Catch:{ NameNotFoundException -> 0x00c0 }
            byte[] r3 = r3.toByteArray()     // Catch:{ NameNotFoundException -> 0x00c0 }
            byte[] r3 = r6.digest(r3)     // Catch:{ NameNotFoundException -> 0x00c0 }
            goto L_0x0092
        L_0x0091:
            r3 = r2
        L_0x0092:
            if (r3 != 0) goto L_0x0098
            r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x00c0 }
            goto L_0x00c3
        L_0x0098:
            int r4 = r3.length     // Catch:{ NameNotFoundException -> 0x00c0 }
            int r5 = r4 + r4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ NameNotFoundException -> 0x00c0 }
            r6.<init>(r5)     // Catch:{ NameNotFoundException -> 0x00c0 }
        L_0x00a0:
            if (r1 >= r4) goto L_0x00bb
            char[] r5 = M2.b.f3913a     // Catch:{ NameNotFoundException -> 0x00c0 }
            byte r7 = r3[r1]     // Catch:{ NameNotFoundException -> 0x00c0 }
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >>> 4
            char r7 = r5[r7]     // Catch:{ NameNotFoundException -> 0x00c0 }
            r6.append(r7)     // Catch:{ NameNotFoundException -> 0x00c0 }
            byte r7 = r3[r1]     // Catch:{ NameNotFoundException -> 0x00c0 }
            r7 = r7 & 15
            char r5 = r5[r7]     // Catch:{ NameNotFoundException -> 0x00c0 }
            r6.append(r5)     // Catch:{ NameNotFoundException -> 0x00c0 }
            int r1 = r1 + 1
            goto L_0x00a0
        L_0x00bb:
            java.lang.String r2 = r6.toString()     // Catch:{ NameNotFoundException -> 0x00c0 }
            goto L_0x00c3
        L_0x00c0:
            r0.getPackageName()
        L_0x00c3:
            java.lang.String r0 = "X-Android-Cert"
            r9.addRequestProperty(r0, r2)
            java.lang.String r0 = "x-goog-api-key"
            r9.addRequestProperty(r0, r10)
            return r9
        L_0x00ce:
            C4.f r9 = new C4.f
            java.lang.String r10 = "Firebase Installations Service is unavailable. Please try again later."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.d.c(java.net.URL, java.lang.String):java.net.HttpURLConnection");
    }
}
