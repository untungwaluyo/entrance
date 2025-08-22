package z6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Intent;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.SuccessAjukanActivity;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ FormPengajuanCutiActivity f24703e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(FormPengajuanCutiActivity formPengajuanCutiActivity, d dVar) {
        super(2, dVar);
        this.f24703e = formPengajuanCutiActivity;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f24703e, dVar);
    }

    public final Object g(Object obj) {
        com.bumptech.glide.c.p(obj);
        FormPengajuanCutiActivity formPengajuanCutiActivity = this.f24703e;
        formPengajuanCutiActivity.startActivity(new Intent(formPengajuanCutiActivity, SuccessAjukanActivity.class));
        formPengajuanCutiActivity.finish();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((c) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
