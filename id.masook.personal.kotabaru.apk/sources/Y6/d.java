package y6;

import H7.r;
import M7.a;
import N7.j;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import f8.F;
import id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity;
import k8.o;
import m8.e;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f24537e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ PembatalanCutiActivity f24538f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Intent f24539g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(PembatalanCutiActivity pembatalanCutiActivity, Intent intent, L7.d dVar) {
        super(2, dVar);
        this.f24538f = pembatalanCutiActivity;
        this.f24539g = intent;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f24538f, this.f24539g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f24537e;
        if (i6 == 0) {
            c.p(obj);
            this.f24537e = 1;
            if (C0966w.g(2500, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            return r.f2055a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e eVar = F.f16199a;
        g8.d dVar = o.f20302a;
        c cVar = new c(this.f24538f, this.f24539g, (L7.d) null);
        this.f24537e = 2;
        if (C0966w.z(dVar, cVar, this) == aVar) {
            return aVar;
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
