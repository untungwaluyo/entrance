package io.sentry.rrweb;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class m extends b implements C1269y0 {

    /* renamed from: c  reason: collision with root package name */
    public String f19363c = "video";

    /* renamed from: d  reason: collision with root package name */
    public int f19364d;

    /* renamed from: e  reason: collision with root package name */
    public long f19365e;

    /* renamed from: f  reason: collision with root package name */
    public long f19366f;

    /* renamed from: g  reason: collision with root package name */
    public String f19367g = "h264";

    /* renamed from: h  reason: collision with root package name */
    public String f19368h = "mp4";

    /* renamed from: i  reason: collision with root package name */
    public int f19369i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f19370k;

    /* renamed from: l  reason: collision with root package name */
    public String f19371l = "constant";

    /* renamed from: m  reason: collision with root package name */
    public int f19372m;

    /* renamed from: n  reason: collision with root package name */
    public int f19373n;

    /* renamed from: o  reason: collision with root package name */
    public int f19374o;

    /* renamed from: p  reason: collision with root package name */
    public HashMap f19375p;

    /* renamed from: q  reason: collision with root package name */
    public ConcurrentHashMap f19376q;

    /* renamed from: r  reason: collision with root package name */
    public ConcurrentHashMap f19377r;

    public m() {
        super(c.Custom);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f19364d == mVar.f19364d && this.f19365e == mVar.f19365e && this.f19366f == mVar.f19366f && this.f19369i == mVar.f19369i && this.j == mVar.j && this.f19370k == mVar.f19370k && this.f19372m == mVar.f19372m && this.f19373n == mVar.f19373n && this.f19374o == mVar.f19374o && u0.d(this.f19363c, mVar.f19363c) && u0.d(this.f19367g, mVar.f19367g) && u0.d(this.f19368h, mVar.f19368h) && u0.d(this.f19371l, mVar.f19371l)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f19363c, Integer.valueOf(this.f19364d), Long.valueOf(this.f19365e), Long.valueOf(this.f19366f), this.f19367g, this.f19368h, Integer.valueOf(this.f19369i), Integer.valueOf(this.j), Integer.valueOf(this.f19370k), this.f19371l, Integer.valueOf(this.f19372m), Integer.valueOf(this.f19373n), Integer.valueOf(this.f19374o)});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("type");
        nVar.E(iLogger, this.f19330a);
        nVar.p("timestamp");
        nVar.D(this.f19331b);
        nVar.p("data");
        nVar.a();
        nVar.p("tag");
        nVar.H(this.f19363c);
        nVar.p("payload");
        nVar.a();
        nVar.p("segmentId");
        nVar.D((long) this.f19364d);
        nVar.p("size");
        nVar.D(this.f19365e);
        nVar.p("duration");
        nVar.D(this.f19366f);
        nVar.p("encoding");
        nVar.H(this.f19367g);
        nVar.p("container");
        nVar.H(this.f19368h);
        nVar.p("height");
        nVar.D((long) this.f19369i);
        nVar.p("width");
        nVar.D((long) this.j);
        nVar.p("frameCount");
        nVar.D((long) this.f19370k);
        nVar.p("frameRate");
        nVar.D((long) this.f19372m);
        nVar.p("frameRateType");
        nVar.H(this.f19371l);
        nVar.p("left");
        nVar.D((long) this.f19373n);
        nVar.p("top");
        nVar.D((long) this.f19374o);
        ConcurrentHashMap concurrentHashMap = this.f19376q;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19376q, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        ConcurrentHashMap concurrentHashMap2 = this.f19377r;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                h.y(this.f19377r, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
        HashMap hashMap = this.f19375p;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                h.x(this.f19375p, str3, nVar, str3, iLogger);
            }
        }
        nVar.f();
    }
}
