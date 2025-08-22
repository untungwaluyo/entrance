package d;

import A3.u;
import A6.f;
import K5.h;
import P0.e;
import Q0.a;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public class l extends Dialog implements C0322v, z, e {

    /* renamed from: a  reason: collision with root package name */
    public C0324x f15497a;

    /* renamed from: b  reason: collision with root package name */
    public final h f15498b = new h(new a(this, new f(this, 12)), 15);

    /* renamed from: c  reason: collision with root package name */
    public final y f15499c = new y(new u((Object) this, 20));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(Context context, int i6) {
        super(context, i6);
        k.f(context, "context");
    }

    public static void b(l lVar) {
        super.onBackPressed();
    }

    public final h a() {
        return (h) this.f15498b.f3556c;
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k.f(view, "view");
        d();
        super.addContentView(view, layoutParams);
    }

    public final C0324x c() {
        C0324x xVar = this.f15497a;
        if (xVar != null) {
            return xVar;
        }
        C0324x xVar2 = new C0324x(this);
        this.f15497a = xVar2;
        return xVar2;
    }

    public final void d() {
        Window window = getWindow();
        k.c(window);
        View decorView = window.getDecorView();
        k.e(decorView, "window!!.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        k.c(window2);
        View decorView2 = window2.getDecorView();
        k.e(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        k.c(window3);
        View decorView3 = window3.getDecorView();
        k.e(decorView3, "window!!.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    public final C0324x h() {
        return c();
    }

    public final void onBackPressed() {
        this.f15499c.c();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher j = getOnBackInvokedDispatcher();
            k.e(j, "onBackInvokedDispatcher");
            y yVar = this.f15499c;
            yVar.f15531e = j;
            yVar.d(yVar.f15533g);
        }
        this.f15498b.A(bundle);
        c().d(C0315n.ON_CREATE);
    }

    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        k.e(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f15498b.B(onSaveInstanceState);
        return onSaveInstanceState;
    }

    public void onStart() {
        super.onStart();
        c().d(C0315n.ON_RESUME);
    }

    public void onStop() {
        c().d(C0315n.ON_DESTROY);
        this.f15497a = null;
        super.onStop();
    }

    public void setContentView(int i6) {
        d();
        super.setContentView(i6);
    }

    public void setContentView(View view) {
        k.f(view, "view");
        d();
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k.f(view, "view");
        d();
        super.setContentView(view, layoutParams);
    }
}
