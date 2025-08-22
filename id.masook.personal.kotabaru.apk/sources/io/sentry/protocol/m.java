package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class m implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19208a;

    /* renamed from: b  reason: collision with root package name */
    public String f19209b;

    /* renamed from: c  reason: collision with root package name */
    public String f19210c;

    /* renamed from: d  reason: collision with root package name */
    public String f19211d;

    /* renamed from: e  reason: collision with root package name */
    public String f19212e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f19213f;

    /* renamed from: g  reason: collision with root package name */
    public ConcurrentHashMap f19214g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (!u0.d(this.f19208a, mVar.f19208a) || !u0.d(this.f19209b, mVar.f19209b) || !u0.d(this.f19210c, mVar.f19210c) || !u0.d(this.f19211d, mVar.f19211d) || !u0.d(this.f19212e, mVar.f19212e) || !u0.d(this.f19213f, mVar.f19213f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19208a, this.f19209b, this.f19210c, this.f19211d, this.f19212e, this.f19213f});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19208a != null) {
            nVar.p("name");
            nVar.H(this.f19208a);
        }
        if (this.f19209b != null) {
            nVar.p("version");
            nVar.H(this.f19209b);
        }
        if (this.f19210c != null) {
            nVar.p("raw_description");
            nVar.H(this.f19210c);
        }
        if (this.f19211d != null) {
            nVar.p("build");
            nVar.H(this.f19211d);
        }
        if (this.f19212e != null) {
            nVar.p("kernel_version");
            nVar.H(this.f19212e);
        }
        if (this.f19213f != null) {
            nVar.p("rooted");
            nVar.F(this.f19213f);
        }
        ConcurrentHashMap concurrentHashMap = this.f19214g;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19214g, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
