package com.google.firebase;

import C4.g;
import I4.q;
import K4.a;
import K4.b;
import a4.C0262a;
import android.content.Context;
import android.os.Build;
import androidx.datastore.preferences.protobuf.i0;
import b4.C0405a;
import b4.C0406b;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import z4.c;
import z4.d;
import z4.e;
import z4.f;

public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        Class<b> cls = b.class;
        C0405a b9 = C0406b.b(cls);
        b9.a(new h(2, 0, a.class));
        b9.f8847f = new g(6);
        arrayList.add(b9.b());
        p pVar = new p(C0262a.class, Executor.class);
        C0405a aVar = new C0405a(c.class, new Class[]{e.class, f.class});
        aVar.a(h.b(Context.class));
        aVar.a(h.b(V3.g.class));
        aVar.a(new h(2, 0, d.class));
        aVar.a(new h(1, 1, (Class) cls));
        aVar.a(new h(pVar, 1, 0));
        aVar.f8847f = new q(pVar, 1);
        arrayList.add(aVar.b());
        arrayList.add(i0.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(i0.b("fire-core", "21.0.0"));
        arrayList.add(i0.b("device-name", a(Build.PRODUCT)));
        arrayList.add(i0.b("device-model", a(Build.DEVICE)));
        arrayList.add(i0.b("device-brand", a(Build.BRAND)));
        arrayList.add(i0.i("android-target-sdk", new g(22)));
        arrayList.add(i0.i("android-min-sdk", new g(23)));
        arrayList.add(i0.i("android-platform", new g(24)));
        arrayList.add(i0.i("android-installer", new g(25)));
        try {
            H7.c.f2044b.getClass();
            str = "2.2.0";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(i0.b("kotlin", str));
        }
        return arrayList;
    }
}
