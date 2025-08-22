package I6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class x extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f2781e;

    /* renamed from: f  reason: collision with root package name */
    public int f2782f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ y f2783g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f2784h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f2785i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(y yVar, String str, String str2, String str3, d dVar) {
        super(2, dVar);
        this.f2783g = yVar;
        this.f2784h = str;
        this.f2785i = str2;
        this.j = str3;
    }

    public final d d(d dVar, Object obj) {
        return new x(this.f2783g, this.f2784h, this.f2785i, this.j, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f2782f;
        if (i6 == 0) {
            c.p(obj);
            y yVar = this.f2783g;
            F f10 = yVar.f2787c;
            this.f2781e = f10;
            this.f2782f = 1;
            obj = yVar.f2786b.b(this.f2784h, this.f2785i, this.j, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f2781e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((x) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
