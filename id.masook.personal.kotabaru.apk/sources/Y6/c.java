package y6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Intent;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ PembatalanCutiActivity f24535e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Intent f24536f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(PembatalanCutiActivity pembatalanCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24535e = pembatalanCutiActivity;
        this.f24536f = intent;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f24535e, this.f24536f, dVar);
    }

    public final Object g(Object obj) {
        com.bumptech.glide.c.p(obj);
        Intent intent = this.f24536f;
        PembatalanCutiActivity pembatalanCutiActivity = this.f24535e;
        pembatalanCutiActivity.startActivity(intent);
        pembatalanCutiActivity.finish();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((c) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
