package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.m  reason: case insensitive filesystem */
public final class C0577m extends C0552h {

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f13583c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f13584d;

    /* renamed from: e  reason: collision with root package name */
    public final w f13585e;

    public C0577m(C0577m mVar) {
        super(mVar.f13546a);
        ArrayList arrayList = new ArrayList(mVar.f13583c.size());
        this.f13583c = arrayList;
        arrayList.addAll(mVar.f13583c);
        ArrayList arrayList2 = new ArrayList(mVar.f13584d.size());
        this.f13584d = arrayList2;
        arrayList2.addAll(mVar.f13584d);
        this.f13585e = mVar.f13585e;
    }

    public final C0582n d(w wVar, List list) {
        r rVar;
        w D9 = this.f13585e.D();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f13583c;
            int size = arrayList.size();
            rVar = C0582n.f13587f0;
            if (i6 >= size) {
                break;
            }
            if (i6 < list.size()) {
                D9.G((String) arrayList.get(i6), ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(i6)));
            } else {
                D9.G((String) arrayList.get(i6), rVar);
            }
            i6++;
        }
        Iterator it = this.f13584d.iterator();
        while (it.hasNext()) {
            C0582n nVar = (C0582n) it.next();
            C0611t tVar = (C0611t) D9.f2684c;
            C0582n c9 = tVar.c(D9, nVar);
            if (c9 instanceof C0587o) {
                c9 = tVar.c(D9, nVar);
            }
            if (c9 instanceof C0542f) {
                return ((C0542f) c9).f13529a;
            }
        }
        return rVar;
    }

    public final C0582n k() {
        return new C0577m(this);
    }

    public C0577m(String str, ArrayList arrayList, List list, w wVar) {
        super(str);
        this.f13583c = new ArrayList();
        this.f13585e = wVar;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f13583c.add(((C0582n) it.next()).b());
            }
        }
        this.f13584d = new ArrayList(list);
    }
}
