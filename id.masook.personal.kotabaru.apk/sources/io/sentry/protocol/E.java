package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class E implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19094a;

    /* renamed from: b  reason: collision with root package name */
    public String f19095b;

    /* renamed from: c  reason: collision with root package name */
    public String f19096c;

    /* renamed from: d  reason: collision with root package name */
    public String f19097d;

    /* renamed from: e  reason: collision with root package name */
    public String f19098e;

    /* renamed from: f  reason: collision with root package name */
    public h f19099f;

    /* renamed from: g  reason: collision with root package name */
    public ConcurrentHashMap f19100g;

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentHashMap f19101h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || E.class != obj.getClass()) {
            return false;
        }
        E e9 = (E) obj;
        if (!u0.d(this.f19094a, e9.f19094a) || !u0.d(this.f19095b, e9.f19095b) || !u0.d(this.f19096c, e9.f19096c) || !u0.d(this.f19097d, e9.f19097d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19094a, this.f19095b, this.f19096c, this.f19097d});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19094a != null) {
            nVar.p("email");
            nVar.H(this.f19094a);
        }
        if (this.f19095b != null) {
            nVar.p("id");
            nVar.H(this.f19095b);
        }
        if (this.f19096c != null) {
            nVar.p("username");
            nVar.H(this.f19096c);
        }
        if (this.f19097d != null) {
            nVar.p("ip_address");
            nVar.H(this.f19097d);
        }
        if (this.f19098e != null) {
            nVar.p("name");
            nVar.H(this.f19098e);
        }
        if (this.f19099f != null) {
            nVar.p("geo");
            this.f19099f.serialize(nVar, iLogger);
        }
        if (this.f19100g != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19100g);
        }
        ConcurrentHashMap concurrentHashMap = this.f19101h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19101h, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
