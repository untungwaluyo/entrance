package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.core.view.ViewPropertyAnimatorCompat;
import h0.C1015a;
import i.C1097x;
import o.k;
import p.C1514a0;
import p.C1523f;
import p.C1533k;
import p.Z;
import p.d1;

public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public TypedValue f6997a;

    /* renamed from: b  reason: collision with root package name */
    public TypedValue f6998b;

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f6999c;

    /* renamed from: d  reason: collision with root package name */
    public TypedValue f7000d;

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f7001e;

    /* renamed from: f  reason: collision with root package name */
    public TypedValue f7002f;

    /* renamed from: g  reason: collision with root package name */
    public final Rect f7003g = new Rect();

    /* renamed from: h  reason: collision with root package name */
    public Z f7004h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f7001e == null) {
            this.f7001e = new TypedValue();
        }
        return this.f7001e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f7002f == null) {
            this.f7002f = new TypedValue();
        }
        return this.f7002f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f6999c == null) {
            this.f6999c = new TypedValue();
        }
        return this.f6999c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f7000d == null) {
            this.f7000d = new TypedValue();
        }
        return this.f7000d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f6997a == null) {
            this.f6997a = new TypedValue();
        }
        return this.f6997a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f6998b == null) {
            this.f6998b = new TypedValue();
        }
        return this.f6998b;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Z z9 = this.f7004h;
        if (z9 != null) {
            z9.getClass();
        }
    }

    public final void onDetachedFromWindow() {
        C1533k kVar;
        super.onDetachedFromWindow();
        Z z9 = this.f7004h;
        if (z9 != null) {
            C1097x xVar = (C1097x) ((C1015a) z9).f16829a;
            C1514a0 a0Var = xVar.f17397r;
            if (a0Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) a0Var;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((d1) actionBarOverlayLayout.f6910e).f21772a.f7124a;
                if (!(actionMenuView == null || (kVar = actionMenuView.f6935t) == null)) {
                    kVar.c();
                    C1523f fVar = kVar.f21842u;
                    if (fVar != null && fVar.b()) {
                        fVar.f21130i.dismiss();
                    }
                }
            }
            if (xVar.f17406w != null) {
                xVar.f17389l.getDecorView().removeCallbacks(xVar.x);
                if (xVar.f17406w.isShowing()) {
                    try {
                        xVar.f17406w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                xVar.f17406w = null;
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = xVar.f17407y;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.b();
            }
            k kVar2 = xVar.A(0).f17350h;
            if (kVar2 != null) {
                kVar2.c(true);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            android.content.Context r1 = r16.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r2 = r1.widthPixels
            int r3 = r1.heightPixels
            r4 = 1
            r5 = 0
            if (r2 >= r3) goto L_0x0018
            r2 = 1
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            int r3 = android.view.View.MeasureSpec.getMode(r17)
            int r6 = android.view.View.MeasureSpec.getMode(r18)
            android.graphics.Rect r7 = r0.f7003g
            r8 = 6
            r9 = 5
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            r11 = 1073741824(0x40000000, float:2.0)
            if (r3 != r10) goto L_0x0062
            if (r2 == 0) goto L_0x0030
            android.util.TypedValue r12 = r0.f7000d
            goto L_0x0032
        L_0x0030:
            android.util.TypedValue r12 = r0.f6999c
        L_0x0032:
            if (r12 == 0) goto L_0x0062
            int r13 = r12.type
            if (r13 == 0) goto L_0x0062
            if (r13 != r9) goto L_0x0040
            float r12 = r12.getDimension(r1)
        L_0x003e:
            int r12 = (int) r12
            goto L_0x004c
        L_0x0040:
            if (r13 != r8) goto L_0x004b
            int r13 = r1.widthPixels
            float r14 = (float) r13
            float r13 = (float) r13
            float r12 = r12.getFraction(r14, r13)
            goto L_0x003e
        L_0x004b:
            r12 = 0
        L_0x004c:
            if (r12 <= 0) goto L_0x0062
            int r13 = r7.left
            int r14 = r7.right
            int r13 = r13 + r14
            int r12 = r12 - r13
            int r13 = android.view.View.MeasureSpec.getSize(r17)
            int r12 = java.lang.Math.min(r12, r13)
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r11)
            r13 = 1
            goto L_0x0065
        L_0x0062:
            r12 = r17
            r13 = 0
        L_0x0065:
            if (r6 != r10) goto L_0x009d
            if (r2 == 0) goto L_0x006c
            android.util.TypedValue r6 = r0.f7001e
            goto L_0x006e
        L_0x006c:
            android.util.TypedValue r6 = r0.f7002f
        L_0x006e:
            if (r6 == 0) goto L_0x009d
            int r14 = r6.type
            if (r14 == 0) goto L_0x009d
            if (r14 != r9) goto L_0x007c
            float r6 = r6.getDimension(r1)
        L_0x007a:
            int r6 = (int) r6
            goto L_0x0088
        L_0x007c:
            if (r14 != r8) goto L_0x0087
            int r14 = r1.heightPixels
            float r15 = (float) r14
            float r14 = (float) r14
            float r6 = r6.getFraction(r15, r14)
            goto L_0x007a
        L_0x0087:
            r6 = 0
        L_0x0088:
            if (r6 <= 0) goto L_0x009d
            int r14 = r7.top
            int r15 = r7.bottom
            int r14 = r14 + r15
            int r6 = r6 - r14
            int r14 = android.view.View.MeasureSpec.getSize(r18)
            int r6 = java.lang.Math.min(r6, r14)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r11)
            goto L_0x009f
        L_0x009d:
            r6 = r18
        L_0x009f:
            super.onMeasure(r12, r6)
            int r12 = r16.getMeasuredWidth()
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r11)
            if (r13 != 0) goto L_0x00de
            if (r3 != r10) goto L_0x00de
            if (r2 == 0) goto L_0x00b3
            android.util.TypedValue r2 = r0.f6998b
            goto L_0x00b5
        L_0x00b3:
            android.util.TypedValue r2 = r0.f6997a
        L_0x00b5:
            if (r2 == 0) goto L_0x00de
            int r3 = r2.type
            if (r3 == 0) goto L_0x00de
            if (r3 != r9) goto L_0x00c3
            float r1 = r2.getDimension(r1)
        L_0x00c1:
            int r1 = (int) r1
            goto L_0x00cf
        L_0x00c3:
            if (r3 != r8) goto L_0x00ce
            int r1 = r1.widthPixels
            float r3 = (float) r1
            float r1 = (float) r1
            float r1 = r2.getFraction(r3, r1)
            goto L_0x00c1
        L_0x00ce:
            r1 = 0
        L_0x00cf:
            if (r1 <= 0) goto L_0x00d7
            int r2 = r7.left
            int r3 = r7.right
            int r2 = r2 + r3
            int r1 = r1 - r2
        L_0x00d7:
            if (r12 >= r1) goto L_0x00de
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r11)
            goto L_0x00df
        L_0x00de:
            r4 = 0
        L_0x00df:
            if (r4 == 0) goto L_0x00e4
            super.onMeasure(r14, r6)
        L_0x00e4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(Z z9) {
        this.f7004h = z9;
    }
}
