package com.google.android.gms.internal.measurement;

import I4.w;
import L8.h;
import O2.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class n4 extends C0552h {

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13595c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f13596d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ L1 f13597e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n4(L1 l12, boolean z9, boolean z10) {
        super("log");
        Objects.requireNonNull(l12);
        this.f13597e = l12;
        this.f13595c = z9;
        this.f13596d = z10;
    }

    public final C0582n d(w wVar, List list) {
        int i6;
        a.p("log", 1, list);
        int size = list.size();
        r rVar = C0582n.f13587f0;
        L1 l12 = this.f13597e;
        if (size == 1) {
            ((h) l12.f13275d).G(3, ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0)).b(), Collections.emptyList(), this.f13595c, this.f13596d);
            return rVar;
        }
        int u9 = a.u(((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0)).c().doubleValue());
        if (u9 == 2) {
            i6 = 4;
        } else if (u9 == 3) {
            i6 = 1;
        } else if (u9 == 5) {
            i6 = 5;
        } else if (u9 != 6) {
            i6 = 3;
        } else {
            i6 = 2;
        }
        C0611t tVar = (C0611t) wVar.f2684c;
        String b9 = tVar.c(wVar, (C0582n) list.get(1)).b();
        if (list.size() == 2) {
            ((h) l12.f13275d).G(i6, b9, Collections.emptyList(), this.f13595c, this.f13596d);
            return rVar;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 2; i9 < Math.min(list.size(), 5); i9++) {
            arrayList.add(tVar.c(wVar, (C0582n) list.get(i9)).b());
        }
        ((h) l12.f13275d).G(i6, b9, arrayList, this.f13595c, this.f13596d);
        return rVar;
    }
}
