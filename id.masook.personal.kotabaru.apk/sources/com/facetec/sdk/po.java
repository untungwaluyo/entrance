package com.facetec.sdk;

import android.support.v4.media.session.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

public final class po implements ob {

    /* renamed from: b  reason: collision with root package name */
    public static int f12523b;

    /* renamed from: c  reason: collision with root package name */
    public static int f12524c;

    /* renamed from: a  reason: collision with root package name */
    public Object f12525a;

    /* renamed from: d  reason: collision with root package name */
    public volatile pi f12526d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f12527e;

    /* renamed from: g  reason: collision with root package name */
    private final of f12528g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f12529h;

    public po(of ofVar, boolean z9) {
        this.f12528g = ofVar;
        this.f12529h = z9;
    }

    private nm d(oc ocVar) {
        nq nqVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        if (ocVar.b()) {
            sSLSocketFactory = this.f12528g.h();
            hostnameVerifier = this.f12528g.f();
            nqVar = this.f12528g.g();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            nqVar = null;
        }
        return new nm(ocVar.i(), ocVar.h(), this.f12528g.e(), this.f12528g.a(), sSLSocketFactory, hostnameVerifier, nqVar, this.f12528g.j(), this.f12528g.c(), this.f12528g.n(), this.f12528g.m(), this.f12528g.d());
    }

