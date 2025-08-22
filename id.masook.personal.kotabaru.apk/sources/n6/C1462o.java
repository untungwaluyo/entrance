package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.l;
import com.bumptech.glide.c;
import f8.C0964u;
import java.util.ArrayList;

/* renamed from: n6.o  reason: case insensitive filesystem */
public final class C1462o extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f20910e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1465r f20911f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f20912g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f20913h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ArrayList f20914i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1462o(C1465r rVar, String str, int i6, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.f20911f = rVar;
        this.f20912g = str;
        this.f20913h = i6;
        this.f20914i = arrayList;
    }

    public final d d(d dVar, Object obj) {
        return new C1462o(this.f20911f, this.f20912g, this.f20913h, this.f20914i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f20910e;
        if (i6 == 0) {
            c.p(obj);
            l lVar = this.f20911f.f20922b;
            this.f20910e = 1;
            if (lVar.e(this.f20912g, this.f20913h, this.f20914i, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1462o) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
