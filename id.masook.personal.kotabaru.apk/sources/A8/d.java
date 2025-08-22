package A8;

import B8.b;
import B8.e;
import B8.h;
import B8.k;
import B8.n;
import E8.a;
import I7.m;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.CloseGuard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import l1.C1393f;

public final class d extends h implements g {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f152e;

    /* renamed from: c  reason: collision with root package name */
    public Context f153c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f154d;

    static {
        boolean z9;
        if (Build.VERSION.SDK_INT >= 29) {
            z9 = true;
        } else {
            z9 = false;
        }
        f152e = z9;
    }

    public d() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29) {
            obj = new Object();
        } else {
            obj = null;
        }
        ArrayList g0 = m.g0(new n[]{obj, new B8.m(e.f436f), new B8.m(k.f448a), new B8.m(h.f446a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = g0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((n) next).c()) {
                arrayList.add(next);
            }
        }
        this.f154d = arrayList;
    }

    public final void a(Context context) {
        this.f153c = context;
    }

    public final Context b() {
        return this.f153c;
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

    public final E8.d d(X509TrustManager x509TrustManager) {
        StrictMode.noteSlowCall("buildTrustRootIndex");
        return super.d(x509TrustManager);
    }

    public final void e(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        kotlin.jvm.internal.k.f(list, "protocols");
        Iterator it = this.f154d.iterator();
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

    public final String g(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f154d.iterator();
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

    public final Object h() {
        if (Build.VERSION.SDK_INT < 30) {
            return super.h();
        }
        CloseGuard g5 = a.g();
        g5.open("response.body().close()");
        return g5;
    }

    public final boolean i(String str) {
        kotlin.jvm.internal.k.f(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    public final void k(Object obj, String str) {
        kotlin.jvm.internal.k.f(str, "message");
        if (Build.VERSION.SDK_INT >= 30) {
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type android.util.CloseGuard");
            a.h(obj).warnIfOpen();
            return;
        }
        super.k(obj, str);
    }

    public final SSLContext l() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.l();
    }
}
