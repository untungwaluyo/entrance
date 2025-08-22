package j1;

import I4.w;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import c1.G;
import kotlin.jvm.internal.k;

/* renamed from: j1.j  reason: case insensitive filesystem */
public final class C1284j extends C1278d {

    /* renamed from: g  reason: collision with root package name */
    public final ConnectivityManager f19604g;

    public C1284j(Context context, w wVar) {
        super(context, wVar);
        Object systemService = this.f19596b.getSystemService("connectivity");
        k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f19604g = (ConnectivityManager) systemService;
    }

    public final Object a() {
        return C1283i.a(this.f19604g);
    }

    public final IntentFilter e() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public final void f(Intent intent) {
        if (k.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            G b9 = G.b();
            int i6 = C1283i.f19603a;
            b9.getClass();
            b(C1283i.a(this.f19604g));
        }
    }
}
