package com.google.firebase.crashlytics;

import C4.e;
import N4.a;
import N4.c;
import N4.d;
import V3.g;
import a4.C0262a;
import a4.b;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import d4.C0846b;
import e4.C0870b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import n8.C1472d;

public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f14315d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final p f14316a;

    /* renamed from: b  reason: collision with root package name */
    public final p f14317b;

    /* renamed from: c  reason: collision with root package name */
    public final p f14318c;

    static {
        d dVar = d.f4284a;
        Map map = c.f4283b;
        if (map.containsKey(dVar)) {
            dVar.toString();
            return;
        }
        map.put(dVar, new a(new C1472d(true)));
        dVar.toString();
    }

    public CrashlyticsRegistrar() {
        Class<ExecutorService> cls = ExecutorService.class;
        this.f14316a = new p(C0262a.class, cls);
        this.f14317b = new p(b.class, cls);
        this.f14318c = new p(a4.c.class, cls);
    }

    public final List getComponents() {
        C0405a b9 = C0406b.b(C0846b.class);
        b9.f8842a = "fire-cls";
        b9.a(h.b(g.class));
        b9.a(h.b(e.class));
        b9.a(new h(this.f14316a, 1, 0));
        b9.a(new h(this.f14317b, 1, 0));
        b9.a(new h(this.f14318c, 1, 0));
        b9.a(new h(0, 2, C0870b.class));
        b9.a(new h(0, 2, X3.a.class));
        b9.a(new h(0, 2, L4.a.class));
        b9.f8847f = new C0.a(this, 13);
        b9.c(2);
        return Arrays.asList(new C0406b[]{b9.b(), i0.b("fire-cls", "19.4.4")});
    }
}
