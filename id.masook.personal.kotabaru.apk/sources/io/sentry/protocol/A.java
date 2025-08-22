package io.sentry.protocol;

import D8.a;
import V2.n;
import android.support.v4.media.session.h;
import io.sentry.A1;
import io.sentry.A2;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import io.sentry.V1;
import io.sentry.t2;
import io.sentry.w2;
import io.sentry.x2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import v7.C1806a;

public final class A extends A1 implements C1269y0 {

    /* renamed from: p  reason: collision with root package name */
    public String f19084p;

    /* renamed from: q  reason: collision with root package name */
    public Double f19085q;

    /* renamed from: r  reason: collision with root package name */
    public Double f19086r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f19087s;

    /* renamed from: t  reason: collision with root package name */
    public final HashMap f19088t;

    /* renamed from: u  reason: collision with root package name */
    public V1 f19089u;

    /* renamed from: v  reason: collision with root package name */
    public ConcurrentHashMap f19090v;

    public A(t2 t2Var) {
        super(t2Var.f19397a);
        this.f19087s = new ArrayList();
        this.f19088t = new HashMap();
        w2 w2Var = t2Var.f19398b;
        this.f19085q = Double.valueOf(((double) w2Var.f19520a.d()) / 1.0E9d);
        this.f19086r = Double.valueOf(((double) w2Var.f19520a.c(w2Var.f19521b)) / 1.0E9d);
        this.f19084p = t2Var.f19401e;
        Iterator it = t2Var.f19399c.iterator();
        while (it.hasNext()) {
            w2 w2Var2 = (w2) it.next();
            if (Boolean.TRUE.equals(w2Var2.v())) {
                this.f19087s.add(new w(w2Var2));
            }
        }
        C1240c cVar = this.f17964b;
        cVar.k(t2Var.f19411p);
        x2 x2Var = w2Var.f19522c;
        ConcurrentHashMap concurrentHashMap = w2Var.j;
        t tVar = x2Var.f19542a;
        String str = x2Var.f19547f;
        a aVar = x2Var.f19545d;
        A2 a22 = x2Var.f19548g;
        String str2 = x2Var.f19550i;
        x2 x2Var2 = new x2(tVar, x2Var.f19543b, x2Var.f19544c, x2Var.f19546e, str, aVar, a22, str2);
        for (Map.Entry entry : x2Var.f19549h.entrySet()) {
            b((String) entry.getKey(), (String) entry.getValue());
        }
        if (concurrentHashMap != null) {
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                String str3 = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (str3 != null) {
                    if (value == null) {
                        x2Var2.j.remove(str3);
                    } else {
                        x2Var2.j.put(str3, value);
                    }
                }
            }
        }
        cVar.t(x2Var2);
        this.f19089u = new V1(t2Var.f19409n.apiName(), 1);
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19084p != null) {
            nVar.p("transaction");
            nVar.H(this.f19084p);
        }
        nVar.p("start_timestamp");
        BigDecimal valueOf = BigDecimal.valueOf(this.f19085q.doubleValue());
        RoundingMode roundingMode = RoundingMode.DOWN;
        nVar.E(iLogger, valueOf.setScale(6, roundingMode));
        if (this.f19086r != null) {
            nVar.p("timestamp");
            nVar.E(iLogger, BigDecimal.valueOf(this.f19086r.doubleValue()).setScale(6, roundingMode));
        }
        ArrayList arrayList = this.f19087s;
        if (!arrayList.isEmpty()) {
            nVar.p("spans");
            nVar.E(iLogger, arrayList);
        }
        nVar.p("type");
        nVar.H("transaction");
        HashMap hashMap = this.f19088t;
        if (!hashMap.isEmpty()) {
            nVar.p("measurements");
            nVar.E(iLogger, hashMap);
        }
        nVar.p("transaction_info");
        nVar.E(iLogger, this.f19089u);
        C1806a.m(this, nVar, iLogger);
        ConcurrentHashMap concurrentHashMap = this.f19090v;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19090v, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }

    public A(ArrayList arrayList, HashMap hashMap, V1 v12) {
        Double valueOf = Double.valueOf(0.0d);
        ArrayList arrayList2 = new ArrayList();
        this.f19087s = arrayList2;
        HashMap hashMap2 = new HashMap();
        this.f19088t = hashMap2;
        this.f19084p = "";
        this.f19085q = valueOf;
        this.f19086r = null;
        arrayList2.addAll(arrayList);
        hashMap2.putAll(hashMap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f19088t.putAll(((w) it.next()).f19268l);
        }
        this.f19089u = v12;
    }
}
