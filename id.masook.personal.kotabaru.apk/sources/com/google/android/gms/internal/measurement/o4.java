package com.google.android.gms.internal.measurement;

import I4.w;
import O2.a;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

public final class o4 extends C0552h {

    /* renamed from: c  reason: collision with root package name */
    public final C0624v2 f13604c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f13605d = new HashMap();

    public o4(C0624v2 v2Var) {
        super("require");
        this.f13604c = v2Var;
    }

    public final C0582n d(w wVar, List list) {
        C0582n nVar;
        a.o("require", 1, list);
        String b9 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0)).b();
        HashMap hashMap = this.f13605d;
        if (hashMap.containsKey(b9)) {
            return (C0582n) hashMap.get(b9);
        }
        HashMap hashMap2 = (HashMap) this.f13604c.f13659a;
        if (hashMap2.containsKey(b9)) {
            try {
                nVar = (C0582n) ((Callable) hashMap2.get(b9)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(b9)));
            }
        } else {
            nVar = C0582n.f13587f0;
        }
        if (nVar instanceof C0552h) {
            hashMap.put(b9, (C0552h) nVar);
        }
        return nVar;
    }
}
