package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class T1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public int f18155a;

    /* renamed from: b  reason: collision with root package name */
    public String f18156b;

    /* renamed from: c  reason: collision with root package name */
    public String f18157c;

    /* renamed from: d  reason: collision with root package name */
    public String f18158d;

    /* renamed from: e  reason: collision with root package name */
    public Long f18159e;

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentHashMap f18160f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T1.class != obj.getClass()) {
            return false;
        }
        return u0.d(this.f18156b, ((T1) obj).f18156b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18156b});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("type");
        nVar.D((long) this.f18155a);
        if (this.f18156b != null) {
            nVar.p("address");
            nVar.H(this.f18156b);
        }
        if (this.f18157c != null) {
            nVar.p("package_name");
            nVar.H(this.f18157c);
        }
        if (this.f18158d != null) {
            nVar.p("class_name");
            nVar.H(this.f18158d);
        }
        if (this.f18159e != null) {
            nVar.p("thread_id");
            nVar.G(this.f18159e);
        }
        ConcurrentHashMap concurrentHashMap = this.f18160f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f18160f, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
