package com.facetec.sdk;

import android.os.Build;
import android.os.Process;
import android.support.v4.media.session.h;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

class qj extends qp {

    /* renamed from: a  reason: collision with root package name */
    private final qr<Socket> f12853a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f12854b;

    /* renamed from: c  reason: collision with root package name */
    private final qr<Socket> f12855c;

    /* renamed from: d  reason: collision with root package name */
    private final qr<Socket> f12856d;

    /* renamed from: e  reason: collision with root package name */
    private final qr<Socket> f12857e;

    /* renamed from: i  reason: collision with root package name */
    private final a f12858i = a.c();

    public static final class d implements qu {

        /* renamed from: a  reason: collision with root package name */
        public static int f12864a;

        /* renamed from: e  reason: collision with root package name */
        public static int f12865e;

        /* renamed from: b  reason: collision with root package name */
        private final X509TrustManager f12866b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f12867c;

        public d(X509TrustManager x509TrustManager, Method method) {
            this.f12867c = method;
            this.f12866b = x509TrustManager;
        }

        public static int a() {
            int i6 = f12865e;
            int i9 = i6 % 5752585;
            f12865e = i6 + 1;
            if (i9 != 0) {
                return f12864a;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f12864a = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public final X509Certificate b(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f12867c.invoke(this.f12866b, new Object[]{x509Certificate});
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e9) {
                throw or.b("unable to get issues and signature", (Exception) e9);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!this.f12866b.equals(dVar.f12866b) || !this.f12867c.equals(dVar.f12867c)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (this.f12867c.hashCode() * 31) + this.f12866b.hashCode();
        }
    }

    public static final class e extends qv {

        /* renamed from: d  reason: collision with root package name */
        public static int f12868d;

        /* renamed from: e  reason: collision with root package name */
        public static int f12869e;

        /* renamed from: c  reason: collision with root package name */
        private final Object f12870c;

        /* renamed from: f  reason: collision with root package name */
        private final Method f12871f;

        public e(Object obj, Method method) {
            this.f12870c = obj;
            this.f12871f = method;
        }

        public static int b() {
            int i6 = f12868d;
            int i9 = i6 % 9043589;
            f12868d = i6 + 1;
            if (i9 != 0) {
                return f12869e;
            }
            int i10 = h.i(1224110020);
            f12869e = i10;
            return i10;
        }

        public final List<Certificate> d(List<Certificate> list, String str) {
            try {
                return (List) this.f12871f.invoke(this.f12870c, new Object[]{(X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str});
            } catch (InvocationTargetException e9) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e9.getMessage());
                sSLPeerUnverifiedException.initCause(e9);
                throw sSLPeerUnverifiedException;
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof e;
        }

        public final int hashCode() {
            return 0;
        }
    }

    public qj(Class<?> cls, qr<Socket> qrVar, qr<Socket> qrVar2, qr<Socket> qrVar3, qr<Socket> qrVar4) {
        this.f12854b = cls;
        this.f12853a = qrVar;
        this.f12855c = qrVar2;
        this.f12857e = qrVar3;
        this.f12856d = qrVar4;
    }

    public String a(SSLSocket sSLSocket) {
        byte[] bArr;
        qr<Socket> qrVar = this.f12857e;
        if (qrVar == null || !qrVar.a(sSLSocket) || (bArr = (byte[]) this.f12857e.d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, or.f12339c);
    }

    public final void b(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        try {
            socket.connect(inetSocketAddress, i6);
        } catch (AssertionError e9) {
            if (or.b(e9)) {
                throw new IOException(e9);
            }
            throw e9;
        } catch (SecurityException e10) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e10);
            throw iOException;
        } catch (ClassCastException e11) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException2 = new IOException("Exception in connect");
                iOException2.initCause(e11);
                throw iOException2;
            }
            throw e11;
        }
    }

    public final boolean c(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return super.c(str);
        }
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return d(str, cls, cls.getMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.c(str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e9) {
            throw or.b("unable to determine cleartext support", e9);
        }
    }

    public final void d(String str, Object obj) {
        if (!this.f12858i.a(obj)) {
            a(5, str, (Throwable) null);
        }
    }

    public final Object e(String str) {
        return this.f12858i.e(str);
    }

    public static int e() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f12859a;

        /* renamed from: b  reason: collision with root package name */
        public static int f12860b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f12861c;

        /* renamed from: d  reason: collision with root package name */
        private final Method f12862d;

        /* renamed from: e  reason: collision with root package name */
        private final Method f12863e;

        private a(Method method, Method method2, Method method3) {
            this.f12863e = method;
            this.f12862d = method2;
            this.f12861c = method3;
        }

        public static a c() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method2 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", new Class[]{String.class});
                method3 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method2 = null;
                method3 = null;
                method = null;
            }
            return new a(method2, method, method3);
        }

        public final boolean a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f12861c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        public final Object e(String str) {
            Method method = this.f12863e;
            if (method != null) {
                try {
                    Object invoke = method.invoke((Object) null, new Object[0]);
                    this.f12862d.invoke(invoke, new Object[]{str});
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public static int e() {
            int i6 = f12859a;
            int i9 = i6 % 5109033;
            f12859a = i6 + 1;
            if (i9 != 0) {
                return f12860b;
            }
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            f12860b = freeMemory;
            return freeMemory;
        }
    }

    private boolean d(String str, Class<?> cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[]{String.class}).invoke(obj, new Object[]{str})).booleanValue();
        } catch (NoSuchMethodException unused) {
            return c(str, cls, obj);
        }
    }

    public final void a(int i6, String str, Throwable th) {
        int min;
        int i9 = 5;
        if (i6 != 5) {
            i9 = 3;
        }
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(10);
            sb.append(Log.getStackTraceString(th));
            str = sb.toString();
        }
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int indexOf = str.indexOf(10, i10);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i10 + 4000);
                Log.println(i9, "OkHttp", str.substring(i10, min));
                if (min >= indexOf) {
                    break;
                }
                i10 = min;
            }
            i10 = min + 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L_0x0006;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.net.ssl.SSLContext d() {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ NoClassDefFoundError -> 0x0006 }
            r1 = 22
            if (r0 >= r1) goto L_0x000d
        L_0x0006:
            java.lang.String r0 = "TLSv1.2"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x000d }
            return r0
        L_0x000d:
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0014 }
            return r0
        L_0x0014:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No TLS provider"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qj.d():javax.net.ssl.SSLContext");
    }

    private boolean c(String str, Class<?> cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.c(str);
        }
    }

    private static boolean a() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void b(SSLSocket sSLSocket, String str, List<oh> list) {
        if (str != null) {
            this.f12853a.b(sSLSocket, Boolean.TRUE);
            this.f12855c.b(sSLSocket, str);
        }
        qr<Socket> qrVar = this.f12856d;
        if (qrVar != null && qrVar.a(sSLSocket)) {
            qx qxVar = new qx();
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                oh ohVar = list.get(i6);
                if (ohVar != oh.HTTP_1_0) {
                    qxVar.h(ohVar.toString().length());
                    qxVar.c(ohVar.toString());
                }
            }
            this.f12856d.d(sSLSocket, qxVar.n());
        }
    }

    public final qv c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            Class<String> cls2 = String.class;
            return new e(cls.getConstructor(new Class[]{X509TrustManager.class}).newInstance(new Object[]{x509TrustManager}), cls.getMethod("checkServerTrusted", new Class[]{X509Certificate[].class, cls2, cls2}));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    public static qp b() {
        Class<?> cls;
        qr qrVar;
        qr qrVar2;
        Class<byte[]> cls2 = byte[].class;
        if (!qp.h()) {
            return null;
        }
        try {
            cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
        } catch (ClassNotFoundException unused) {
            try {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        }
        Class<?> cls3 = cls;
        qr qrVar3 = new qr((Class<?>) null, "setUseSessionTickets", Boolean.TYPE);
        qr qrVar4 = new qr((Class<?>) null, "setHostname", String.class);
        if (a()) {
            qrVar2 = new qr(cls2, "getAlpnSelectedProtocol", new Class[0]);
            qrVar = new qr((Class<?>) null, "setAlpnProtocols", cls2);
        } else {
            qrVar2 = null;
            qrVar = null;
        }
        return new qj(cls3, qrVar3, qrVar4, qrVar2, qrVar);
    }

    public final qu b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});
            declaredMethod.setAccessible(true);
            return new d(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.b(x509TrustManager);
        }
    }
}
