package com.google.android.material.datepicker;

import U.b;
import java.util.Iterator;
import s0.C1709q;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13986a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1709q f13987b;

    public /* synthetic */ o(int i6, C1709q qVar) {
        this.f13986a = i6;
        this.f13987b = qVar;
    }

    public final void a() {
        switch (this.f13986a) {
            case 0:
                ((q) this.f13987b).Z0.setEnabled(false);
                return;
            default:
                Iterator it = ((r) this.f13987b).f14046V.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).a();
                }
                return;
        }
    }

    public final void b(b bVar) {
        switch (this.f13986a) {
            case 0:
                q qVar = (q) this.f13987b;
                qVar.m0(qVar.h0());
                qVar.Z0.setEnabled(qVar.g0().d());
                return;
            default:
                Iterator it = ((r) this.f13987b).f14046V.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).b(bVar);
                }
                return;
        }
    }
}
