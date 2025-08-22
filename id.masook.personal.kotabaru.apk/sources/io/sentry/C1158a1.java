package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.r;
import io.sentry.protocol.t;
import io.sentry.vendor.gson.stream.c;
import java.io.File;
import java.util.AbstractMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.a1  reason: case insensitive filesystem */
public final class C1158a1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public C1241d f18199a;

    /* renamed from: b  reason: collision with root package name */
    public t f18200b;

    /* renamed from: c  reason: collision with root package name */
    public t f18201c;

    /* renamed from: d  reason: collision with root package name */
    public r f18202d;

    /* renamed from: e  reason: collision with root package name */
    public final AbstractMap f18203e;

    /* renamed from: f  reason: collision with root package name */
    public String f18204f;

    /* renamed from: g  reason: collision with root package name */
    public String f18205g;

    /* renamed from: h  reason: collision with root package name */
    public String f18206h;

    /* renamed from: i  reason: collision with root package name */
    public String f18207i;
    public double j;

    /* renamed from: k  reason: collision with root package name */
    public final File f18208k;

    /* renamed from: l  reason: collision with root package name */
    public String f18209l = null;

    /* renamed from: m  reason: collision with root package name */
    public ConcurrentHashMap f18210m;

    public C1158a1(t tVar, t tVar2, File file, AbstractMap abstractMap, Double d9, m2 m2Var) {
        String str;
        this.f18200b = tVar;
        this.f18201c = tVar2;
        this.f18208k = file;
        this.f18203e = abstractMap;
        this.f18199a = null;
        this.f18202d = m2Var.getSdkVersion();
        if (m2Var.getRelease() != null) {
            str = m2Var.getRelease();
        } else {
            str = "";
        }
        this.f18205g = str;
        this.f18206h = m2Var.getEnvironment();
        this.f18204f = "android";
        this.f18207i = "2";
        this.j = d9.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1158a1)) {
            return false;
        }
        C1158a1 a1Var = (C1158a1) obj;
        if (!Objects.equals(this.f18199a, a1Var.f18199a) || !Objects.equals(this.f18200b, a1Var.f18200b) || !Objects.equals(this.f18201c, a1Var.f18201c) || !Objects.equals(this.f18202d, a1Var.f18202d) || !Objects.equals(this.f18203e, a1Var.f18203e) || !Objects.equals(this.f18204f, a1Var.f18204f) || !Objects.equals(this.f18205g, a1Var.f18205g) || !Objects.equals(this.f18206h, a1Var.f18206h) || !Objects.equals(this.f18207i, a1Var.f18207i) || !Objects.equals(this.f18209l, a1Var.f18209l) || !Objects.equals(this.f18210m, a1Var.f18210m)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        C1241d dVar = this.f18199a;
        t tVar = this.f18200b;
        t tVar2 = this.f18201c;
        r rVar = this.f18202d;
        String str = this.f18204f;
        String str2 = this.f18205g;
        String str3 = this.f18206h;
        String str4 = this.f18207i;
        String str5 = this.f18209l;
        ConcurrentHashMap concurrentHashMap = this.f18210m;
        return Objects.hash(new Object[]{dVar, tVar, tVar2, rVar, this.f18203e, str, str2, str3, str4, str5, concurrentHashMap});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f18199a != null) {
            nVar.p("debug_meta");
            nVar.E(iLogger, this.f18199a);
        }
        nVar.p("profiler_id");
        nVar.E(iLogger, this.f18200b);
        nVar.p("chunk_id");
        nVar.E(iLogger, this.f18201c);
        if (this.f18202d != null) {
            nVar.p("client_sdk");
            nVar.E(iLogger, this.f18202d);
        }
        AbstractMap abstractMap = this.f18203e;
        if (!abstractMap.isEmpty()) {
            String str = ((c) nVar.f5930b).f19512d;
            nVar.z("");
            nVar.p("measurements");
            nVar.E(iLogger, abstractMap);
            nVar.z(str);
        }
        nVar.p("platform");
        nVar.E(iLogger, this.f18204f);
        nVar.p("release");
        nVar.E(iLogger, this.f18205g);
        if (this.f18206h != null) {
            nVar.p("environment");
            nVar.E(iLogger, this.f18206h);
        }
        nVar.p("version");
        nVar.E(iLogger, this.f18207i);
        if (this.f18209l != null) {
            nVar.p("sampled_profile");
            nVar.E(iLogger, this.f18209l);
        }
        nVar.p("timestamp");
        nVar.E(iLogger, Double.valueOf(this.j));
        ConcurrentHashMap concurrentHashMap = this.f18210m;
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                h.y(this.f18210m, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
    }
}
