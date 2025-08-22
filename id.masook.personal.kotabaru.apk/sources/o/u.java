package o;

import android.content.Context;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;

public class u {

    /* renamed from: a  reason: collision with root package name */
    public final Context f21122a;

    /* renamed from: b  reason: collision with root package name */
    public final k f21123b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f21124c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21125d;

    /* renamed from: e  reason: collision with root package name */
    public View f21126e;

    /* renamed from: f  reason: collision with root package name */
    public int f21127f = 8388611;

    /* renamed from: g  reason: collision with root package name */
    public boolean f21128g;

    /* renamed from: h  reason: collision with root package name */
    public v f21129h;

    /* renamed from: i  reason: collision with root package name */
    public s f21130i;
    public t j;

    /* renamed from: k  reason: collision with root package name */
    public final t f21131k = new t(this);

    public u(int i6, Context context, View view, k kVar, boolean z9) {
        this.f21122a = context;
        this.f21123b = kVar;
        this.f21126e = view;
        this.f21124c = z9;
        this.f21125d = i6;
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [o.e] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o.s a() {
        /*
            r11 = this;
            o.s r0 = r11.f21130i
            if (r0 != 0) goto L_0x006b
            java.lang.String r0 = "window"
            android.content.Context r1 = r11.f21122a
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r2 = new android.graphics.Point
            r2.<init>()
            r0.getRealSize(r2)
            int r0 = r2.x
            int r2 = r2.y
            int r0 = java.lang.Math.min(r0, r2)
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131100330(0x7f0602aa, float:1.7813038E38)
            int r2 = r2.getDimensionPixelSize(r3)
            if (r0 < r2) goto L_0x003b
            o.e r0 = new o.e
            android.view.View r2 = r11.f21126e
            int r3 = r11.f21125d
            boolean r4 = r11.f21124c
            r0.<init>(r1, r2, r3, r4)
            goto L_0x004b
        L_0x003b:
            o.B r0 = new o.B
            android.view.View r8 = r11.f21126e
            android.content.Context r7 = r11.f21122a
            boolean r10 = r11.f21124c
            o.k r9 = r11.f21123b
            int r6 = r11.f21125d
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10)
        L_0x004b:
            o.k r1 = r11.f21123b
            r0.n(r1)
            o.t r1 = r11.f21131k
            r0.t(r1)
            android.view.View r1 = r11.f21126e
            r0.p(r1)
            o.v r1 = r11.f21129h
            r0.h(r1)
            boolean r1 = r11.f21128g
            r0.q(r1)
            int r1 = r11.f21127f
            r0.r(r1)
            r11.f21130i = r0
        L_0x006b:
            o.s r0 = r11.f21130i
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.u.a():o.s");
    }

    public final boolean b() {
        s sVar = this.f21130i;
        if (sVar == null || !sVar.a()) {
            return false;
        }
        return true;
    }

    public void c() {
        this.f21130i = null;
        t tVar = this.j;
        if (tVar != null) {
            tVar.onDismiss();
        }
    }

    public final void d(int i6, int i9, boolean z9, boolean z10) {
        s a3 = a();
        a3.u(z10);
        if (z9) {
            if ((Gravity.getAbsoluteGravity(this.f21127f, this.f21126e.getLayoutDirection()) & 7) == 5) {
                i6 -= this.f21126e.getWidth();
            }
            a3.s(i6);
            a3.v(i9);
            int i10 = (int) ((this.f21122a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a3.f21120a = new Rect(i6 - i10, i9 - i10, i6 + i10, i9 + i10);
        }
        a3.c();
    }
}
