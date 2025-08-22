package s0;

import I.J;
import I.K;
import K.g;
import K.h;
import P0.e;
import V.C0200j;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import d.z;

public final class s extends u implements g, h, J, K, b0, z, f.h, e, I, C0200j {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentActivity f23115a;

    /* renamed from: b  reason: collision with root package name */
    public final FragmentActivity f23116b;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f23117c;

    /* renamed from: d  reason: collision with root package name */
    public final C1690F f23118d = new C1689E();

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f23119e;

    /* JADX WARNING: type inference failed for: r1v0, types: [s0.F, s0.E] */
    public s(FragmentActivity fragmentActivity) {
        this.f23119e = fragmentActivity;
        Handler handler = new Handler();
        this.f23115a = fragmentActivity;
        this.f23116b = fragmentActivity;
        this.f23117c = handler;
    }

    public final K5.h a() {
        return (K5.h) this.f23119e.f6827d.f3556c;
    }

    public final View c(int i6) {
        return this.f23119e.findViewById(i6);
    }

    public final boolean d() {
        Window window = this.f23119e.getWindow();
        if (window == null || window.peekDecorView() == null) {
            return false;
        }
        return true;
    }

    public final a0 f() {
        return this.f23119e.f();
    }

    public final C0324x h() {
        return this.f23119e.f7542u;
    }

    public final void b() {
    }
}
