package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import c1.K;
import io.sentry.A2;
import io.sentry.C1269y0;
import io.sentry.E1;
import io.sentry.ILogger;
import io.sentry.V0;
import io.sentry.w2;
import io.sentry.x2;
import io.sentry.z2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class w implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final Double f19258a;

    /* renamed from: b  reason: collision with root package name */
    public final Double f19259b;

    /* renamed from: c  reason: collision with root package name */
    public final t f19260c;

    /* renamed from: d  reason: collision with root package name */
    public final z2 f19261d;

    /* renamed from: e  reason: collision with root package name */
    public final z2 f19262e;

    /* renamed from: f  reason: collision with root package name */
    public final String f19263f;

    /* renamed from: g  reason: collision with root package name */
    public final String f19264g;

    /* renamed from: h  reason: collision with root package name */
    public final A2 f19265h;

    /* renamed from: i  reason: collision with root package name */
    public final String f19266i;
    public final Map j;

    /* renamed from: k  reason: collision with root package name */
    public Map f19267k;

    /* renamed from: l  reason: collision with root package name */
    public final Map f19268l;

    /* renamed from: m  reason: collision with root package name */
    public ConcurrentHashMap f19269m;

    public w(Double d9, Double d10, t tVar, z2 z2Var, z2 z2Var2, String str, String str2, A2 a22, String str3, Map map, Map map2, Map map3) {
        this.f19258a = d9;
        this.f19259b = d10;
        this.f19260c = tVar;
        this.f19261d = z2Var;
        this.f19262e = z2Var2;
        this.f19263f = str;
        this.f19264g = str2;
        this.f19265h = a22;
        this.f19266i = str3;
        this.j = map;
        this.f19268l = map2;
        this.f19267k = map3;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("start_timestamp");
        BigDecimal valueOf = BigDecimal.valueOf(this.f19258a.doubleValue());
        RoundingMode roundingMode = RoundingMode.DOWN;
        nVar.E(iLogger, valueOf.setScale(6, roundingMode));
        Double d9 = this.f19259b;
        if (d9 != null) {
            nVar.p("timestamp");
            nVar.E(iLogger, BigDecimal.valueOf(d9.doubleValue()).setScale(6, roundingMode));
        }
        nVar.p("trace_id");
        nVar.E(iLogger, this.f19260c);
        nVar.p("span_id");
        nVar.E(iLogger, this.f19261d);
        z2 z2Var = this.f19262e;
        if (z2Var != null) {
            nVar.p("parent_span_id");
            nVar.E(iLogger, z2Var);
        }
        nVar.p("op");
        nVar.H(this.f19263f);
        String str = this.f19264g;
        if (str != null) {
            nVar.p("description");
            nVar.H(str);
        }
        A2 a22 = this.f19265h;
        if (a22 != null) {
            nVar.p("status");
            nVar.E(iLogger, a22);
        }
        String str2 = this.f19266i;
        if (str2 != null) {
            nVar.p("origin");
            nVar.E(iLogger, str2);
        }
        Map map = this.j;
        if (!map.isEmpty()) {
            nVar.p("tags");
            nVar.E(iLogger, map);
        }
        if (this.f19267k != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19267k);
        }
        Map map2 = this.f19268l;
        if (!map2.isEmpty()) {
            nVar.p("measurements");
            nVar.E(iLogger, map2);
        }
        ConcurrentHashMap concurrentHashMap = this.f19269m;
        if (concurrentHashMap != null) {
            for (String str3 : concurrentHashMap.keySet()) {
                h.y(this.f19269m, str3, nVar, str3, iLogger);
            }
        }
        nVar.f();
    }

    public w(w2 w2Var) {
        Double d9;
        ConcurrentHashMap concurrentHashMap = w2Var.j;
        x2 x2Var = w2Var.f19522c;
        this.f19264g = x2Var.f19547f;
        this.f19263f = x2Var.f19546e;
        this.f19261d = x2Var.f19543b;
        this.f19262e = x2Var.f19544c;
        this.f19260c = x2Var.f19542a;
        this.f19265h = x2Var.f19548g;
        this.f19266i = x2Var.f19550i;
        ConcurrentHashMap s3 = K.s(x2Var.f19549h);
        this.j = s3 == null ? new ConcurrentHashMap() : s3;
        ConcurrentHashMap s9 = K.s(w2Var.f19529k);
        this.f19268l = s9 == null ? new ConcurrentHashMap() : s9;
        E1 e12 = w2Var.f19521b;
        if (e12 == null) {
            d9 = null;
        } else {
            d9 = Double.valueOf(((double) w2Var.f19520a.c(e12)) / 1.0E9d);
        }
        this.f19259b = d9;
        this.f19258a = Double.valueOf(((double) w2Var.f19520a.d()) / 1.0E9d);
        this.f19267k = concurrentHashMap;
    }
}
