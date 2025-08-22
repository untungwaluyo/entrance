package d1;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.os.Build;
import c1.G;
import c1.w;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import kotlin.jvm.internal.k;
import l1.q;
import m1.l;
import m1.m;
import m1.o;
import y.C1860l;

public final class D extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15561e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ E f15562f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w f15563g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ o f15564h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public D(E e9, w wVar, o oVar, d dVar) {
        super(2, dVar);
        this.f15562f = e9;
        this.f15563g = wVar;
        this.f15564h = oVar;
    }

    public final d d(d dVar, Object obj) {
        return new D(this.f15562f, this.f15563g, this.f15564h, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f15561e;
        E e9 = this.f15562f;
        w wVar = this.f15563g;
        if (i6 == 0) {
            c.p(obj);
            q qVar = e9.f15565a;
            I4.w wVar2 = e9.f15568d;
            this.f15561e = 1;
            int i9 = m.f20531a;
            boolean z9 = qVar.f20399q;
            Object obj2 = r.f2055a;
            if (z9 && Build.VERSION.SDK_INT < 31) {
                H2.m mVar = (H2.m) wVar2.f2686e;
                k.e(mVar, "taskExecutor.mainThreadExecutor");
                Object z10 = C0966w.z(C0966w.j(mVar), new l(wVar, qVar, this.f15564h, e9.f15566b, (d) null), this);
                if (z10 == aVar) {
                    obj2 = z10;
                }
            }
            if (obj2 == aVar) {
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
        int i10 = F.f15577a;
        G.b().getClass();
        C1860l b9 = wVar.b();
        this.f15561e = 2;
        obj = F.a(b9, wVar, this);
        if (obj == aVar) {
            return aVar;
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((D) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
