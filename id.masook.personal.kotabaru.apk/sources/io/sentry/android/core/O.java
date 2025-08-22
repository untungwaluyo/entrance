package io.sentry.android.core;

import android.net.NetworkCapabilities;
import android.os.Build;
import k4.u0;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public final int f18316a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18317b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18318c;

    /* renamed from: d  reason: collision with root package name */
    public final long f18319d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f18320e;

    /* renamed from: f  reason: collision with root package name */
    public final String f18321f;

    public O(NetworkCapabilities networkCapabilities, D d9, long j) {
        int i6;
        String str;
        u0.y(networkCapabilities, "NetworkCapabilities is required");
        u0.y(d9, "BuildInfoProvider is required");
        this.f18316a = networkCapabilities.getLinkDownstreamBandwidthKbps();
        this.f18317b = networkCapabilities.getLinkUpstreamBandwidthKbps();
        if (Build.VERSION.SDK_INT >= 29) {
            i6 = networkCapabilities.getSignalStrength();
        } else {
            i6 = 0;
        }
        this.f18318c = i6 <= -100 ? 0 : i6;
        this.f18320e = networkCapabilities.hasTransport(4);
        if (networkCapabilities.hasTransport(3)) {
            str = "ethernet";
        } else if (networkCapabilities.hasTransport(1)) {
            str = "wifi";
        } else if (networkCapabilities.hasTransport(0)) {
            str = "cellular";
        } else {
            str = null;
        }
        this.f18321f = str == null ? "" : str;
        this.f18319d = j;
    }
}
