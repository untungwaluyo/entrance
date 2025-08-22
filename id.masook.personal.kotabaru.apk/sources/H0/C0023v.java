package H0;

import A6.h;
import D5.a;
import E2.e;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: H0.v  reason: case insensitive filesystem */
public final class C0023v extends W {

    /* renamed from: C  reason: collision with root package name */
    public static final int[] f1798C = {16842919};

    /* renamed from: D  reason: collision with root package name */
    public static final int[] f1799D = new int[0];

    /* renamed from: A  reason: collision with root package name */
    public int f1800A;

    /* renamed from: B  reason: collision with root package name */
    public final e f1801B;

    /* renamed from: a  reason: collision with root package name */
    public final int f1802a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1803b;

    /* renamed from: c  reason: collision with root package name */
    public final StateListDrawable f1804c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f1805d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1806e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1807f;

    /* renamed from: g  reason: collision with root package name */
    public final StateListDrawable f1808g;

    /* renamed from: h  reason: collision with root package name */
    public final Drawable f1809h;

    /* renamed from: i  reason: collision with root package name */
    public final int f1810i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public int f1811k;

    /* renamed from: l  reason: collision with root package name */
    public int f1812l;

    /* renamed from: m  reason: collision with root package name */
    public float f1813m;

    /* renamed from: n  reason: collision with root package name */
    public int f1814n;

    /* renamed from: o  reason: collision with root package name */
    public int f1815o;

    /* renamed from: p  reason: collision with root package name */
    public float f1816p;

    /* renamed from: q  reason: collision with root package name */
    public int f1817q = 0;

    /* renamed from: r  reason: collision with root package name */
    public int f1818r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final RecyclerView f1819s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1820t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1821u = false;

    /* renamed from: v  reason: collision with root package name */
    public int f1822v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f1823w = 0;
    public final int[] x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    public final int[] f1824y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    public final ValueAnimator f1825z;

