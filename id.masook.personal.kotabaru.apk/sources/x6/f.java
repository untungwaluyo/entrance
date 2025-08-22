package x6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24176e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Intent f24177f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(DetailCutiActivity detailCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24176e = detailCutiActivity;
        this.f24177f = intent;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f24176e, this.f24177f, dVar);
    }

    public final Object g(Object obj) {
        c.p(obj);
        Intent intent = this.f24177f;
        DetailCutiActivity detailCutiActivity = this.f24176e;
        detailCutiActivity.startActivity(intent);
        detailCutiActivity.finish();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((f) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
