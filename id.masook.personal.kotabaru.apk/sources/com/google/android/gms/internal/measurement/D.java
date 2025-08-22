package com.google.android.gms.internal.measurement;

import C.c;
import I4.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final w f13213a;

    /* renamed from: b  reason: collision with root package name */
    public w f13214b;

    /* renamed from: c  reason: collision with root package name */
    public final c f13215c = new c(24);

    /* renamed from: d  reason: collision with root package name */
    public final C0611t f13216d = new C0611t(3);

    public D() {
        w wVar = new w(11);
        this.f13213a = wVar;
        this.f13214b = ((w) wVar.f2684c).D();
        C0517a aVar = new C0517a(this, 1);
        C0624v2 v2Var = (C0624v2) wVar.f2686e;
        ((HashMap) v2Var.f13659a).put("internal.registerCallback", aVar);
        ((HashMap) v2Var.f13659a).put("internal.eventLogger", new C0517a(this, 0));
    }

    public final boolean a(C0522b bVar) {
        c cVar = this.f13215c;
        try {
            cVar.f464c = bVar;
            cVar.f465d = bVar.clone();
            ((ArrayList) cVar.f463b).clear();
            ((w) this.f13213a.f2685d).F("runtime.counter", new C0547g(Double.valueOf(0.0d)));
            this.f13216d.d(this.f13214b.D(), cVar);
            if (!((C0522b) cVar.f465d).equals((C0522b) cVar.f464c) || !((ArrayList) cVar.f463b).isEmpty()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    public final void b(C0628w1 w1Var) {
        C0552h hVar;
        try {
            w wVar = this.f13213a;
            this.f13214b = ((w) wVar.f2684c).D();
            if (!(wVar.z(this.f13214b, (C0633x1[]) w1Var.p().toArray(new C0633x1[0])) instanceof C0542f)) {
                for (C0623v1 v1Var : w1Var.q().p()) {
                    List q5 = v1Var.q();
                    String p5 = v1Var.p();
                    Iterator it = q5.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C0582n z9 = wVar.z(this.f13214b, (C0633x1) it.next());
                            if (z9 instanceof C0567k) {
                                w wVar2 = this.f13214b;
                                if (!wVar2.E(p5)) {
                                    hVar = null;
                                } else {
                                    C0582n H8 = wVar2.H(p5);
                                    if (H8 instanceof C0552h) {
                                        hVar = (C0552h) H8;
                                    } else {
                                        throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(p5)));
                                    }
                                }
                                if (hVar != null) {
                                    hVar.d(this.f13214b, Collections.singletonList(z9));
                                } else {
                                    throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(p5)));
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid rule definition");
                            }
                        }
                    }
                }
                return;
            }
            throw new IllegalStateException("Program loading failed");
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }
}
