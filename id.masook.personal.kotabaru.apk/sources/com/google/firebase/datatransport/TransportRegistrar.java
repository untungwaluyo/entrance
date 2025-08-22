package com.google.firebase.datatransport;

import android.content.Context;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import l4.C1398a;
import m2.f;
import s4.C1718a;
import s4.C1719b;

public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public List<C0406b> getComponents() {
        Class<f> cls = f.class;
        C0405a b9 = C0406b.b(cls);
        b9.f8842a = LIBRARY_NAME;
        Class<Context> cls2 = Context.class;
        b9.a(h.b(cls2));
        b9.f8847f = new C1398a(6);
        C0406b b10 = b9.b();
        C0405a a3 = C0406b.a(new p(C1718a.class, cls));
        a3.a(h.b(cls2));
        a3.f8847f = new C1398a(7);
        C0406b b11 = a3.b();
        C0405a a7 = C0406b.a(new p(C1719b.class, cls));
        a7.a(h.b(cls2));
        a7.f8847f = new C1398a(8);
        return Arrays.asList(new C0406b[]{b10, b11, a7.b(), i0.b(LIBRARY_NAME, "19.0.0")});
    }
}
