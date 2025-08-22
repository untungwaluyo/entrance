package androidx.lifecycle;

import kotlin.jvm.internal.k;

/* renamed from: androidx.lifecycle.w  reason: case insensitive filesystem */
public final class C0323w {

    /* renamed from: a  reason: collision with root package name */
    public C0316o f7637a;

    /* renamed from: b  reason: collision with root package name */
    public C0320t f7638b;

    public final void a(C0322v vVar, C0315n nVar) {
        C0316o a3 = nVar.a();
        C0316o oVar = this.f7637a;
        k.f(oVar, "state1");
        if (a3.compareTo(oVar) < 0) {
            oVar = a3;
        }
        this.f7637a = oVar;
        this.f7638b.a(vVar, nVar);
        this.f7637a = a3;
    }
}
