package m1;

import H7.r;
import I0.Y;
import I4.C0093g;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.content.Context;
import c1.G;
import c1.o;
import c1.w;
import com.bumptech.glide.c;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.J1;
import d1.F;
import f8.C0964u;
import java.util.UUID;
import kotlin.jvm.internal.k;
import l1.q;
import y.C1860l;

public final class l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f20526e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w f20527f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q f20528g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ o f20529h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Context f20530i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(w wVar, q qVar, o oVar, Context context, d dVar) {
        super(2, dVar);
        this.f20527f = wVar;
        this.f20528g = qVar;
        this.f20529h = oVar;
        this.f20530i = context;
    }

    public final d d(d dVar, Object obj) {
        return new l(this.f20527f, this.f20528g, this.f20529h, this.f20530i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f20526e;
        w wVar = this.f20527f;
        if (i6 == 0) {
            c.p(obj);
            C1860l a3 = wVar.a();
            this.f20526e = 1;
            obj = F.a(a3, wVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o oVar = (o) obj;
        q qVar = this.f20528g;
        if (oVar != null) {
            int i9 = m.f20531a;
            G.b().getClass();
            UUID uuid = wVar.f9054b.f7950a;
            o oVar2 = this.f20529h;
            I4.w wVar2 = oVar2.f20536a;
            n nVar = new n(oVar2, uuid, oVar, this.f20530i);
            Y y8 = (Y) wVar2.f2683b;
            k.f(y8, "<this>");
            C1860l j = A1.j(new C0093g((Object) y8, (Object) nVar, 5));
            this.f20526e = 2;
            obj = J1.a(j, this);
            if (obj == aVar) {
                return aVar;
            }
            return obj;
        }
        throw new IllegalStateException(A1.c.n(new StringBuilder("Worker was marked important ("), qVar.f20386c, ") but did not provide ForegroundInfo"));
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((l) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
