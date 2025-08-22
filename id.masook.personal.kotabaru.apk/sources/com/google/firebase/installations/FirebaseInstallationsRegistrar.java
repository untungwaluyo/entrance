package com.google.firebase.installations;

import C0.a;
import C4.d;
import C4.e;
import V3.g;
import a4.C0262a;
import a4.b;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.c;
import b4.h;
import b4.p;
import c4.C0457j;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* access modifiers changed from: private */
    public static e lambda$getComponents$0(c cVar) {
        return new d((g) cVar.a(g.class), cVar.c(z4.e.class), (ExecutorService) cVar.e(new p(C0262a.class, ExecutorService.class)), new C0457j((Executor) cVar.e(new p(b.class, Executor.class))));
    }

    public List<C0406b> getComponents() {
        C0405a b9 = C0406b.b(e.class);
        b9.f8842a = LIBRARY_NAME;
        b9.a(h.b(g.class));
        b9.a(new h(0, 1, z4.e.class));
        b9.a(new h(new p(C0262a.class, ExecutorService.class), 1, 0));
        b9.a(new h(new p(b.class, Executor.class), 1, 0));
        b9.f8847f = new C4.g(0);
        C0406b b10 = b9.b();
        z4.d dVar = new z4.d(0);
        C0405a b11 = C0406b.b(z4.d.class);
        b11.f8846e = 1;
        b11.f8847f = new a(dVar, 12);
        return Arrays.asList(new C0406b[]{b10, b11.b(), i0.b(LIBRARY_NAME, "18.0.0")});
    }
}
