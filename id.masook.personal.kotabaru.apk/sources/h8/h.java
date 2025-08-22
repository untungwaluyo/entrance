package h8;

import M7.a;
import N7.c;

public final class h extends c {

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ Object f17170d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ i f17171e;

    /* renamed from: f  reason: collision with root package name */
    public int f17172f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(i iVar, c cVar) {
        super(cVar);
        this.f17171e = iVar;
    }

    public final Object g(Object obj) {
        this.f17170d = obj;
        this.f17172f |= Integer.MIN_VALUE;
        Object F4 = this.f17171e.F((q) null, 0, 0, this);
        if (F4 == a.f4149a) {
            return F4;
        }
        return new p(F4);
    }
}
