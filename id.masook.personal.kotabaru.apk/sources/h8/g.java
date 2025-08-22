package h8;

import M7.a;
import N7.c;

public final class g extends c {

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ Object f17167d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ i f17168e;

    /* renamed from: f  reason: collision with root package name */
    public int f17169f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(i iVar, c cVar) {
        super(cVar);
        this.f17168e = iVar;
    }

    public final Object g(Object obj) {
        this.f17167d = obj;
        this.f17169f |= Integer.MIN_VALUE;
        Object E9 = i.E(this.f17168e, this);
        if (E9 == a.f4149a) {
            return E9;
        }
        return new p(E9);
    }
}
