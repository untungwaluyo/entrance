package x6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import f8.F;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import k8.o;
import m8.e;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f24183e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24184f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Intent f24185g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(DetailCutiActivity detailCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24184f = detailCutiActivity;
        this.f24185g = intent;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f24184f, this.f24185g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f24183e;
        if (i6 == 0) {
            c.p(obj);
            this.f24183e = 1;
            if (C0966w.g(2000, this) == aVar) {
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
        h hVar = new h(this.f24184f, this.f24185g, (d) null);
        this.f24183e = 2;
        if (C0966w.z(dVar, hVar, this) == aVar) {
            return aVar;
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
