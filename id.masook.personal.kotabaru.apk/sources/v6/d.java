package V6;

import H7.r;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import id.masook.masookpersonal.ui.webview.WebviewActivity;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6148e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ WebviewActivity f6149f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(WebviewActivity webviewActivity, L7.d dVar) {
        super(2, dVar);
        this.f6149f = webviewActivity;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f6149f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f6148e;
        if (i6 == 0) {
            c.p(obj);
            this.f6148e = 1;
            if (C0966w.g(500, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        WebviewActivity webviewActivity = this.f6149f;
        webviewActivity.runOnUiThread(new c(webviewActivity, 0));
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
