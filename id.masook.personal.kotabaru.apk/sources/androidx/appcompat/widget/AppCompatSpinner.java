package androidx.appcompat.widget;

import A3.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import io.sentry.android.replay.video.c;
import p.B;
import p.C;
import p.H;
import p.I;
import w.C1807a;

public class AppCompatSpinner extends Spinner {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f6966i = {16843505};

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatBackgroundHelper f6967a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f6968b;

    /* renamed from: c  reason: collision with root package name */
    public final B f6969c;

    /* renamed from: d  reason: collision with root package name */
    public SpinnerAdapter f6970d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6971e;

    /* renamed from: f  reason: collision with root package name */
    public final I f6972f;

    /* renamed from: g  reason: collision with root package name */
    public int f6973g;

    /* renamed from: h  reason: collision with root package name */
    public final Rect f6974h = new Rect();

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (r7 != null) goto L_0x004f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AppCompatSpinner(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2130904169(0x7f030469, float:1.7415177E38)
            r12.<init>(r13, r14, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r12.f6974h = r1
            android.content.Context r1 = r12.getContext()
            p.S0.a(r12, r1)
            int[] r1 = h.C1014a.f16826w
            g6.V r2 = g6.V.X(r13, r14, r1, r0)
            androidx.appcompat.widget.AppCompatBackgroundHelper r3 = new androidx.appcompat.widget.AppCompatBackgroundHelper
            r3.<init>(r12)
            r12.f6967a = r3
            java.lang.Object r3 = r2.f16483c
            android.content.res.TypedArray r3 = (android.content.res.TypedArray) r3
            r4 = 4
            r5 = 0
            int r4 = r3.getResourceId(r4, r5)
            if (r4 == 0) goto L_0x0035
            n.c r6 = new n.c
            r6.<init>(r13, r4)
            r12.f6968b = r6
            goto L_0x0037
        L_0x0035:
            r12.f6968b = r13
        L_0x0037:
            r4 = -1
            r6 = 0
            int[] r7 = f6966i     // Catch:{ Exception -> 0x0055, all -> 0x0053 }
            android.content.res.TypedArray r7 = r13.obtainStyledAttributes(r14, r7, r0, r5)     // Catch:{ Exception -> 0x0055, all -> 0x0053 }
            boolean r8 = r7.hasValue(r5)     // Catch:{ Exception -> 0x004d, all -> 0x004a }
            if (r8 == 0) goto L_0x004f
            int r4 = r7.getInt(r5, r5)     // Catch:{ Exception -> 0x004d, all -> 0x004a }
            goto L_0x004f
        L_0x004a:
            r13 = move-exception
            r6 = r7
            goto L_0x0058
        L_0x004d:
            goto L_0x005e
        L_0x004f:
            r7.recycle()
            goto L_0x0061
        L_0x0053:
            r13 = move-exception
            goto L_0x0058
        L_0x0055:
            r7 = r6
            goto L_0x005e
        L_0x0058:
            if (r6 == 0) goto L_0x005d
            r6.recycle()
        L_0x005d:
            throw r13
        L_0x005e:
            if (r7 == 0) goto L_0x0061
            goto L_0x004f
        L_0x0061:
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L_0x009b
            if (r4 == r8) goto L_0x0068
            goto L_0x00a8
        L_0x0068:
            p.G r4 = new p.G
            android.content.Context r9 = r12.f6968b
            r4.<init>(r12, r9, r14)
            android.content.Context r9 = r12.f6968b
            g6.V r1 = g6.V.X(r9, r14, r1, r0)
            r9 = 3
            r10 = -2
            java.lang.Object r11 = r1.f16483c
            android.content.res.TypedArray r11 = (android.content.res.TypedArray) r11
            int r9 = r11.getLayoutDimension(r9, r10)
            r12.f6973g = r9
            android.graphics.drawable.Drawable r9 = r1.Q(r8)
            r4.h(r9)
            java.lang.String r7 = r3.getString(r7)
            r4.f21678D = r7
            r1.Z()
            r12.f6972f = r4
            p.B r1 = new p.B
            r1.<init>(r12, r12, r4)
            r12.f6969c = r1
            goto L_0x00a8
        L_0x009b:
            p.D r1 = new p.D
            r1.<init>(r12)
            r12.f6972f = r1
            java.lang.String r4 = r3.getString(r7)
            r1.f21655c = r4
        L_0x00a8:
            java.lang.CharSequence[] r1 = r3.getTextArray(r5)
            if (r1 == 0) goto L_0x00bf
            android.widget.ArrayAdapter r3 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r3.<init>(r13, r4, r1)
            r13 = 2131427564(0x7f0b00ec, float:1.8476748E38)
            r3.setDropDownViewResource(r13)
            r12.setAdapter((android.widget.SpinnerAdapter) r3)
        L_0x00bf:
            r2.Z()
            r12.f6971e = r8
            android.widget.SpinnerAdapter r13 = r12.f6970d
            if (r13 == 0) goto L_0x00cd
            r12.setAdapter((android.widget.SpinnerAdapter) r13)
            r12.f6970d = r6
        L_0x00cd:
            androidx.appcompat.widget.AppCompatBackgroundHelper r13 = r12.f6967a
            r13.d(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i6 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i9 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i9 = Math.max(i9, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i9;
        }
        Rect rect = this.f6974h;
        drawable.getPadding(rect);
        return i9 + rect.left + rect.right;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
    }

    public int getDropDownHorizontalOffset() {
        I i6 = this.f6972f;
        if (i6 != null) {
            return i6.b();
        }
        return super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        I i6 = this.f6972f;
        if (i6 != null) {
            return i6.m();
        }
        return super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        if (this.f6972f != null) {
            return this.f6973g;
        }
        return super.getDropDownWidth();
    }

    public final I getInternalPopup() {
        return this.f6972f;
    }

    public Drawable getPopupBackground() {
        I i6 = this.f6972f;
        if (i6 != null) {
            return i6.e();
        }
        return super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.f6968b;
    }

    public CharSequence getPrompt() {
        I i6 = this.f6972f;
        if (i6 != null) {
            return i6.n();
        }
        return super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        I i6 = this.f6972f;
        if (i6 != null && i6.a()) {
            i6.dismiss();
        }
    }

    public final void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        if (this.f6972f != null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        H h5 = (H) parcelable;
        super.onRestoreInstanceState(h5.getSuperState());
        if (h5.f21683a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new w(this, 3));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, p.H] */
    public final Parcelable onSaveInstanceState() {
        boolean z9;
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        I i6 = this.f6972f;
        if (i6 == null || !i6.a()) {
            z9 = false;
        } else {
            z9 = true;
        }
        baseSavedState.f21683a = z9;
        return baseSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        B b9 = this.f6969c;
        if (b9 == null || !b9.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean performClick() {
        I i6 = this.f6972f;
        if (i6 == null) {
            return super.performClick();
        }
        if (i6.a()) {
            return true;
        }
        this.f6972f.l(getTextDirection(), getTextAlignment());
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public void setDropDownHorizontalOffset(int i6) {
        I i9 = this.f6972f;
        if (i9 != null) {
            i9.j(i6);
            i9.k(i6);
            return;
        }
        super.setDropDownHorizontalOffset(i6);
    }

    public void setDropDownVerticalOffset(int i6) {
        I i9 = this.f6972f;
        if (i9 != null) {
            i9.i(i6);
        } else {
            super.setDropDownVerticalOffset(i6);
        }
    }

    public void setDropDownWidth(int i6) {
        if (this.f6972f != null) {
            this.f6973g = i6;
        } else {
            super.setDropDownWidth(i6);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        I i6 = this.f6972f;
        if (i6 != null) {
            i6.h(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i6) {
        setPopupBackgroundDrawable(C1807a.n(getPopupContext(), i6));
    }

    public void setPrompt(CharSequence charSequence) {
        I i6 = this.f6972f;
        if (i6 != null) {
            i6.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6967a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.widget.ListAdapter, p.E, java.lang.Object] */
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f6971e) {
            this.f6970d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        I i6 = this.f6972f;
        if (i6 != null) {
            Context context = this.f6968b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            ? obj = new Object();
            obj.f21666a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                obj.f21667b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && Build.VERSION.SDK_INT >= 23 && c.y(spinnerAdapter)) {
                C.a(c.j(spinnerAdapter), theme);
            }
            i6.p(obj);
        }
    }
}
