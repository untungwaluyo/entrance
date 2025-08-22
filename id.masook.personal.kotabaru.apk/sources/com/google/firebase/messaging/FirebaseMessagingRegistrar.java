package com.google.firebase.messaging;

import A4.a;
import C4.e;
import I4.q;
import K4.b;
import V3.g;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.c;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import s4.C1719b;
import y4.C1884c;
import z4.f;

public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p pVar, c cVar) {
        g gVar = (g) cVar.a(g.class);
        if (cVar.a(a.class) == null) {
            return new FirebaseMessaging(gVar, cVar.c(b.class), cVar.c(f.class), (e) cVar.a(e.class), cVar.f(pVar), (C1884c) cVar.a(C1884c.class));
        }
        throw new ClassCastException();
    }

    public List<C0406b> getComponents() {
        p pVar = new p(C1719b.class, m2.f.class);
        C0405a b9 = C0406b.b(FirebaseMessaging.class);
        b9.f8842a = LIBRARY_NAME;
        b9.a(h.b(g.class));
        b9.a(new h(0, 0, a.class));
        b9.a(new h(0, 1, b.class));
        b9.a(new h(0, 1, f.class));
        b9.a(h.b(e.class));
        b9.a(new h(pVar, 0, 1));
        b9.a(h.b(C1884c.class));
        b9.f8847f = new q(pVar, 0);
        b9.c(1);
        return Arrays.asList(new C0406b[]{b9.b(), i0.b(LIBRARY_NAME, "24.1.2")});
    }
}
