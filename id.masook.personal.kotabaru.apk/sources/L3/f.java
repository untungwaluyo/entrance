package l3;

import androidx.appcompat.widget.ActionMenuView;
import c1.G;
import com.google.android.material.bottomappbar.BottomAppBar;
import d1.C0836c;
import d1.E;
import d1.i;
import kotlin.jvm.internal.k;

public final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20426a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f20427b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20428c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f20429d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f20430e;

    public f(C0836c cVar, i iVar, boolean z9, int i6) {
        k.f(cVar, "processor");
        k.f(iVar, "token");
        this.f20429d = cVar;
        this.f20430e = iVar;
        this.f20427b = z9;
        this.f20428c = i6;
    }

    public final void run() {
        E b9;
        switch (this.f20426a) {
            case 0:
                int i6 = this.f20428c;
                boolean z9 = this.f20427b;
                ActionMenuView actionMenuView = (ActionMenuView) this.f20429d;
                actionMenuView.setTranslationX((float) ((BottomAppBar) this.f20430e).E(actionMenuView, i6, z9));
                return;
            default:
                if (this.f20427b) {
                    C0836c cVar = (C0836c) this.f20429d;
                    int i9 = this.f20428c;
                    cVar.getClass();
                    String str = ((i) this.f20430e).f15610a.f20361a;
                    synchronized (cVar.f15597k) {
                        b9 = cVar.b(str);
                    }
                    C0836c.e(b9, i9);
                } else {
                    ((C0836c) this.f20429d).i((i) this.f20430e, this.f20428c);
                }
                G b10 = G.b();
                G.c("StopWorkRunnable");
                String str2 = ((i) this.f20430e).f15610a.f20361a;
                b10.getClass();
                return;
        }
    }

    public f(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i6, boolean z9) {
        this.f20430e = bottomAppBar;
        this.f20429d = actionMenuView;
        this.f20428c = i6;
        this.f20427b = z9;
    }
}
