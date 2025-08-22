package x6;

import H7.r;
import L7.d;
import V7.p;
import android.content.Intent;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24186e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Intent f24187f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(DetailCutiActivity detailCutiActivity, Intent intent, d dVar) {
        super(2, dVar);
        this.f24186e = detailCutiActivity;
        this.f24187f = intent;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f24186e, this.f24187f, dVar);
    }

    public final Object g(Object obj) {
        c.p(obj);
        Intent intent = this.f24187f;
        DetailCutiActivity detailCutiActivity = this.f24186e;
        detailCutiActivity.startActivity(intent);
        detailCutiActivity.finish();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        r rVar = r.f2055a;
        ((j) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
