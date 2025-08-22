package h1;

import I7.n;
import V7.l;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import c1.G;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* renamed from: h1.j  reason: case insensitive filesystem */
public final class C1035j extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public static final C1035j f16887a = new ConnectivityManager.NetworkCallback();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f16888b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final LinkedHashMap f16889c = new LinkedHashMap();

    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        List<Map.Entry> p02;
        Object obj;
        k.f(network, "network");
        k.f(networkCapabilities, "networkCapabilities");
        G b9 = G.b();
        int i6 = p.f16901a;
        b9.getClass();
        synchronized (f16888b) {
            p02 = n.p0(f16889c.entrySet());
        }
        for (Map.Entry entry : p02) {
            l lVar = (l) entry.getKey();
            if (((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities)) {
                obj = C1026a.f16871a;
            } else {
                obj = new C1027b(7);
            }
            lVar.invoke(obj);
        }
    }

    public final void onLost(Network network) {
        List<l> p02;
        k.f(network, "network");
        G b9 = G.b();
        int i6 = p.f16901a;
        b9.getClass();
        synchronized (f16888b) {
            p02 = n.p0(f16889c.keySet());
        }
        for (l invoke : p02) {
            invoke.invoke(new C1027b(7));
        }
    }
}
