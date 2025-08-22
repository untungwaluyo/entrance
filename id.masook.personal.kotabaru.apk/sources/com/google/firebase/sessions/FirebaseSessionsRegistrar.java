package com.google.firebase.sessions;

import C4.e;
import L7.i;
import M4.C0127i;
import M4.C0131m;
import M4.C0134p;
import M4.C0136s;
import M4.C0137t;
import M4.C0140w;
import M4.C0141x;
import M4.C0142y;
import M4.M;
import M4.V;
import M4.X;
import P4.a;
import V3.g;
import a4.C0262a;
import a4.b;
import android.content.Context;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.c;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import f8.r;
import java.util.List;
import kotlin.jvm.internal.k;
import m2.f;

public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final C0141x Companion = new Object();
    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    @Deprecated
    public static final String TAG = "FirebaseSessions";
    /* access modifiers changed from: private */
    public static final p appContext = p.a(Context.class);
    /* access modifiers changed from: private */
    public static final p backgroundDispatcher;
    /* access modifiers changed from: private */
    public static final p blockingDispatcher;
    /* access modifiers changed from: private */
    public static final p firebaseApp = p.a(g.class);
    /* access modifiers changed from: private */
    public static final p firebaseInstallationsApi = p.a(e.class);
    /* access modifiers changed from: private */
    public static final p firebaseSessionsComponent = p.a(C0136s.class);
    /* access modifiers changed from: private */
    public static final p transportFactory = p.a(f.class);

    /* JADX WARNING: type inference failed for: r0v0, types: [M4.x, java.lang.Object] */
    static {
        Class<r> cls = r.class;
        backgroundDispatcher = new p(C0262a.class, cls);
        blockingDispatcher = new p(b.class, cls);
        try {
            int i6 = C0140w.f4114a;
        } catch (NoClassDefFoundError unused) {
        }
    }

    /* access modifiers changed from: private */
    public static final C0134p getComponents$lambda$0(c cVar) {
        return (C0134p) ((C0127i) ((C0136s) cVar.e(firebaseSessionsComponent))).f4080i.get();
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [M4.i, java.lang.Object, M4.s] */
    /* access modifiers changed from: private */
    public static final C0136s getComponents$lambda$1(c cVar) {
        Object e9 = cVar.e(appContext);
        k.e(e9, "container[appContext]");
        Object e10 = cVar.e(backgroundDispatcher);
        k.e(e10, "container[backgroundDispatcher]");
        Object e11 = cVar.e(blockingDispatcher);
        k.e(e11, "container[blockingDispatcher]");
        i iVar = (i) e11;
        Object e12 = cVar.e(firebaseApp);
        k.e(e12, "container[firebaseApp]");
        Object e13 = cVar.e(firebaseInstallationsApi);
        k.e(e13, "container[firebaseInstallationsApi]");
        B4.b f9 = cVar.f(transportFactory);
        k.e(f9, "container.getProvider(transportFactory)");
        ? obj = new Object();
        obj.f4072a = P4.c.a((g) e12);
        P4.c a3 = P4.c.a((Context) e9);
        obj.f4073b = a3;
        obj.f4074c = a.a(new C0131m(a3, 5));
        obj.f4075d = P4.c.a((i) e10);
        obj.f4076e = P4.c.a((e) e13);
        G7.a a7 = a.a(new C0131m(obj.f4072a, 1));
        obj.f4077f = a7;
        obj.f4078g = a.a(new M(a7, obj.f4075d));
        obj.f4079h = a.a(new X(obj.f4074c, a.a(new V(obj.f4075d, obj.f4076e, obj.f4077f, obj.f4078g, a.a(new C0131m(a.a(new C0131m(obj.f4073b, 2)), 6)), 1)), 1));
        obj.f4080i = a.a(new C0142y(obj.f4072a, obj.f4079h, obj.f4075d, a.a(new C0131m(obj.f4073b, 4))));
        obj.j = a.a(new M(obj.f4075d, a.a(new C0131m(obj.f4073b, 3))));
        obj.f4081k = a.a(new V(obj.f4072a, obj.f4076e, obj.f4079h, a.a(new C0131m(P4.c.a(f9), 0)), obj.f4075d, 0));
        obj.f4082l = a.a(C0137t.f4109a);
        obj.f4083m = a.a(new X(obj.f4082l, a.a(C0137t.f4110b), 0));
        return obj;
    }

    public List<C0406b> getComponents() {
        C0405a b9 = C0406b.b(C0134p.class);
        b9.f8842a = LIBRARY_NAME;
        b9.a(h.a(firebaseSessionsComponent));
        b9.f8847f = new C4.g(8);
        b9.c(2);
        C0406b b10 = b9.b();
        C0405a b11 = C0406b.b(C0136s.class);
        b11.f8842a = "fire-sessions-component";
        b11.a(h.a(appContext));
        b11.a(h.a(backgroundDispatcher));
        b11.a(h.a(blockingDispatcher));
        b11.a(h.a(firebaseApp));
        b11.a(h.a(firebaseInstallationsApi));
        b11.a(new h(transportFactory, 1, 1));
        b11.f8847f = new C4.g(9);
        return V3.b.G(b10, b11.b(), i0.b(LIBRARY_NAME, "2.1.2"));
    }
}
