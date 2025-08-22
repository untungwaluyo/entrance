package z6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ FormPengajuanCutiActivity f24706e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Intent f24707f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(FormPengajuanCutiActivity formPengajuanCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24706e = formPengajuanCutiActivity;
        this.f24707f = intent;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f24706e, this.f24707f, dVar);
    }

    public final Object g(Object obj) {
        c.p(obj);
        Intent intent = this.f24707f;
        FormPengajuanCutiActivity formPengajuanCutiActivity = this.f24706e;
        formPengajuanCutiActivity.startActivity(intent);
        formPengajuanCutiActivity.finishAffinity();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((e) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