    private static boolean e(IOException iOException, on onVar) {
        if ((onVar.b() instanceof pr) || (iOException instanceof FileNotFoundException)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0119, code lost:
        if (r7.equals("HEAD") == false) goto L_0x0101;
     */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x01ae A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0137 A[Catch:{ IOException -> 0x00b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x013c A[Catch:{ IOException -> 0x00b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0169 A[Catch:{ IOException -> 0x00b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x019d A[Catch:{ IOException -> 0x00b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facetec.sdk.oo b(com.facetec.sdk.ob.b r19) {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r2 = "PROPFIND"
            com.facetec.sdk.on r0 = r19.c()
            r3 = r19
            com.facetec.sdk.pj r3 = (com.facetec.sdk.pj) r3
            com.facetec.sdk.no r10 = r3.i()
            com.facetec.sdk.nz r11 = r3.g()
            com.facetec.sdk.pi r12 = new com.facetec.sdk.pi
            com.facetec.sdk.of r4 = r1.f12528g
            com.facetec.sdk.nr r5 = r4.i()
            com.facetec.sdk.oc r4 = r0.e()
            com.facetec.sdk.nm r6 = r1.d(r4)
            java.lang.Object r9 = r1.f12525a
            r4 = r12
            r7 = r10
            r8 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r1.f12526d = r12
            r13 = 0
            r14 = 0
            r4 = r0
            r5 = r14
            r6 = 0
        L_0x0033:
            boolean r0 = r1.f12527e
            if (r0 != 0) goto L_0x0272
            com.facetec.sdk.oo r0 = r3.e(r4, r12, r14, r14)     // Catch:{ pb -> 0x025c, IOException -> 0x024c }
            if (r5 == 0) goto L_0x0060
            com.facetec.sdk.oo$e r0 = r0.j()
            com.facetec.sdk.oo$e r4 = r5.j()
            com.facetec.sdk.oo$e r4 = r4.a((com.facetec.sdk.ok) r14)
            com.facetec.sdk.oo r4 = r4.c()
            com.facetec.sdk.ok r5 = r4.f12314i
            if (r5 != 0) goto L_0x0058
            r0.f12326g = r4
            com.facetec.sdk.oo r0 = r0.c()
            goto L_0x0060
        L_0x0058:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "priorResponse.body != null"
            r0.<init>(r2)
            throw r0
        L_0x0060:
            com.facetec.sdk.ol r4 = r12.f12486e     // Catch:{ IOException -> 0x00b4 }
            if (r0 == 0) goto L_0x0240
            int r5 = r0.b()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on r7 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            java.lang.String r7 = r7.d()     // Catch:{ IOException -> 0x00b4 }
            r8 = 307(0x133, float:4.3E-43)
            java.lang.String r9 = "GET"
            if (r5 == r8) goto L_0x010d
            r8 = 308(0x134, float:4.32E-43)
            if (r5 == r8) goto L_0x010d
            r8 = 401(0x191, float:5.62E-43)
            if (r5 == r8) goto L_0x0104
            r8 = 503(0x1f7, float:7.05E-43)
            if (r5 == r8) goto L_0x00e3
            r8 = 407(0x197, float:5.7E-43)
            if (r5 == r8) goto L_0x00c4
            r4 = 408(0x198, float:5.72E-43)
            if (r5 == r4) goto L_0x008f
            switch(r5) {
                case 300: goto L_0x011b;
                case 301: goto L_0x011b;
                case 302: goto L_0x011b;
                case 303: goto L_0x011b;
                default: goto L_0x008d;
            }
        L_0x008d:
            goto L_0x0101
        L_0x008f:
            com.facetec.sdk.of r5 = r1.f12528g     // Catch:{ IOException -> 0x00b4 }
            boolean r5 = r5.o()     // Catch:{ IOException -> 0x00b4 }
            if (r5 == 0) goto L_0x0101
            com.facetec.sdk.on r5 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.om r5 = r5.b()     // Catch:{ IOException -> 0x00b4 }
            boolean r5 = r5 instanceof com.facetec.sdk.pr     // Catch:{ IOException -> 0x00b4 }
            if (r5 != 0) goto L_0x0101
            com.facetec.sdk.oo r5 = r0.g()     // Catch:{ IOException -> 0x00b4 }
            if (r5 == 0) goto L_0x00b7
            com.facetec.sdk.oo r5 = r0.g()     // Catch:{ IOException -> 0x00b4 }
            int r5 = r5.b()     // Catch:{ IOException -> 0x00b4 }
            if (r5 == r4) goto L_0x0101
            goto L_0x00b7
        L_0x00b4:
            r0 = move-exception
            goto L_0x0246
        L_0x00b7:
            int r4 = c(r0, r13)     // Catch:{ IOException -> 0x00b4 }
            if (r4 > 0) goto L_0x0101
            com.facetec.sdk.on r4 = r0.d()     // Catch:{ IOException -> 0x00b4 }
        L_0x00c1:
            r15 = r4
            goto L_0x01ac
        L_0x00c4:
            java.net.Proxy r4 = r4.c()     // Catch:{ IOException -> 0x00b4 }
            java.net.Proxy$Type r4 = r4.type()     // Catch:{ IOException -> 0x00b4 }
            java.net.Proxy$Type r5 = java.net.Proxy.Type.HTTP     // Catch:{ IOException -> 0x00b4 }
            if (r4 != r5) goto L_0x00db
            com.facetec.sdk.of r4 = r1.f12528g     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.np r4 = r4.j()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on r4 = r4.d()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x00c1
        L_0x00db:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ IOException -> 0x00b4 }
            java.lang.String r2 = "Received HTTP_PROXY_AUTH (407) code while not using proxy"
            r0.<init>(r2)     // Catch:{ IOException -> 0x00b4 }
            throw r0     // Catch:{ IOException -> 0x00b4 }
        L_0x00e3:
            com.facetec.sdk.oo r4 = r0.g()     // Catch:{ IOException -> 0x00b4 }
            if (r4 == 0) goto L_0x00f3
            com.facetec.sdk.oo r4 = r0.g()     // Catch:{ IOException -> 0x00b4 }
            int r4 = r4.b()     // Catch:{ IOException -> 0x00b4 }
            if (r4 == r8) goto L_0x0101
        L_0x00f3:
            r4 = 2147483647(0x7fffffff, float:NaN)
            int r4 = c(r0, r4)     // Catch:{ IOException -> 0x00b4 }
            if (r4 != 0) goto L_0x0101
            com.facetec.sdk.on r4 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x00c1
        L_0x0101:
            r15 = r14
            goto L_0x01ac
        L_0x0104:
            com.facetec.sdk.of r4 = r1.f12528g     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.np r4 = r4.f12171h     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on r4 = r4.d()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x00c1
        L_0x010d:
            boolean r4 = r7.equals(r9)     // Catch:{ IOException -> 0x00b4 }
            if (r4 != 0) goto L_0x011b
            java.lang.String r4 = "HEAD"
            boolean r4 = r7.equals(r4)     // Catch:{ IOException -> 0x00b4 }
            if (r4 == 0) goto L_0x0101
        L_0x011b:
            com.facetec.sdk.of r4 = r1.f12528g     // Catch:{ IOException -> 0x00b4 }
            boolean r4 = r4.j     // Catch:{ IOException -> 0x00b4 }
            if (r4 == 0) goto L_0x0101
            java.lang.String r4 = "Location"
            java.lang.String r4 = r0.e(r4)     // Catch:{ IOException -> 0x00b4 }
            if (r4 == 0) goto L_0x0101
            com.facetec.sdk.on r5 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.oc r5 = r5.e()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.oc$e r4 = r5.c(r4)     // Catch:{ IOException -> 0x00b4 }
            if (r4 == 0) goto L_0x013c
            com.facetec.sdk.oc r4 = r4.a()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x013d
        L_0x013c:
            r4 = r14
        L_0x013d:
            if (r4 == 0) goto L_0x0101
            java.lang.String r5 = r4.c()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on r8 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.oc r8 = r8.e()     // Catch:{ IOException -> 0x00b4 }
            java.lang.String r8 = r8.c()     // Catch:{ IOException -> 0x00b4 }
            boolean r5 = r5.equals(r8)     // Catch:{ IOException -> 0x00b4 }
            if (r5 != 0) goto L_0x015b
            com.facetec.sdk.of r5 = r1.f12528g     // Catch:{ IOException -> 0x00b4 }
            boolean r5 = r5.f12170g     // Catch:{ IOException -> 0x00b4 }
            if (r5 == 0) goto L_0x0101
        L_0x015b:
            com.facetec.sdk.on r5 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on$c r5 = r5.c()     // Catch:{ IOException -> 0x00b4 }
            boolean r8 = com.facetec.sdk.pn.e(r7)     // Catch:{ IOException -> 0x00b4 }
            if (r8 == 0) goto L_0x0197
            boolean r8 = r7.equals(r2)     // Catch:{ IOException -> 0x00b4 }
            boolean r15 = r7.equals(r2)     // Catch:{ IOException -> 0x00b4 }
            if (r15 != 0) goto L_0x0177
            r5.b((java.lang.String) r9, (com.facetec.sdk.om) r14)     // Catch:{ IOException -> 0x00b4 }
            goto L_0x0186
        L_0x0177:
            if (r8 == 0) goto L_0x0182
            com.facetec.sdk.on r9 = r0.d()     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.om r9 = r9.b()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x0183
        L_0x0182:
            r9 = r14
        L_0x0183:
            r5.b((java.lang.String) r7, (com.facetec.sdk.om) r9)     // Catch:{ IOException -> 0x00b4 }
        L_0x0186:
            if (r8 != 0) goto L_0x0197
            java.lang.String r7 = "Transfer-Encoding"
            r5.d(r7)     // Catch:{ IOException -> 0x00b4 }
            java.lang.String r7 = "Content-Length"
            r5.d(r7)     // Catch:{ IOException -> 0x00b4 }
            java.lang.String r7 = "Content-Type"
            r5.d(r7)     // Catch:{ IOException -> 0x00b4 }
        L_0x0197:
            boolean r7 = d(r0, r4)     // Catch:{ IOException -> 0x00b4 }
            if (r7 != 0) goto L_0x01a2
            java.lang.String r7 = "Authorization"
            r5.d(r7)     // Catch:{ IOException -> 0x00b4 }
        L_0x01a2:
            com.facetec.sdk.on$c r4 = r5.a(r4)     // Catch:{ IOException -> 0x00b4 }
            com.facetec.sdk.on r4 = r4.a()     // Catch:{ IOException -> 0x00b4 }
            goto L_0x00c1
        L_0x01ac:
            if (r15 != 0) goto L_0x01b2
            r12.a()
            return r0
        L_0x01b2:
            com.facetec.sdk.ok r4 = r0.c()
            com.facetec.sdk.or.b((java.io.Closeable) r4)
            int r9 = r6 + 1
            r4 = 20
            if (r9 > r4) goto L_0x022b
            com.facetec.sdk.om r4 = r15.b()
            boolean r4 = r4 instanceof com.facetec.sdk.pr
            if (r4 != 0) goto L_0x021c
            com.facetec.sdk.oc r4 = r15.e()
            boolean r4 = d(r0, r4)
            if (r4 != 0) goto L_0x01f5
            r12.a()
            com.facetec.sdk.pi r12 = new com.facetec.sdk.pi
            com.facetec.sdk.of r4 = r1.f12528g
            com.facetec.sdk.nr r5 = r4.i()
            com.facetec.sdk.oc r4 = r15.e()
            com.facetec.sdk.nm r6 = r1.d(r4)
            java.lang.Object r8 = r1.f12525a
            r4 = r12
            r7 = r10
            r16 = r8
            r8 = r11
            r17 = r9
            r9 = r16
            r4.<init>(r5, r6, r7, r8, r9)
            r1.f12526d = r12
            goto L_0x01fd
        L_0x01f5:
            r17 = r9
            com.facetec.sdk.pg r4 = r12.c()
            if (r4 != 0) goto L_0x0203
        L_0x01fd:
            r5 = r0
            r4 = r15
            r6 = r17
            goto L_0x0033
        L_0x0203:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Closing the body of "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = " didn't close its backing stream. Bad interceptor?"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x021c:
            r12.a()
            java.net.HttpRetryException r2 = new java.net.HttpRetryException
            java.lang.String r3 = "Cannot retry streamed HTTP body"
            int r0 = r0.b()
            r2.<init>(r3, r0)
            throw r2
        L_0x022b:
            r17 = r9
            r12.a()
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r2 = "Too many follow-up requests: "
            java.lang.String r3 = java.lang.String.valueOf(r17)
            java.lang.String r2 = r2.concat(r3)
            r0.<init>(r2)
            throw r0
        L_0x0240:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x00b4 }
            r0.<init>()     // Catch:{ IOException -> 0x00b4 }
            throw r0     // Catch:{ IOException -> 0x00b4 }
        L_0x0246:
            r12.a()
            throw r0
        L_0x024a:
            r0 = move-exception
            goto L_0x026b
        L_0x024c:
            r0 = move-exception
            r7 = r0
            boolean r0 = r7 instanceof com.facetec.sdk.pu     // Catch:{ all -> 0x024a }
            r0 = r0 ^ 1
            boolean r0 = r1.b(r7, r12, r0, r4)     // Catch:{ all -> 0x024a }
            if (r0 == 0) goto L_0x025b
            goto L_0x0033
        L_0x025b:
            throw r7     // Catch:{ all -> 0x024a }
        L_0x025c:
            r0 = move-exception
            r7 = r0
            java.io.IOException r0 = r7.f12437a     // Catch:{ all -> 0x024a }
            boolean r0 = r1.b(r0, r12, r13, r4)     // Catch:{ all -> 0x024a }
            if (r0 == 0) goto L_0x0268
            goto L_0x0033
        L_0x0268:
            java.io.IOException r0 = r7.f12438c     // Catch:{ all -> 0x024a }
            throw r0     // Catch:{ all -> 0x024a }
        L_0x026b:
            r12.b((java.io.IOException) r14)
            r12.a()
            throw r0
        L_0x0272:
            r12.a()
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Canceled"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.po.b(com.facetec.sdk.ob$b):com.facetec.sdk.oo");
    }

    public final boolean c() {
        return this.f12527e;
    }

    private static int c(oo ooVar, int i6) {
        String e9 = ooVar.e("Retry-After");
        if (e9 == null) {
            return i6;
        }
        if (e9.matches("\\d+")) {
            return Integer.valueOf(e9).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private static boolean d(oo ooVar, oc ocVar) {
        oc e9 = ooVar.d().e();
        return e9.i().equals(ocVar.i()) && e9.h() == ocVar.h() && e9.c().equals(ocVar.c());
    }

    public static int d() {
        int i6 = f12524c;
        int i9 = i6 % 5274414;
        f12524c = i6 + 1;
        if (i9 != 0) {
            return f12523b;
        }
        int h5 = h.h();
        f12523b = h5;
        return h5;
    }

    private boolean b(IOException iOException, pi piVar, boolean z9, on onVar) {
        piVar.b(iOException);
        if (!this.f12528g.o()) {
            return false;
        }
        if ((!z9 || !e(iOException, onVar)) && b(iOException, z9) && piVar.e()) {
            return true;
        }
        return false;
    }

    private static boolean b(IOException iOException, boolean z9) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z9) {
                return false;
            }
            return true;
        } else if ((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return true;
        } else {
            return false;
        }
    }
}
