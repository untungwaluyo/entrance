package com.bumptech.glide;

import A1.c;
import G7.a;
import L8.h;
import T3.j;
import T3.m;
import com.google.android.gms.internal.measurement.C0540e2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import w5.C1828a;
import w5.C1829b;

public final class f implements C1829b {

    /* renamed from: a  reason: collision with root package name */
    public final Map f9242a;

    public f(h hVar) {
        this.f9242a = Collections.unmodifiableMap(new HashMap((HashMap) hVar.f3856b));
    }

    public void a(Object obj) {
        String str;
        String name = obj.getClass().getName();
        Map map = this.f9242a;
        a aVar = (a) map.get(name);
        if (aVar == null) {
            ArrayList arrayList = new ArrayList();
            for (Class cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                if (map.containsKey(cls.getCanonicalName())) {
                    arrayList.add(cls.getCanonicalName());
                }
            }
            if (arrayList.isEmpty()) {
                str = c.k("No injector factory bound for Class<", obj.getClass().getCanonicalName(), ">");
            } else {
                str = String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", new Object[]{obj.getClass().getCanonicalName(), arrayList});
            }
            throw new IllegalArgumentException(str);
        }
        C1828a aVar2 = (C1828a) aVar.get();
        try {
            aVar2.a(obj).a(obj);
        } catch (ClassCastException e9) {
            String canonicalName = aVar2.getClass().getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            throw new RuntimeException(canonicalName + " does not implement AndroidInjector.Factory<" + canonicalName2 + ">", e9);
        }
    }

    public f(m mVar) {
        Map map = m.f5477g;
        if (!mVar.isEmpty()) {
            LinkedHashMap u9 = C0540e2.u(mVar.f5483f);
            u9.putAll(map);
            j<Map.Entry> jVar = mVar.f5478a;
            if (jVar == null) {
                jVar = new j(mVar, mVar.f5482e, mVar.f5483f);
                mVar.f5478a = jVar;
            }
            for (Map.Entry entry : jVar) {
                u9.put(((Class) entry.getKey()).getName(), entry.getValue());
            }
            map = Collections.unmodifiableMap(u9);
        }
        this.f9242a = map;
    }
}
