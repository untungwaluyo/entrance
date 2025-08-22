package B5;

import V7.l;
import android.app.AlertDialog;
import android.content.Context;
import kotlin.jvm.internal.k;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final AlertDialog.Builder f415a;

    public c(Context context) {
        k.f(context, "ctx");
        this.f415a = new AlertDialog.Builder(context);
    }

    public final void a(String str, l lVar) {
        this.f415a.setNegativeButton(str, new a(lVar, 2));
    }

    public final void b(l lVar) {
        this.f415a.setPositiveButton(17039370, new a(lVar, 0));
    }

    public final void c(String str, l lVar) {
        this.f415a.setPositiveButton(str, new a(lVar, 1));
    }

    public final void d() {
        this.f415a.setCancelable(false);
    }

    public final AlertDialog e() {
        AlertDialog show = this.f415a.show();
        k.e(show, "show(...)");
        return show;
    }
}
