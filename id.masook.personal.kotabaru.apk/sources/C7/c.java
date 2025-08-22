package c7;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.app.Activity;
import f8.C0964u;
import f8.C0966w;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f9176e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Activity f9177f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(Activity activity, d dVar) {
        super(2, dVar);
        this.f9177f = activity;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f9177f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f9176e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            this.f9176e = 1;
            if (C0966w.g(1000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f9177f.finishAffinity();
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
