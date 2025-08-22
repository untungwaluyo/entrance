package p;

import android.content.Context;
import android.view.View;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import o.C;
import o.k;
import o.s;
import o.u;

/* renamed from: p.f  reason: case insensitive filesystem */
public final class C1523f extends u {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ int f21786l = 0;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ C1533k f21787m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1523f(C1533k kVar, Context context, k kVar2, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, kVar2, true);
        this.f21787m = kVar;
        this.f21127f = 8388613;
        C1096w wVar = kVar.x;
        this.f21129h = wVar;
        s sVar = this.f21130i;
        if (sVar != null) {
            sVar.h(wVar);
        }
    }

    public final void c() {
        switch (this.f21786l) {
            case 0:
                C1533k kVar = this.f21787m;
                kVar.f21842u = null;
                kVar.f21845y = 0;
                super.c();
                return;
            default:
                C1533k kVar2 = this.f21787m;
                k kVar3 = kVar2.f21825c;
                if (kVar3 != null) {
                    kVar3.c(true);
                }
                kVar2.f21841t = null;
                super.c();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1523f(C1533k kVar, Context context, C c9, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, c9, false);
        this.f21787m = kVar;
        if (!c9.f20999A.f()) {
            View view2 = kVar.j;
            this.f21126e = view2 == null ? (View) kVar.f21830h : view2;
        }
        C1096w wVar = kVar.x;
        this.f21129h = wVar;
        s sVar = this.f21130i;
        if (sVar != null) {
            sVar.h(wVar);
        }
    }
}
