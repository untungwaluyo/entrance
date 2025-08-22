package io.sentry.protocol;

import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class n implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19215a;

    /* renamed from: b  reason: collision with root package name */
    public String f19216b;

    /* renamed from: c  reason: collision with root package name */
    public String f19217c;

    /* renamed from: d  reason: collision with root package name */
    public Object f19218d;

    /* renamed from: e  reason: collision with root package name */
    public String f19219e;

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentHashMap f19220f;

    /* renamed from: g  reason: collision with root package name */
    public ConcurrentHashMap f19221g;

    /* renamed from: h  reason: collision with root package name */
    public Long f19222h;

    /* renamed from: i  reason: collision with root package name */
    public ConcurrentHashMap f19223i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public String f19224k;

    /* renamed from: l  reason: collision with root package name */
    public ConcurrentHashMap f19225l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (!u0.d(this.f19215a, nVar.f19215a) || !u0.d(this.f19216b, nVar.f19216b) || !u0.d(this.f19217c, nVar.f19217c) || !u0.d(this.f19219e, nVar.f19219e) || !u0.d(this.f19220f, nVar.f19220f) || !u0.d(this.f19221g, nVar.f19221g) || !u0.d(this.f19222h, nVar.f19222h) || !u0.d(this.j, nVar.j) || !u0.d(this.f19224k, nVar.f19224k)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19215a, this.f19216b, this.f19217c, this.f19219e, this.f19220f, this.f19221g, this.f19222h, this.j, this.f19224k});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        V2.n nVar = (V2.n) v0;
        nVar.a();
        if (this.f19215a != null) {
            nVar.p("url");
            nVar.H(this.f19215a);
        }
        if (this.f19216b != null) {
            nVar.p("method");
            nVar.H(this.f19216b);
        }
        if (this.f19217c != null) {
            nVar.p("query_string");
            nVar.H(this.f19217c);
        }
        if (this.f19218d != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19218d);
        }
        if (this.f19219e != null) {
            nVar.p("cookies");
            nVar.H(this.f19219e);
        }
        if (this.f19220f != null) {
            nVar.p("headers");
            nVar.E(iLogger, this.f19220f);
        }
        if (this.f19221g != null) {
            nVar.p("env");
            nVar.E(iLogger, this.f19221g);
        }
        if (this.f19223i != null) {
            nVar.p("other");
            nVar.E(iLogger, this.f19223i);
        }
        if (this.j != null) {
            nVar.p("fragment");
            nVar.E(iLogger, this.j);
        }
        if (this.f19222h != null) {
            nVar.p("body_size");
            nVar.E(iLogger, this.f19222h);
        }
        if (this.f19224k != null) {
            nVar.p("api_target");
            nVar.E(iLogger, this.f19224k);
        }
        ConcurrentHashMap concurrentHashMap = this.f19225l;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19225l, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
