package j6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.view.View;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import id.masook.masookpersonal.ui.MainActivity;
import io.sentry.android.replay.capture.f;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19713e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ MainActivity f19714f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ View f19715g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(MainActivity mainActivity, View view, d dVar) {
        super(2, dVar);
        this.f19714f = mainActivity;
        this.f19715g = view;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f19714f, this.f19715g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19713e;
        if (i6 == 0) {
            c.p(obj);
            this.f19713e = 1;
            if (C0966w.g(1000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        View view = this.f19715g;
        MainActivity mainActivity = this.f19714f;
        mainActivity.runOnUiThread(new f(view, mainActivity, 10));
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
