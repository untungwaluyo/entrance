package W1;

import C0.b;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import c1.G;
import d2.m;
import h1.C1026a;
import h1.C1027b;
import h1.C1033h;
import h1.p;
import io.sentry.C1245q;
import io.sentry.K;
import io.sentry.L;
import io.sentry.android.core.internal.util.a;
import j1.C1282h;
import j1.C1283i;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class q extends ConnectivityManager.NetworkCallback {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f6175c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6176a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6177b;

    public /* synthetic */ q(Object obj, int i6) {
        this.f6176a = i6;
        this.f6177b = obj;
    }

    public void a() {
        a aVar = (a) this.f6177b;
        K a3 = aVar.a();
        C1245q a7 = aVar.f18502e.a();
        try {
            Iterator it = aVar.f18501d.iterator();
            while (it.hasNext()) {
                ((L) it.next()).c(a3);
            }
            a7.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public void onAvailable(Network network) {
        switch (this.f6176a) {
            case 0:
                m.f().post(new p(0, this, true));
                return;
            case 2:
                a();
                return;
            default:
                super.onAvailable(network);
                return;
        }
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C1033h hVar;
        Object obj = this.f6177b;
        switch (this.f6176a) {
            case 1:
                k.f(network, "network");
                k.f(networkCapabilities, "networkCapabilities");
                G b9 = G.b();
                int i6 = p.f16901a;
                b9.getClass();
                ((b) obj).invoke(C1026a.f16871a);
                return;
            case 3:
                k.f(network, "network");
                k.f(networkCapabilities, "capabilities");
                G b10 = G.b();
                int i9 = C1283i.f19603a;
                networkCapabilities.toString();
                b10.getClass();
                C1282h hVar2 = (C1282h) obj;
                if (Build.VERSION.SDK_INT >= 28) {
                    hVar = new C1033h(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
                } else {
                    hVar = C1283i.a(hVar2.f19601f);
                }
                hVar2.b(hVar);
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    public final void onLost(Network network) {
        Object obj = this.f6177b;
        switch (this.f6176a) {
            case 0:
                m.f().post(new p(0, this, false));
                return;
            case 1:
                k.f(network, "network");
                G b9 = G.b();
                int i6 = p.f16901a;
                b9.getClass();
                ((b) obj).invoke(new C1027b(7));
                return;
            case 2:
                a();
                return;
            default:
                k.f(network, "network");
                G b10 = G.b();
                int i9 = C1283i.f19603a;
                b10.getClass();
                C1282h hVar = (C1282h) obj;
                hVar.b(C1283i.a(hVar.f19601f));
                return;
        }
    }

    public void onUnavailable() {
        switch (this.f6176a) {
            case 2:
                a();
                return;
            default:
                super.onUnavailable();
                return;
        }
    }

    public q(b bVar) {
        this.f6176a = 1;
        this.f6177b = bVar;
    }
}
