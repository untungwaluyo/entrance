package io.sentry.android.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.C1198e;
import io.sentry.C1255t1;
import io.sentry.F1;
import io.sentry.S1;
import k4.u0;

public final class P extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public final C1255t1 f18322a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18323b;

    /* renamed from: c  reason: collision with root package name */
    public Network f18324c = null;

    /* renamed from: d  reason: collision with root package name */
    public NetworkCapabilities f18325d = null;

    /* renamed from: e  reason: collision with root package name */
    public long f18326e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final F1 f18327f;

    public P(D d9, F1 f12) {
        C1255t1 t1Var = C1255t1.f19396a;
        this.f18322a = t1Var;
        u0.y(d9, "BuildInfoProvider is required");
        this.f18323b = d9;
        u0.y(f12, "SentryDateProvider is required");
        this.f18327f = f12;
    }

    public static C1198e a(String str) {
        C1198e eVar = new C1198e();
        eVar.f18932e = "system";
        eVar.f18934g = "network.event";
        eVar.b(str, "action");
        eVar.f18936i = S1.INFO;
        return eVar;
    }

    public final void onAvailable(Network network) {
        if (!network.equals(this.f18324c)) {
            this.f18322a.g(a("NETWORK_AVAILABLE"));
            this.f18324c = network;
            this.f18325d = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCapabilitiesChanged(android.net.Network r21, android.net.NetworkCapabilities r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            android.net.Network r2 = r0.f18324c
            r3 = r21
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x000f
            return
        L_0x000f:
            io.sentry.F1 r2 = r0.f18327f
            io.sentry.E1 r2 = r2.a()
            long r2 = r2.d()
            android.net.NetworkCapabilities r4 = r0.f18325d
            long r5 = r0.f18326e
            io.sentry.android.core.D r7 = r0.f18323b
            if (r4 != 0) goto L_0x002a
            io.sentry.android.core.O r4 = new io.sentry.android.core.O
            r4.<init>(r1, r7, r2)
            r18 = r2
            goto L_0x010a
        L_0x002a:
            java.lang.String r8 = "BuildInfoProvider is required"
            k4.u0.y(r7, r8)
            int r8 = r4.getLinkDownstreamBandwidthKbps()
            int r9 = r4.getLinkUpstreamBandwidthKbps()
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 29
            r12 = 0
            if (r10 < r11) goto L_0x0043
            int r10 = r4.getSignalStrength()
            goto L_0x0044
        L_0x0043:
            r10 = 0
        L_0x0044:
            r11 = -100
            if (r10 <= r11) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r10 = 0
        L_0x004a:
            r11 = 4
            boolean r11 = r4.hasTransport(r11)
            r13 = 3
            boolean r13 = r4.hasTransport(r13)
            r15 = 1
            if (r13 == 0) goto L_0x005a
            java.lang.String r4 = "ethernet"
            goto L_0x006d
        L_0x005a:
            boolean r13 = r4.hasTransport(r15)
            if (r13 == 0) goto L_0x0063
            java.lang.String r4 = "wifi"
            goto L_0x006d
        L_0x0063:
            boolean r4 = r4.hasTransport(r12)
            if (r4 == 0) goto L_0x006c
            java.lang.String r4 = "cellular"
            goto L_0x006d
        L_0x006c:
            r4 = 0
        L_0x006d:
            if (r4 == 0) goto L_0x0070
            goto L_0x0072
        L_0x0070:
            java.lang.String r4 = ""
        L_0x0072:
            io.sentry.android.core.O r13 = new io.sentry.android.core.O
            r13.<init>(r1, r7, r2)
            int r7 = r13.f18318c
            int r10 = r10 - r7
            int r7 = java.lang.Math.abs(r10)
            int r10 = r13.f18316a
            int r10 = r8 - r10
            int r10 = java.lang.Math.abs(r10)
            int r12 = r13.f18317b
            int r12 = r9 - r12
            int r12 = java.lang.Math.abs(r12)
            long r14 = r13.f18319d
            long r5 = r5 - r14
            long r5 = java.lang.Math.abs(r5)
            double r5 = (double) r5
            r14 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r5 = r5 / r14
            r14 = 4662219572839972864(0x40b3880000000000, double:5000.0)
            int r16 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r16 >= 0) goto L_0x00a7
            r5 = 1
            goto L_0x00a8
        L_0x00a7:
            r5 = 0
        L_0x00a8:
            if (r5 != 0) goto L_0x00b0
            r6 = 5
            if (r7 > r6) goto L_0x00ae
            goto L_0x00b0
        L_0x00ae:
            r6 = 0
            goto L_0x00b1
        L_0x00b0:
            r6 = 1
        L_0x00b1:
            if (r5 != 0) goto L_0x00d2
            double r14 = (double) r10
            int r7 = java.lang.Math.abs(r8)
            double r7 = (double) r7
            r16 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            double r7 = r7 * r16
            r18 = r2
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r7 = java.lang.Math.max(r2, r7)
            int r2 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r2 > 0) goto L_0x00d0
            goto L_0x00d4
        L_0x00d0:
            r2 = 0
            goto L_0x00d5
        L_0x00d2:
            r18 = r2
        L_0x00d4:
            r2 = 1
        L_0x00d5:
            if (r5 != 0) goto L_0x00f4
            double r7 = (double) r12
            int r3 = java.lang.Math.abs(r9)
            double r9 = (double) r3
            r14 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            double r9 = r9 * r14
            r14 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r9 = java.lang.Math.max(r14, r9)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 > 0) goto L_0x00f2
            goto L_0x00f4
        L_0x00f2:
            r12 = 0
            goto L_0x00f5
        L_0x00f4:
            r12 = 1
        L_0x00f5:
            boolean r3 = r13.f18320e
            if (r11 != r3) goto L_0x0109
            java.lang.String r3 = r13.f18321f
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0109
            if (r6 == 0) goto L_0x0109
            if (r2 == 0) goto L_0x0109
            if (r12 == 0) goto L_0x0109
            r4 = 0
            goto L_0x010a
        L_0x0109:
            r4 = r13
        L_0x010a:
            if (r4 != 0) goto L_0x010d
            return
        L_0x010d:
            r0.f18325d = r1
            r1 = r18
            r0.f18326e = r1
            java.lang.String r1 = "NETWORK_CAPABILITIES_CHANGED"
            io.sentry.e r1 = a(r1)
            int r2 = r4.f18316a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "download_bandwidth"
            r1.b(r2, r3)
            int r2 = r4.f18317b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "upload_bandwidth"
            r1.b(r2, r3)
            boolean r2 = r4.f18320e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r3 = "vpn_active"
            r1.b(r2, r3)
            java.lang.String r2 = "network_type"
            java.lang.String r3 = r4.f18321f
            r1.b(r3, r2)
            int r2 = r4.f18318c
            if (r2 == 0) goto L_0x014e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "signal_strength"
            r1.b(r2, r3)
        L_0x014e:
            io.sentry.F r2 = new io.sentry.F
            r2.<init>()
            java.lang.String r3 = "android:networkCapabilities"
            r2.c(r4, r3)
            io.sentry.t1 r3 = r0.f18322a
            r3.c(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.P.onCapabilitiesChanged(android.net.Network, android.net.NetworkCapabilities):void");
    }

    public final void onLost(Network network) {
        if (network.equals(this.f18324c)) {
            this.f18322a.g(a("NETWORK_LOST"));
            this.f18324c = null;
            this.f18325d = null;
        }
    }
}
