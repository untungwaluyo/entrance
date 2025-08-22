package j1;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import c1.G;
import h1.C1033h;
import kotlin.jvm.internal.k;

/* renamed from: j1.i  reason: case insensitive filesystem */
public abstract class C1283i {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f19603a = 0;

    static {
        k.e(G.c("NetworkStateTracker"), "tagWithPrefix(\"NetworkStateTracker\")");
    }

    public static final C1033h a(ConnectivityManager connectivityManager) {
        boolean z9;
        boolean z10;
        k.f(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z11 = true;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    z10 = networkCapabilities.hasCapability(16);
                    boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                    if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
                        z11 = false;
                    }
                    return new C1033h(z9, z10, isActiveNetworkMetered, z11);
                }
            } catch (SecurityException unused) {
                G.b().getClass();
            }
        }
        z10 = false;
        boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
        z11 = false;
        return new C1033h(z9, z10, isActiveNetworkMetered2, z11);
    }
}
