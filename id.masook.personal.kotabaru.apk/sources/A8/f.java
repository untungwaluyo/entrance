package A8;

import B8.b;
import B8.c;
import B8.e;
import B8.h;
import B8.k;
import B8.n;
import E8.a;
import E8.d;
import I7.m;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import l1.C1393f;
import q8.C1619C;

public final class f extends h implements g {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f157e;

    /* renamed from: c  reason: collision with root package name */
    public Context f158c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f159d;

    static {
        boolean z9;
        if (Build.VERSION.SDK_INT < 29) {
            z9 = true;
        } else {
            z9 = false;
        }
        f157e = z9;
    }

    public f() {
        e eVar;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            eVar = new e(cls);
        } catch (Exception e9) {
            CopyOnWriteArraySet copyOnWriteArraySet = c.f433a;
            c.a(C1619C.class.getName(), 5, "unable to load android socket classes", e9);
            eVar = null;
        }
        ArrayList g0 = m.g0(new n[]{eVar, new B8.m(e.f436f), new B8.m(k.f448a), new B8.m(h.f446a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = g0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((n) next).c()) {
                arrayList.add(next);
            }
        }
        this.f159d = arrayList;
    }

    public final void a(Context context) {
        this.f158c = context;
    }

    public final Context b() {
        return this.f158c;
    }

    public final C1393f c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        b bVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            bVar = new b(x509TrustManager, x509TrustManagerExtensions);
        }
        if (bVar != null) {
            return bVar;
        }
        return new a(d(x509TrustManager));
    }

    public final d d(X509TrustManager x509TrustManager) {
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});
            declaredMethod.setAccessible(true);
            return new e(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    public final void e(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        kotlin.jvm.internal.k.f(list, "protocols");
        Iterator it = this.f159d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((n) obj).b(sSLSocket)) {
                break;
            }
        }
        n nVar = (n) obj;
        if (nVar != null) {
            nVar.d(sSLSocket, str, list);
        }
    }

    public final void f(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        kotlin.jvm.internal.k.f(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i6);
        } catch (ClassCastException e9) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e9);
            }
            throw e9;
        }
    }

    public final String g(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f159d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((n) obj).b(sSLSocket)) {
                break;
            }
        }
        n nVar = (n) obj;
        if (nVar != null) {
            return nVar.a(sSLSocket);
        }
        return null;
    }

    public final boolean i(String str) {
        kotlin.jvm.internal.k.f(str, "hostname");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i6 >= 23) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }
        return true;
    }

    public final void j(int i6, String str, Throwable th) {
        kotlin.jvm.internal.k.f(str, "message");
    }

    public final SSLContext l() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.l();
    }
}
