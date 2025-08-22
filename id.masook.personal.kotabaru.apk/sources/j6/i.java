package j6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import id.masook.masookpersonal.ui.MainActivity;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19718e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19719f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(MainActivity mainActivity, d dVar) {
        super(2, dVar);
        this.f19719f = mainActivity;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f19719f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19718e;
        if (i6 == 0) {
            c.p(obj);
            this.f19718e = 1;
            if (C0966w.g(1000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MainActivity mainActivity = this.f19719f;
        mainActivity.runOnUiThread(new h(mainActivity, 0));
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
