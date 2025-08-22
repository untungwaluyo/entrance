package n8;

import H7.r;
import K5.d;
import L7.i;
import V7.q;
import f8.C0950f;
import f8.C0951g;
import f8.C0952h;
import f8.s0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.s;
import k8.u;

/* renamed from: n8.c  reason: case insensitive filesystem */
public final class C1471c implements C0950f, s0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0952h f20961a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1472d f20962b;

    public C1471c(C1472d dVar, C0952h hVar) {
        this.f20962b = dVar;
        this.f20961a = hVar;
    }

    public final void a(s sVar, int i6) {
        this.f20961a.a(sVar, i6);
    }

    public final i getContext() {
        return this.f20961a.f16248e;
    }

    public final void h(Object obj) {
        this.f20961a.h(obj);
    }

    public final u l(Object obj, q qVar) {
        C1472d dVar = this.f20962b;
        C1470b bVar = new C1470b(dVar, this);
        u l5 = this.f20961a.l((r) obj, bVar);
        if (l5 != null) {
            C1472d.f20963h.set(dVar, (Object) null);
        }
        return l5;
    }

    public final void q(Object obj, q qVar) {
        r rVar = r.f2055a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1472d.f20963h;
        C1472d dVar = this.f20962b;
        atomicReferenceFieldUpdater.set(dVar, (Object) null);
        d dVar2 = new d(dVar, this, 12);
        C0952h hVar = this.f20961a;
        hVar.C(rVar, hVar.f16197c, new C0951g(dVar2, 0));
    }

    public final void s(Object obj) {
        this.f20961a.s(obj);
    }
}
