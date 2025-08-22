package I6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V5.h;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class u extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f2764e;

    /* renamed from: f  reason: collision with root package name */
    public int f2765f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ y f2766g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f2767h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f2768i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f2769k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f2770l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ String f2771m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ String f2772n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ String f2773o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(y yVar, int i6, String str, String str2, String str3, String str4, String str5, String str6, String str7, d dVar) {
        super(2, dVar);
        this.f2766g = yVar;
        this.f2767h = i6;
        this.f2768i = str;
        this.j = str2;
        this.f2769k = str3;
        this.f2770l = str4;
        this.f2771m = str5;
        this.f2772n = str6;
        this.f2773o = str7;
    }

    public final d d(d dVar, Object obj) {
        return new u(this.f2766g, this.f2767h, this.f2768i, this.j, this.f2769k, this.f2770l, this.f2771m, this.f2772n, this.f2773o, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f2765f;
        if (i6 == 0) {
            c.p(obj);
            y yVar = this.f2766g;
            F f10 = yVar.f2798o;
            this.f2764e = f10;
            this.f2765f = 1;
            h hVar = yVar.f2786b;
            hVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new V5.c(hVar, this.f2767h, this.f2768i, this.j, this.f2769k, this.f2770l, this.f2771m, this.f2772n, this.f2773o, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f2764e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((u) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