    public C0023v(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i9, int i10) {
        boolean z9 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f1825z = ofFloat;
        this.f1800A = 0;
        e eVar = new e((Object) this, 2);
        this.f1801B = eVar;
        h hVar = new h(this, 2);
        this.f1804c = stateListDrawable;
        this.f1805d = drawable;
        this.f1808g = stateListDrawable2;
        this.f1809h = drawable2;
        this.f1806e = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f1807f = Math.max(i6, drawable.getIntrinsicWidth());
        this.f1810i = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.j = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f1802a = i9;
        this.f1803b = i10;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0022u(this));
        ofFloat.addUpdateListener(new a(this, 1));
        RecyclerView recyclerView2 = this.f1819s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                Y y8 = recyclerView2.f7768n;
                if (y8 != null) {
                    y8.c("Cannot remove item decoration during a scroll  or layout");
                }
                ArrayList arrayList = recyclerView2.f7770p;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() != 2 ? false : z9);
                }
                recyclerView2.Q();
                recyclerView2.requestLayout();
                RecyclerView recyclerView3 = this.f1819s;
                recyclerView3.f7772q.remove(this);
                if (recyclerView3.f7774r == this) {
                    recyclerView3.f7774r = null;
                }
                ArrayList arrayList2 = this.f1819s.f7785x0;
                if (arrayList2 != null) {
                    arrayList2.remove(hVar);
                }
                this.f1819s.removeCallbacks(eVar);
            }
            this.f1819s = recyclerView;
            if (recyclerView != null) {
                recyclerView.i(this);
                this.f1819s.f7772q.add(this);
                this.f1819s.j(hVar);
            }
        }
    }

    public static int e(float f9, float f10, int[] iArr, int i6, int i9, int i10) {
        int i11 = iArr[1] - iArr[0];
        if (i11 == 0) {
            return 0;
        }
        int i12 = i6 - i10;
        int i13 = (int) (((f10 - f9) / ((float) i11)) * ((float) i12));
        int i14 = i9 + i13;
        if (i14 >= i12 || i14 < 0) {
            return 0;
        }
        return i13;
    }

    public final void b(Canvas canvas, RecyclerView recyclerView) {
        if (this.f1817q != this.f1819s.getWidth() || this.f1818r != this.f1819s.getHeight()) {
            this.f1817q = this.f1819s.getWidth();
            this.f1818r = this.f1819s.getHeight();
            f(0);
        } else if (this.f1800A != 0) {
            if (this.f1820t) {
                int i6 = this.f1817q;
                int i9 = this.f1806e;
                int i10 = i6 - i9;
                int i11 = this.f1812l;
                int i12 = this.f1811k;
                int i13 = i11 - (i12 / 2);
                StateListDrawable stateListDrawable = this.f1804c;
                stateListDrawable.setBounds(0, 0, i9, i12);
                int i14 = this.f1818r;
                int i15 = this.f1807f;
                Drawable drawable = this.f1805d;
                drawable.setBounds(0, 0, i15, i14);
                if (ViewCompat.s(this.f1819s) == 1) {
                    drawable.draw(canvas);
                    canvas.translate((float) i9, (float) i13);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate((float) (-i9), (float) (-i13));
                } else {
                    canvas.translate((float) i10, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, (float) i13);
                    stateListDrawable.draw(canvas);
                    canvas.translate((float) (-i10), (float) (-i13));
                }
            }
            if (this.f1821u) {
                int i16 = this.f1818r;
                int i17 = this.f1810i;
                int i18 = i16 - i17;
                int i19 = this.f1815o;
                int i20 = this.f1814n;
                int i21 = i19 - (i20 / 2);
                StateListDrawable stateListDrawable2 = this.f1808g;
                stateListDrawable2.setBounds(0, 0, i20, i17);
                int i22 = this.f1817q;
                int i23 = this.j;
                Drawable drawable2 = this.f1809h;
                drawable2.setBounds(0, 0, i22, i23);
                canvas.translate(0.0f, (float) i18);
                drawable2.draw(canvas);
                canvas.translate((float) i21, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate((float) (-i21), (float) (-i18));
            }
        }
    }

    public final boolean c(float f9, float f10) {
        if (f10 >= ((float) (this.f1818r - this.f1810i))) {
            int i6 = this.f1815o;
            int i9 = this.f1814n;
            if (f9 < ((float) (i6 - (i9 / 2))) || f9 > ((float) ((i9 / 2) + i6))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean d(float f9, float f10) {
        boolean z9;
        if (ViewCompat.s(this.f1819s) == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        int i6 = this.f1806e;
        if (z9) {
            if (f9 > ((float) i6)) {
                return false;
            }
        } else if (f9 < ((float) (this.f1817q - i6))) {
            return false;
        }
        int i9 = this.f1812l;
        int i10 = this.f1811k / 2;
        if (f10 < ((float) (i9 - i10)) || f10 > ((float) (i10 + i9))) {
            return false;
        }
        return true;
    }

    public final void f(int i6) {
        e eVar = this.f1801B;
        StateListDrawable stateListDrawable = this.f1804c;
        if (i6 == 2 && this.f1822v != 2) {
            stateListDrawable.setState(f1798C);
            this.f1819s.removeCallbacks(eVar);
        }
        if (i6 == 0) {
            this.f1819s.invalidate();
        } else {
            g();
        }
        if (this.f1822v == 2 && i6 != 2) {
            stateListDrawable.setState(f1799D);
            this.f1819s.removeCallbacks(eVar);
            this.f1819s.postDelayed(eVar, (long) 1200);
        } else if (i6 == 1) {
            this.f1819s.removeCallbacks(eVar);
            this.f1819s.postDelayed(eVar, (long) 1500);
        }
        this.f1822v = i6;
    }

    public final void g() {
        int i6 = this.f1800A;
        ValueAnimator valueAnimator = this.f1825z;
        if (i6 != 0) {
            if (i6 == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.f1800A = 1;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        valueAnimator.setDuration(500);
        valueAnimator.setStartDelay(0);
        valueAnimator.start();
    }
}
