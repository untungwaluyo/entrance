package I6;

import H7.r;
import K5.h;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class t extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f2761e;

    /* renamed from: f  reason: collision with root package name */
    public int f2762f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ y f2763g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(y yVar, d dVar) {
        super(2, dVar);
        this.f2763g = yVar;
    }

    public final d d(d dVar, Object obj) {
        return new t(this.f2763g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f2762f;
        if (i6 == 0) {
            c.p(obj);
            y yVar = this.f2763g;
            F f10 = yVar.f2793i;
            this.f2761e = f10;
            this.f2762f = 1;
            obj = ((h) yVar.f2786b.f6131c.f3165b).getAllHistoryPresensi(this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f2761e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((t) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
