package j1;

import I4.w;
import W1.q;
import android.content.Context;
import android.net.ConnectivityManager;
import c1.G;
import kotlin.jvm.internal.k;

/* renamed from: j1.h  reason: case insensitive filesystem */
public final class C1282h extends C1280f {

    /* renamed from: f  reason: collision with root package name */
    public final ConnectivityManager f19601f;

    /* renamed from: g  reason: collision with root package name */
    public final q f19602g = new q(this, 3);

    public C1282h(Context context, w wVar) {
        super(context, wVar);
        Object systemService = this.f19596b.getSystemService("connectivity");
        k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f19601f = (ConnectivityManager) systemService;
    }

    public final Object a() {
        return C1283i.a(this.f19601f);
    }

    public final void c() {
        try {
            G b9 = G.b();
            int i6 = C1283i.f19603a;
            b9.getClass();
            ConnectivityManager connectivityManager = this.f19601f;
            q qVar = this.f19602g;
            k.f(connectivityManager, "<this>");
            k.f(qVar, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(qVar);
        } catch (IllegalArgumentException unused) {
            G b10 = G.b();
            int i9 = C1283i.f19603a;
            b10.getClass();
        } catch (SecurityException unused2) {
            G b11 = G.b();
            int i10 = C1283i.f19603a;
            b11.getClass();
        }
    }

    public final void d() {
        try {
            G b9 = G.b();
            int i6 = C1283i.f19603a;
            b9.getClass();
            ConnectivityManager connectivityManager = this.f19601f;
            q qVar = this.f19602g;
            k.f(connectivityManager, "<this>");
            k.f(qVar, "networkCallback");
            connectivityManager.unregisterNetworkCallback(qVar);
        } catch (IllegalArgumentException unused) {
            G b10 = G.b();
            int i9 = C1283i.f19603a;
            b10.getClass();
        } catch (SecurityException unused2) {
            G b11 = G.b();
            int i10 = C1283i.f19603a;
            b11.getClass();
        }
    }
}
