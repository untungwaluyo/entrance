package x6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24181e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Intent f24182f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(DetailCutiActivity detailCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24181e = detailCutiActivity;
        this.f24182f = intent;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f24181e, this.f24182f, dVar);
    }

    public final Object g(Object obj) {
        c.p(obj);
        Intent intent = this.f24182f;
        DetailCutiActivity detailCutiActivity = this.f24181e;
        detailCutiActivity.startActivity(intent);
        detailCutiActivity.finish();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((h) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
