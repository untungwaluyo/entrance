package com.microsoft.clarity.g;

import I7.l;
import I7.o;
import I7.q;
import S6.e;
import V7.p;
import a8.C0271a;
import android.content.Context;
import android.net.Uri;
import c8.c;
import c8.d;
import c8.f;
import com.microsoft.clarity.ClarityConfig;
import d8.C0857a;
import d8.h;
import d8.k;
import d8.s;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.i;
import v7.C1806a;
import w.C1807a;

public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14877a;

    /* renamed from: b  reason: collision with root package name */
    public final ClarityConfig f14878b;

    /* renamed from: c  reason: collision with root package name */
    public final i f14879c;

    /* renamed from: d  reason: collision with root package name */
    public final k f14880d = new k("\\[ClarityStyleContent]|\\[/ClarityStyleContent]|\\[ClarityLocalURL]|\\[/ClarityLocalURL]");

    /* renamed from: e  reason: collision with root package name */
    public final k f14881e = new k("\\[ClarityLocalURL](.*?)\\[/ClarityLocalURL]");

    /* renamed from: f  reason: collision with root package name */
    public final k f14882f = new k("\\[ClarityStyleContent](.*?)\\[/ClarityStyleContent]");

    /* renamed from: g  reason: collision with root package name */
    public final k f14883g = new k("url\\((?:'|\\\\\"|\")?(.*?)(?:'|\\\\\"|\")?\\)");

    /* renamed from: h  reason: collision with root package name */
    public final k f14884h = new k("@import\\s(?:'|\\\\\"|\")(.*?)(?:'|\\\\\"|\");");

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashMap f14885i = new LinkedHashMap();

    public m0(Context context, ClarityConfig clarityConfig, p pVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(clarityConfig, "config");
        kotlin.jvm.internal.k.f(pVar, "webAssetCallback");
        this.f14877a = context;
        this.f14878b = clarityConfig;
        this.f14879c = (i) pVar;
    }

    public final ArrayList a(String str, String str2, boolean z9, int i6, int i9) {
        Object obj;
        String str3 = str;
        d dVar = new d(new l(new f[]{k.b(this.f14883g, str), k.b(this.f14884h, str)}, 0), new e(14), new e(12));
        ArrayList arrayList = new ArrayList();
        c cVar = new c(dVar);
        while (cVar.hasNext()) {
            h hVar = (h) cVar.next();
            String str4 = (String) ((d8.f) hVar.a()).get(1);
            if (d8.l.L(str4, "://", 0, false, 6) > 0 || d8.l.L(str4, "//", 0, false, 6) == 0 || s.A(str4, "data:", false)) {
                try {
                    obj = new l0(this, str4).invoke();
                } catch (Exception unused) {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (!(bool != null ? bool.booleanValue() : false)) {
                }
            }
            String path = Uri.parse(str4).getPath();
            if (path != null) {
                d8.e b9 = hVar.f15797c.b(1);
                kotlin.jvm.internal.k.c(b9);
                int i10 = b9.f15792b.f6748a + i6;
                g0 a3 = a(path, str2, z9, i10, (path.length() + i10) - 1, i9 + 1);
                if (a3 != null) {
                    arrayList.add(a3);
                }
            }
        }
        return arrayList;
    }

    public final boolean b(String str) {
        Long l5;
        i0 i0Var = (i0) this.f14885i.get(str);
        if (kotlin.jvm.internal.k.a(i0Var != null ? Boolean.valueOf(i0Var.f14854b) : null, Boolean.TRUE)) {
            return false;
        }
        i0 i0Var2 = (i0) this.f14885i.get(str);
        if (new File(str).lastModified() > ((i0Var2 == null || (l5 = i0Var2.f14857e) == null) ? 0 : l5.longValue())) {
            return true;
        }
        return false;
    }

    public final String c(String str) {
        String uri = Uri.parse("https://clarity.microsoft.com/").buildUpon().appendPath("app").appendPath("webasset").appendPath("v1").appendPath(this.f14878b.getProjectId()).appendPath("*clarity-playback-token-placeholder*").appendPath("all").appendEncodedPath(str).build().toString();
        kotlin.jvm.internal.k.e(uri, "parse(BuildConfig.WEB_AS…)\n            .toString()");
        return uri;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if (d8.s.A(r0, "/android_asset", false) == false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.net.URL r4) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getProtocol()
            java.lang.String r1 = "file"
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            r1 = 0
            if (r0 == 0) goto L_0x001e
            java.lang.String r0 = r4.getPath()
            java.lang.String r2 = "url.path"
            kotlin.jvm.internal.k.e(r0, r2)
            java.lang.String r2 = "/android_asset"
            boolean r0 = d8.s.A(r0, r2, r1)
            if (r0 != 0) goto L_0x0046
        L_0x001e:
            java.lang.String r0 = r4.getHost()
            java.lang.String r2 = "appassets.androidplatform.net"
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 != 0) goto L_0x0046
            com.microsoft.clarity.ClarityConfig r0 = r3.f14878b
            boolean r0 = r0.isIonic$sdk_prodRelease()
            if (r0 != 0) goto L_0x003a
            com.microsoft.clarity.ClarityConfig r0 = r3.f14878b
            boolean r0 = r0.isCordova$sdk_prodRelease()
            if (r0 == 0) goto L_0x0047
        L_0x003a:
            java.lang.String r4 = r4.getHost()
            java.lang.String r0 = "localhost"
            boolean r4 = kotlin.jvm.internal.k.a(r4, r0)
            if (r4 == 0) goto L_0x0047
        L_0x0046:
            r1 = 1
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.m0.b(java.net.URL):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.String r3) {
        /*
            r2 = this;
            java.util.LinkedHashMap r0 = r2.f14885i
            java.lang.Object r3 = r0.get(r3)
            com.microsoft.clarity.g.i0 r3 = (com.microsoft.clarity.g.i0) r3
            if (r3 == 0) goto L_0x000e
            java.util.List r3 = r3.f14858f
            if (r3 != 0) goto L_0x0010
        L_0x000e:
            I7.s r3 = I7.s.f2836a
        L_0x0010:
            java.util.Iterator r3 = r3.iterator()
        L_0x0014:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x002e
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = r2.b((java.lang.String) r0)
            if (r1 != 0) goto L_0x002c
            boolean r0 = r2.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x0014
        L_0x002c:
            r3 = 1
            return r3
        L_0x002e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.m0.a(java.lang.String):boolean");
    }

    public final String a(URL url, boolean z9) {
        String path = url.getPath();
        if (kotlin.jvm.internal.k.a(url.getProtocol(), "file")) {
            kotlin.jvm.internal.k.e(path, "path");
            path = d8.l.T(path, "/android_asset");
        } else if (kotlin.jvm.internal.k.a(url.getHost(), "appassets.androidplatform.net")) {
            kotlin.jvm.internal.k.e(path, "path");
            path = d8.l.T(path, "assets");
        } else if (this.f14878b.isIonic$sdk_prodRelease() && kotlin.jvm.internal.k.a(url.getHost(), "localhost") && z9) {
            path = "/";
        }
        kotlin.jvm.internal.k.e(path, "path");
        return path;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: type inference failed for: r12v4, types: [V7.p, kotlin.jvm.internal.i] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.g.g0 a(java.lang.String r10, java.lang.String r11, boolean r12, int r13, int r14, int r15) {
        /*
            r9 = this;
            r0 = 6
            r1 = 0
            if (r15 <= r0) goto L_0x0005
            return r1
        L_0x0005:
            com.microsoft.clarity.g.l0 r0 = new com.microsoft.clarity.g.l0     // Catch:{ Exception -> 0x001a }
            r0.<init>(r9, r10)     // Catch:{ Exception -> 0x001a }
            java.lang.Object r0 = r0.invoke()     // Catch:{ Exception -> 0x000f }
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x001a }
            r2 = 0
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x001a }
            goto L_0x001e
        L_0x001a:
            r11 = move-exception
            goto L_0x00ba
        L_0x001d:
            r0 = 0
        L_0x001e:
            if (r0 == 0) goto L_0x0029
            java.net.URL r12 = new java.net.URL     // Catch:{ Exception -> 0x001a }
            r12.<init>(r10)     // Catch:{ Exception -> 0x001a }
            boolean r12 = r9.b((java.net.URL) r12)     // Catch:{ Exception -> 0x001a }
        L_0x0029:
            java.lang.String r11 = r9.a((java.lang.String) r11, (java.lang.String) r10, (boolean) r0)     // Catch:{ Exception -> 0x001a }
            java.util.LinkedHashMap r0 = r9.f14885i     // Catch:{ Exception -> 0x001a }
            boolean r0 = r0.containsKey(r11)     // Catch:{ Exception -> 0x001a }
            if (r0 == 0) goto L_0x0055
            boolean r0 = r9.b((java.lang.String) r11)     // Catch:{ Exception -> 0x001a }
            if (r0 != 0) goto L_0x0055
            boolean r0 = r9.a((java.lang.String) r11)     // Catch:{ Exception -> 0x001a }
            if (r0 == 0) goto L_0x0042
            goto L_0x0055
        L_0x0042:
            com.microsoft.clarity.g.g0 r12 = new com.microsoft.clarity.g.g0     // Catch:{ Exception -> 0x001a }
            java.util.LinkedHashMap r15 = r9.f14885i     // Catch:{ Exception -> 0x001a }
            java.lang.Object r15 = r15.get(r11)     // Catch:{ Exception -> 0x001a }
            kotlin.jvm.internal.k.c(r15)     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.i0 r15 = (com.microsoft.clarity.g.i0) r15     // Catch:{ Exception -> 0x001a }
            java.lang.String r15 = r15.f14856d     // Catch:{ Exception -> 0x001a }
            r12.<init>(r13, r14, r11, r15)     // Catch:{ Exception -> 0x001a }
            return r12
        L_0x0055:
            if (r12 == 0) goto L_0x0064
            android.content.Context r0 = r9.f14877a     // Catch:{ Exception -> 0x001a }
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch:{ Exception -> 0x001a }
            java.io.InputStream r0 = r0.open(r11)     // Catch:{ Exception -> 0x001a }
            r4 = r0
            r0 = r1
            goto L_0x006f
        L_0x0064:
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x001a }
            r0.<init>(r11)     // Catch:{ Exception -> 0x001a }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x001a }
            r3.<init>(r0)     // Catch:{ Exception -> 0x001a }
            r4 = r3
        L_0x006f:
            java.lang.String r3 = "if (isContextAsset) {\n  …e.inputStream()\n        }"
            kotlin.jvm.internal.k.e(r4, r3)     // Catch:{ Exception -> 0x001a }
            if (r0 == 0) goto L_0x0080
            long r5 = r0.lastModified()     // Catch:{ Exception -> 0x001a }
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch:{ Exception -> 0x001a }
            r6 = r0
            goto L_0x0081
        L_0x0080:
            r6 = r1
        L_0x0081:
            I7.s r8 = I7.s.f2836a     // Catch:{ Exception -> 0x001a }
            r3 = r9
            r5 = r11
            r7 = r12
            com.microsoft.clarity.g.h0 r0 = r3.a((java.io.InputStream) r4, (java.lang.String) r5, (java.lang.Long) r6, (boolean) r7, (java.util.List) r8)     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.i0 r3 = r0.f14849a     // Catch:{ Exception -> 0x001a }
            java.lang.String r3 = r3.f14853a     // Catch:{ Exception -> 0x001a }
            java.lang.String r4 = ".css"
            boolean r2 = d8.s.v(r3, r4, r2)     // Catch:{ Exception -> 0x001a }
            if (r2 == 0) goto L_0x009c
            int r15 = r15 + 1
            com.microsoft.clarity.g.h0 r0 = r9.a((com.microsoft.clarity.g.h0) r0, (boolean) r12, (int) r15)     // Catch:{ Exception -> 0x001a }
        L_0x009c:
            java.util.LinkedHashMap r12 = r9.f14885i     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.i0 r15 = r0.f14849a     // Catch:{ Exception -> 0x001a }
            java.lang.String r2 = r15.f14853a     // Catch:{ Exception -> 0x001a }
            r12.put(r2, r15)     // Catch:{ Exception -> 0x001a }
            kotlin.jvm.internal.i r12 = r9.f14879c     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.i0 r15 = r0.f14849a     // Catch:{ Exception -> 0x001a }
            java.lang.String r15 = r15.f14855c     // Catch:{ Exception -> 0x001a }
            byte[] r2 = r0.f14850b     // Catch:{ Exception -> 0x001a }
            r12.invoke(r15, r2)     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.g0 r12 = new com.microsoft.clarity.g.g0     // Catch:{ Exception -> 0x001a }
            com.microsoft.clarity.g.i0 r15 = r0.f14849a     // Catch:{ Exception -> 0x001a }
            java.lang.String r15 = r15.f14856d     // Catch:{ Exception -> 0x001a }
            r12.<init>(r13, r14, r11, r15)     // Catch:{ Exception -> 0x001a }
            return r12
        L_0x00ba:
            java.lang.String r12 = "Failed to process local URL "
            java.lang.String r13 = ", "
            java.lang.StringBuilder r10 = android.support.v4.media.session.h.s(r12, r10, r13)
            java.lang.String r11 = r11.getMessage()
            r10.append(r11)
            r11 = 33
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.microsoft.clarity.q.l.c(r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.m0.a(java.lang.String, java.lang.String, boolean, int, int, int):com.microsoft.clarity.g.g0");
    }

    public final boolean a(URL url) {
        return kotlin.jvm.internal.k.a(url.getProtocol(), "file") || kotlin.jvm.internal.k.a(url.getHost(), "appassets.androidplatform.net") || ((this.f14878b.isIonic$sdk_prodRelease() || this.f14878b.isCordova$sdk_prodRelease()) && kotlin.jvm.internal.k.a(url.getHost(), "localhost"));
    }

    public final String a(String str, String str2, boolean z9) {
        int i6;
        String str3;
        File file;
        int K9;
        if (!z9) {
            File file2 = new File(str);
            String f02 = d8.l.f0(str2, '/');
            kotlin.jvm.internal.k.f(f02, "relative");
            File file3 = new File(f02);
            String path = file3.getPath();
            kotlin.jvm.internal.k.e(path, "getPath(...)");
            char c9 = File.separatorChar;
            int K10 = d8.l.K(path, c9, 0, 4);
            if (K10 == 0) {
                if (path.length() <= 1 || path.charAt(1) != c9 || (K9 = d8.l.K(path, c9, 2, 4)) < 0) {
                    i6 = 1;
                } else {
                    int K11 = d8.l.K(path, c9, K9 + 1, 4);
                    i6 = K11 >= 0 ? K11 + 1 : path.length();
                }
            } else if (K10 <= 0 || path.charAt(K10 - 1) != ':') {
                i6 = (K10 != -1 || !d8.l.G(path, ':')) ? 0 : path.length();
            } else {
                i6 = K10 + 1;
            }
            if (!(i6 > 0)) {
                String file4 = file2.toString();
                kotlin.jvm.internal.k.e(file4, "toString(...)");
                if ((file4.length() == 0) || d8.l.G(file4, c9)) {
                    file = new File(file4 + file3);
                } else {
                    file = new File(file4 + c9 + file3);
                }
                file3 = file;
            }
            String canonicalPath = file3.getCanonicalPath();
            kotlin.jvm.internal.k.e(canonicalPath, "File(pageFolderPath)\n   …           .canonicalPath");
            String f03 = d8.l.f0(canonicalPath, '/');
            if (this.f14878b.isCordova$sdk_prodRelease()) {
                str3 = "www";
            } else {
                str3 = this.f14878b.isIonic$sdk_prodRelease() ? "public" : null;
            }
            if (str3 == null || s.A(f03, str3, false)) {
                return f03;
            }
            return str3 + '/' + f03;
        }
        return d8.l.f0(a(new URL(str2), false), '/');
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [a8.c, a8.a] */
    public final h0 a(InputStream inputStream, String str, Long l5, boolean z9, List list) {
        Throwable th;
        InputStream inputStream2 = inputStream;
        String str2 = str;
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            byte[] k2 = C1806a.k(new DigestInputStream(inputStream, instance));
            MessageDigest messageDigest = com.microsoft.clarity.q.c.f15410a;
            byte[] digest = instance.digest();
            kotlin.jvm.internal.k.e(digest, "md5.digest()");
            String a3 = com.microsoft.clarity.q.c.a(digest, true);
            kotlin.jvm.internal.k.f(str2, "path");
            int P9 = d8.l.P(6, str2, "/") + 1;
            int P10 = d8.l.P(6, str2, ".") - 1;
            if (P10 < P9) {
                P10 = str.length() - 1;
            }
            String obj = d8.l.U(str2, new C0271a(P9, P10, 1), a3).toString();
            try {
                h0 h0Var = new h0(new i0(str, z9, a3, obj, c(obj), l5, list), k2);
                C1807a.d(inputStream, (Throwable) null);
                return h0Var;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                try {
                    throw th;
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    C1807a.d(inputStream, th);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            throw th;
        }
    }

    public final h0 a(h0 h0Var, boolean z9, int i6) {
        byte[] bArr = h0Var.f14850b;
        Charset charset = C0857a.f15772a;
        String str = new String(bArr, charset);
        ArrayList a3 = a(str, d8.l.c0(h0Var.f14849a.f14853a), z9, 0, i6);
        if (a3.isEmpty()) {
            return h0Var;
        }
        StringBuilder sb = new StringBuilder(str);
        if (a3.size() > 1) {
            q.O(a3, new j0());
        }
        Iterator it = a3.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            sb.replace(g0Var.f14836a, g0Var.f14837b + 1, g0Var.f14839d);
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "newDataBuilder.toString()");
        byte[] bytes = sb2.getBytes(charset);
        kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        i0 i0Var = h0Var.f14849a;
        String str2 = i0Var.f14853a;
        Long l5 = i0Var.f14857e;
        boolean z10 = i0Var.f14854b;
        ArrayList arrayList = new ArrayList(o.L(a3));
        Iterator it2 = a3.iterator();
        while (it2.hasNext()) {
            arrayList.add(((g0) it2.next()).f14838c);
        }
        return a((InputStream) byteArrayInputStream, str2, l5, z10, (List) arrayList);
    }
}
