package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class i implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19181a;

    /* renamed from: b  reason: collision with root package name */
    public Integer f19182b;

    /* renamed from: c  reason: collision with root package name */
    public String f19183c;

    /* renamed from: d  reason: collision with root package name */
    public String f19184d;

    /* renamed from: e  reason: collision with root package name */
    public Integer f19185e;

    /* renamed from: f  reason: collision with root package name */
    public String f19186f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f19187g;

    /* renamed from: h  reason: collision with root package name */
    public String f19188h;

    /* renamed from: i  reason: collision with root package name */
    public String f19189i;
    public ConcurrentHashMap j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (!u0.d(this.f19181a, iVar.f19181a) || !u0.d(this.f19182b, iVar.f19182b) || !u0.d(this.f19183c, iVar.f19183c) || !u0.d(this.f19184d, iVar.f19184d) || !u0.d(this.f19185e, iVar.f19185e) || !u0.d(this.f19186f, iVar.f19186f) || !u0.d(this.f19187g, iVar.f19187g) || !u0.d(this.f19188h, iVar.f19188h) || !u0.d(this.f19189i, iVar.f19189i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19181a, this.f19182b, this.f19183c, this.f19184d, this.f19185e, this.f19186f, this.f19187g, this.f19188h, this.f19189i});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19181a != null) {
            nVar.p("name");
            nVar.H(this.f19181a);
        }
        if (this.f19182b != null) {
            nVar.p("id");
            nVar.G(this.f19182b);
        }
        if (this.f19183c != null) {
            nVar.p("vendor_id");
            nVar.H(this.f19183c);
        }
        if (this.f19184d != null) {
            nVar.p("vendor_name");
            nVar.H(this.f19184d);
        }
        if (this.f19185e != null) {
            nVar.p("memory_size");
            nVar.G(this.f19185e);
        }
        if (this.f19186f != null) {
            nVar.p("api_type");
            nVar.H(this.f19186f);
        }
        if (this.f19187g != null) {
            nVar.p("multi_threaded_rendering");
            nVar.F(this.f19187g);
        }
        if (this.f19188h != null) {
            nVar.p("version");
            nVar.H(this.f19188h);
        }
        if (this.f19189i != null) {
            nVar.p("npot_support");
            nVar.H(this.f19189i);
        }
        ConcurrentHashMap concurrentHashMap = this.j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.j, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
