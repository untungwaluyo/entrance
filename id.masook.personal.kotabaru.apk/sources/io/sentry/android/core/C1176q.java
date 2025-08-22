package io.sentry.android.core;

import android.net.TrafficStats;
import android.util.Log;
import io.sentry.C1195d0;
import io.sentry.ILogger;
import io.sentry.S1;

/* renamed from: io.sentry.android.core.q  reason: case insensitive filesystem */
public final class C1176q implements C1195d0, K, ILogger {

    /* renamed from: b  reason: collision with root package name */
    public static final C1176q f18598b = new C1176q(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C1176q f18599c = new C1176q(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18600a;

    public /* synthetic */ C1176q(int i6) {
        this.f18600a = i6;
    }

    public void a() {
        TrafficStats.clearThreadStatsTag();
    }

    public void b() {
        TrafficStats.setThreadStatsTag(61441);
    }

    public void h(S1 s12, String str, Object... objArr) {
        switch (this.f18600a) {
            case 2:
                if (objArr.length == 0) {
                    Log.println(7, "Sentry", str);
                    return;
                } else {
                    Log.println(7, "Sentry", String.format(str, objArr));
                    return;
                }
            default:
                int i6 = 5;
                if (objArr.length == 0) {
                    int i9 = C1170k.f18550a[s12.ordinal()];
                    if (i9 == 1) {
                        i6 = 4;
                    } else if (i9 != 2) {
                        if (i9 != 4) {
                            i6 = 3;
                        } else {
                            i6 = 7;
                        }
                    }
                    Log.println(i6, "Sentry", str);
                    return;
                }
                int i10 = C1170k.f18550a[s12.ordinal()];
                if (i10 == 1) {
                    i6 = 4;
                } else if (i10 != 2) {
                    if (i10 != 4) {
                        i6 = 3;
                    } else {
                        i6 = 7;
                    }
                }
                Log.println(i6, "Sentry", String.format(str, objArr));
                return;
        }
    }

    public boolean k(S1 s12) {
        switch (this.f18600a) {
            case 2:
                return true;
            default:
                return true;
        }
    }

    public void m(S1 s12, Throwable th, String str, Object... objArr) {
        switch (this.f18600a) {
            case 2:
                if (objArr.length == 0) {
                    q(s12, str, th);
                    return;
                } else {
                    q(s12, String.format(str, objArr), th);
                    return;
                }
            default:
                if (objArr.length == 0) {
                    q(s12, str, th);
                    return;
                } else {
                    q(s12, String.format(str, objArr), th);
                    return;
                }
        }
    }

    public void q(S1 s12, String str, Throwable th) {
        switch (this.f18600a) {
            case 2:
                Log.wtf("Sentry", str, th);
                return;
            default:
                if (C1170k.f18550a[s12.ordinal()] == 4) {
                    Log.wtf("Sentry", str, th);
                    return;
                }
                return;
        }
    }
}
