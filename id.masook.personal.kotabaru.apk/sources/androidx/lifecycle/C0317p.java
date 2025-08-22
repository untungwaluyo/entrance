package androidx.lifecycle;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import java.util.concurrent.CancellationException;

/* renamed from: androidx.lifecycle.p  reason: case insensitive filesystem */
public final class C0317p extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f7632e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0318q f7633f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0317p(C0318q qVar, d dVar) {
        super(2, dVar);
        this.f7633f = qVar;
    }

    public final d d(d dVar, Object obj) {
        C0317p pVar = new C0317p(this.f7633f, dVar);
        pVar.f7632e = obj;
        return pVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        C0964u uVar = (C0964u) this.f7632e;
        C0318q qVar = this.f7633f;
        C0324x xVar = qVar.f7634a;
        if (xVar.f7642d.compareTo(C0316o.f7627b) >= 0) {
            xVar.a(qVar);
        } else {
            C0966w.f(uVar.n(), (CancellationException) null);
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((C0317p) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
