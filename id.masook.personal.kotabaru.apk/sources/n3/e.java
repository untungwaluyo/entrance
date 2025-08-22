package n3;

import A3.k;
import a1.C0258e;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g6.C1006w;
import g6.V;
import i.C1099z;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import z3.b;
import z3.c;

public final class e extends C1099z {

    /* renamed from: f  reason: collision with root package name */
    public BottomSheetBehavior f20812f;

    /* renamed from: g  reason: collision with root package name */
    public FrameLayout f20813g;

    /* renamed from: h  reason: collision with root package name */
    public CoordinatorLayout f20814h;

    /* renamed from: i  reason: collision with root package name */
    public FrameLayout f20815i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f20816k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f20817l;

    /* renamed from: m  reason: collision with root package name */
    public d f20818m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f20819n;

    /* renamed from: o  reason: collision with root package name */
    public V f20820o;

    /* renamed from: p  reason: collision with root package name */
    public final c f20821p;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(android.content.Context r4, int r5) {
        /*
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L_0x001b
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 2130903169(0x7f030081, float:1.7413148E38)
            boolean r1 = r1.resolveAttribute(r2, r5, r0)
            if (r1 == 0) goto L_0x0018
            int r5 = r5.resourceId
            goto L_0x001b
        L_0x0018:
            r5 = 2131886657(0x7f120241, float:1.94079E38)
        L_0x001b:
            r3.<init>(r4, r5)
            r3.j = r0
            r3.f20816k = r0
            n3.c r4 = new n3.c
            r4.<init>(r3)
            r3.f20821p = r4
            i.l r4 = r3.e()
            r4.f(r0)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            r5 = 2130903527(0x7f0301e7, float:1.7413874E38)
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            r5 = 0
            boolean r4 = r4.getBoolean(r5, r5)
            r3.f20819n = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.e.<init>(android.content.Context, int):void");
    }

    public final void cancel() {
        if (this.f20812f == null) {
            g();
        }
        super.cancel();
    }

    public final void g() {
        if (this.f20813g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, (ViewGroup) null);
            this.f20813g = frameLayout;
            this.f20814h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f20813g.findViewById(R.id.design_bottom_sheet);
            this.f20815i = frameLayout2;
            BottomSheetBehavior A9 = BottomSheetBehavior.A(frameLayout2);
            this.f20812f = A9;
            c cVar = this.f20821p;
            ArrayList arrayList = A9.f13836W;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
            this.f20812f.F(this.j);
            this.f20820o = new V((b) this.f20812f, (View) this.f20815i);
        }
    }

    public final FrameLayout i(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f20813g.findViewById(R.id.coordinator);
        if (i6 != 0 && view == null) {
            view = getLayoutInflater().inflate(i6, coordinatorLayout, false);
        }
        if (this.f20819n) {
            ViewCompat.m0(this.f20815i, new C1006w((Object) this));
        }
        this.f20815i.removeAllViews();
        if (layoutParams == null) {
            this.f20815i.addView(view);
        } else {
            this.f20815i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new k(this, 5));
        ViewCompat.b0(this.f20815i, new C0258e(this, 2));
        this.f20815i.setOnTouchListener(new H3.b(1));
        return this.f20813g;
    }

    public final void onAttachedToWindow() {
        boolean z9;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (!this.f20819n || Color.alpha(window.getNavigationBarColor()) >= 255) {
                z9 = false;
            } else {
                z9 = true;
            }
            FrameLayout frameLayout = this.f20813g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z9);
            }
            CoordinatorLayout coordinatorLayout = this.f20814h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z9);
            }
            K5.e.w(window, !z9);
            d dVar = this.f20818m;
            if (dVar != null) {
                dVar.e(window);
            }
        }
        V v9 = this.f20820o;
        if (v9 != null) {
            boolean z10 = this.j;
            View view = (View) v9.f16484d;
            c cVar = (c) v9.f16482b;
            if (z10) {
                if (cVar != null) {
                    cVar.b((b) v9.f16483c, view, false);
                }
            } else if (cVar != null) {
                cVar.c(view);
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i6 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i6 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    public final void onDetachedFromWindow() {
        c cVar;
        d dVar = this.f20818m;
        if (dVar != null) {
            dVar.e((Window) null);
        }
        V v9 = this.f20820o;
        if (v9 != null && (cVar = (c) v9.f16482b) != null) {
            cVar.c((View) v9.f16484d);
        }
    }

    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f20812f;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f13826L == 5) {
            bottomSheetBehavior.H(4);
        }
    }

    public final void setCancelable(boolean z9) {
        V v9;
        super.setCancelable(z9);
        if (this.j != z9) {
            this.j = z9;
            BottomSheetBehavior bottomSheetBehavior = this.f20812f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.F(z9);
            }
            if (getWindow() != null && (v9 = this.f20820o) != null) {
                boolean z10 = this.j;
                View view = (View) v9.f16484d;
                c cVar = (c) v9.f16482b;
                if (z10) {
                    if (cVar != null) {
                        cVar.b((b) v9.f16483c, view, false);
                    }
                } else if (cVar != null) {
                    cVar.c(view);
                }
            }
        }
    }

    public final void setCanceledOnTouchOutside(boolean z9) {
        super.setCanceledOnTouchOutside(z9);
        if (z9 && !this.j) {
            this.j = true;
        }
        this.f20816k = z9;
        this.f20817l = true;
    }

    public final void setContentView(int i6) {
        super.setContentView((View) i((View) null, i6, (ViewGroup.LayoutParams) null));
    }

    public final void setContentView(View view) {
        super.setContentView((View) i(view, 0, (ViewGroup.LayoutParams) null));
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView((View) i(view, 0, layoutParams));
    }
}
