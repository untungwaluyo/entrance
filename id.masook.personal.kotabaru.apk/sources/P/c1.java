package p;

import android.content.Context;
import android.view.View;
import android.view.Window;
import o.C1475a;

public final class c1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final C1475a f21764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d1 f21765b;

    /* JADX WARNING: type inference failed for: r0v0, types: [o.a, java.lang.Object] */
    public c1(d1 d1Var) {
        this.f21765b = d1Var;
        Context context = d1Var.f21772a.getContext();
        CharSequence charSequence = d1Var.f21779h;
        ? obj = new Object();
        obj.f21005e = 4096;
        obj.f21007g = 4096;
        obj.f21011l = null;
        obj.f21012m = null;
        obj.f21013n = false;
        obj.f21014o = false;
        obj.f21015p = 16;
        obj.f21009i = context;
        obj.f21001a = charSequence;
        this.f21764a = obj;
    }

    public final void onClick(View view) {
        d1 d1Var = this.f21765b;
        Window.Callback callback = d1Var.f21781k;
        if (callback != null && d1Var.f21782l) {
            callback.onMenuItemSelected(0, this.f21764a);
        }
    }
}
