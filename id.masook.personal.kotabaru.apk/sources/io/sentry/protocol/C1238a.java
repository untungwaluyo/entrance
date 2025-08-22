package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.protocol.a  reason: case insensitive filesystem */
public final class C1238a implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19116a;

    /* renamed from: b  reason: collision with root package name */
    public Date f19117b;

    /* renamed from: c  reason: collision with root package name */
    public String f19118c;

    /* renamed from: d  reason: collision with root package name */
    public String f19119d;

    /* renamed from: e  reason: collision with root package name */
    public String f19120e;

    /* renamed from: f  reason: collision with root package name */
    public String f19121f;

    /* renamed from: g  reason: collision with root package name */
    public String f19122g;

    /* renamed from: h  reason: collision with root package name */
    public AbstractMap f19123h;

    /* renamed from: i  reason: collision with root package name */
    public List f19124i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f19125k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f19126l;

    /* renamed from: m  reason: collision with root package name */
    public List f19127m;

    /* renamed from: n  reason: collision with root package name */
    public ConcurrentHashMap f19128n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1238a.class != obj.getClass()) {
            return false;
        }
        C1238a aVar = (C1238a) obj;
        if (!u0.d(this.f19116a, aVar.f19116a) || !u0.d(this.f19117b, aVar.f19117b) || !u0.d(this.f19118c, aVar.f19118c) || !u0.d(this.f19119d, aVar.f19119d) || !u0.d(this.f19120e, aVar.f19120e) || !u0.d(this.f19121f, aVar.f19121f) || !u0.d(this.f19122g, aVar.f19122g) || !u0.d(this.f19123h, aVar.f19123h) || !u0.d(this.f19125k, aVar.f19125k) || !u0.d(this.f19124i, aVar.f19124i) || !u0.d(this.j, aVar.j) || !u0.d(this.f19126l, aVar.f19126l) || !u0.d(this.f19127m, aVar.f19127m)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19116a, this.f19117b, this.f19118c, this.f19119d, this.f19120e, this.f19121f, this.f19122g, this.f19123h, this.f19125k, this.f19124i, this.j, this.f19126l, this.f19127m});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19116a != null) {
            nVar.p("app_identifier");
            nVar.H(this.f19116a);
        }
        if (this.f19117b != null) {
            nVar.p("app_start_time");
            nVar.E(iLogger, this.f19117b);
        }
        if (this.f19118c != null) {
            nVar.p("device_app_hash");
            nVar.H(this.f19118c);
        }
        if (this.f19119d != null) {
            nVar.p("build_type");
            nVar.H(this.f19119d);
        }
        if (this.f19120e != null) {
            nVar.p("app_name");
            nVar.H(this.f19120e);
        }
        if (this.f19121f != null) {
            nVar.p("app_version");
            nVar.H(this.f19121f);
        }
        if (this.f19122g != null) {
            nVar.p("app_build");
            nVar.H(this.f19122g);
        }
        AbstractMap abstractMap = this.f19123h;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            nVar.p("permissions");
            nVar.E(iLogger, this.f19123h);
        }
        if (this.f19125k != null) {
            nVar.p("in_foreground");
            nVar.F(this.f19125k);
        }
        if (this.f19124i != null) {
            nVar.p("view_names");
            nVar.E(iLogger, this.f19124i);
        }
        if (this.j != null) {
            nVar.p("start_type");
            nVar.H(this.j);
        }
        if (this.f19126l != null) {
            nVar.p("is_split_apks");
            nVar.F(this.f19126l);
        }
        List list = this.f19127m;
        if (list != null && !list.isEmpty()) {
            nVar.p("split_names");
            nVar.E(iLogger, this.f19127m);
        }
        ConcurrentHashMap concurrentHashMap = this.f19128n;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19128n, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
