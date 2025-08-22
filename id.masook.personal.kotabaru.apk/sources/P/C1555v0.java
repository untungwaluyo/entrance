package p;

import J3.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.bumptech.glide.d;
import h.C1014a;
import java.lang.reflect.Method;
import o.C1474A;
import w.C1807a;

/* renamed from: p.v0  reason: case insensitive filesystem */
public class C1555v0 implements C1474A {

    /* renamed from: A  reason: collision with root package name */
    public static final Method f21908A;

    /* renamed from: B  reason: collision with root package name */
    public static final Method f21909B;

    /* renamed from: C  reason: collision with root package name */
    public static final Method f21910C;

    /* renamed from: a  reason: collision with root package name */
    public final Context f21911a;

    /* renamed from: b  reason: collision with root package name */
    public ListAdapter f21912b;

    /* renamed from: c  reason: collision with root package name */
    public C1536l0 f21913c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21914d = -2;

    /* renamed from: e  reason: collision with root package name */
    public int f21915e = -2;

    /* renamed from: f  reason: collision with root package name */
    public int f21916f;

    /* renamed from: g  reason: collision with root package name */
    public int f21917g;

    /* renamed from: h  reason: collision with root package name */
    public final int f21918h = 1002;

    /* renamed from: i  reason: collision with root package name */
    public boolean f21919i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f21920k;

    /* renamed from: l  reason: collision with root package name */
    public int f21921l = 0;

    /* renamed from: m  reason: collision with root package name */
    public final int f21922m = Integer.MAX_VALUE;

    /* renamed from: n  reason: collision with root package name */
    public e f21923n;

    /* renamed from: o  reason: collision with root package name */
    public View f21924o;

    /* renamed from: p  reason: collision with root package name */
    public AdapterView.OnItemClickListener f21925p;

    /* renamed from: q  reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f21926q;

    /* renamed from: r  reason: collision with root package name */
    public final C1549s0 f21927r = new C1549s0(this, 1);

    /* renamed from: s  reason: collision with root package name */
    public final C1553u0 f21928s = new C1553u0(this);

    /* renamed from: t  reason: collision with root package name */
    public final C1551t0 f21929t = new C1551t0(this);

    /* renamed from: u  reason: collision with root package name */
    public final C1549s0 f21930u = new C1549s0(this, 0);

    /* renamed from: v  reason: collision with root package name */
    public final Handler f21931v;

    /* renamed from: w  reason: collision with root package name */
    public final Rect f21932w = new Rect();
    public Rect x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f21933y;

    /* renamed from: z  reason: collision with root package name */
    public final C1552u f21934z;

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f21908A = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
            }
            try {
                f21910C = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f21909B = cls.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [p.u, android.widget.PopupWindow] */
    public C1555v0(Context context, AttributeSet attributeSet, int i6) {
        Drawable drawable;
        int resourceId;
        this.f21911a = context;
        this.f21931v = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16819p, i6, 0);
        this.f21916f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f21917g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f21919i = true;
        }
        obtainStyledAttributes.recycle();
        ? popupWindow = new PopupWindow(context, attributeSet, i6, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1014a.f16823t, i6, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            d.B(popupWindow, obtainStyledAttributes2.getBoolean(2, false));
        }
        if (!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes2.getDrawable(0);
        } else {
            drawable = C1807a.n(context, resourceId);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f21934z = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    public final boolean a() {
        return this.f21934z.isShowing();
    }

    public final int b() {
        return this.f21916f;
    }

    public final void c() {
        int i6;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        C1536l0 l0Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 0;
        C1536l0 l0Var2 = this.f21913c;
        C1552u uVar = this.f21934z;
        Context context = this.f21911a;
        if (l0Var2 == null) {
            C1536l0 q5 = q(context, !this.f21933y);
            this.f21913c = q5;
            q5.setAdapter(this.f21912b);
            this.f21913c.setOnItemClickListener(this.f21925p);
            this.f21913c.setFocusable(true);
            this.f21913c.setFocusableInTouchMode(true);
            this.f21913c.setOnItemSelectedListener(new K6.e(this, 1));
            this.f21913c.setOnScrollListener(this.f21929t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f21926q;
            if (onItemSelectedListener != null) {
                this.f21913c.setOnItemSelectedListener(onItemSelectedListener);
            }
            uVar.setContentView(this.f21913c);
        } else {
            ViewGroup viewGroup = (ViewGroup) uVar.getContentView();
        }
        Drawable background = uVar.getBackground();
        Rect rect = this.f21932w;
        if (background != null) {
            background.getPadding(rect);
            int i17 = rect.top;
            i6 = rect.bottom + i17;
            if (!this.f21919i) {
                this.f21917g = -i17;
            }
        } else {
            rect.setEmpty();
            i6 = 0;
        }
        if (uVar.getInputMethodMode() == 2) {
            z9 = true;
        } else {
            z9 = false;
        }
        View view = this.f21924o;
        int i18 = this.f21917g;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f21909B;
            if (method != null) {
                try {
                    i9 = ((Integer) method.invoke(uVar, new Object[]{view, Integer.valueOf(i18), Boolean.valueOf(z9)})).intValue();
                } catch (Exception unused) {
                }
            }
            i9 = uVar.getMaxAvailableHeight(view, i18);
        } else {
            i9 = C1546q0.a(uVar, view, i18, z9);
        }
        int i19 = this.f21914d;
        if (i19 == -1) {
            i10 = i9 + i6;
        } else {
            int i20 = this.f21915e;
            if (i20 == -2) {
                i14 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            } else if (i20 != -1) {
                i14 = View.MeasureSpec.makeMeasureSpec(i20, 1073741824);
            } else {
                i14 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            }
            int a3 = this.f21913c.a(i14, i9);
            if (a3 > 0) {
                i15 = this.f21913c.getPaddingBottom() + this.f21913c.getPaddingTop() + i6;
            } else {
                i15 = 0;
            }
            i10 = a3 + i15;
        }
        if (this.f21934z.getInputMethodMode() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        d.C(uVar, this.f21918h);
        if (!uVar.isShowing()) {
            int i21 = this.f21915e;
            if (i21 == -1) {
                i21 = -1;
            } else if (i21 == -2) {
                i21 = this.f21924o.getWidth();
            }
            if (i19 == -1) {
                i19 = -1;
            } else if (i19 == -2) {
                i19 = i10;
            }
            uVar.setWidth(i21);
            uVar.setHeight(i19);
            if (Build.VERSION.SDK_INT <= 28) {
                Method method2 = f21908A;
                if (method2 != null) {
                    try {
                        method2.invoke(uVar, new Object[]{Boolean.TRUE});
                    } catch (Exception unused2) {
                    }
                }
            } else {
                C1547r0.b(uVar, true);
            }
            uVar.setOutsideTouchable(true);
            uVar.setTouchInterceptor(this.f21928s);
            if (this.f21920k) {
                d.B(uVar, this.j);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method3 = f21910C;
                if (method3 != null) {
                    try {
                        method3.invoke(uVar, new Object[]{this.x});
                    } catch (Exception unused3) {
                    }
                }
            } else {
                C1547r0.a(uVar, this.x);
            }
            uVar.showAsDropDown(this.f21924o, this.f21916f, this.f21917g, this.f21921l);
            this.f21913c.setSelection(-1);
            if ((!this.f21933y || this.f21913c.isInTouchMode()) && (l0Var = this.f21913c) != null) {
                l0Var.setListSelectionHidden(true);
                l0Var.requestLayout();
            }
            if (!this.f21933y) {
                this.f21931v.post(this.f21930u);
            }
        } else if (this.f21924o.isAttachedToWindow()) {
            int i22 = this.f21915e;
            if (i22 == -1) {
                i22 = -1;
            } else if (i22 == -2) {
                i22 = this.f21924o.getWidth();
            }
            if (i19 == -1) {
                if (z10) {
                    i19 = i10;
                } else {
                    i19 = -1;
                }
                if (z10) {
                    if (this.f21915e == -1) {
                        i13 = -1;
                    } else {
                        i13 = 0;
                    }
                    uVar.setWidth(i13);
                    uVar.setHeight(0);
                } else {
                    if (this.f21915e == -1) {
                        i16 = -1;
                    }
                    uVar.setWidth(i16);
                    uVar.setHeight(-1);
                }
            } else if (i19 == -2) {
                i19 = i10;
            }
            uVar.setOutsideTouchable(true);
            View view2 = this.f21924o;
            int i23 = this.f21916f;
            int i24 = this.f21917g;
            if (i22 < 0) {
                i11 = -1;
            } else {
                i11 = i22;
            }
            if (i19 < 0) {
                i12 = -1;
            } else {
                i12 = i19;
            }
            uVar.update(view2, i23, i24, i11, i12);
        }
    }

    public final void dismiss() {
        C1552u uVar = this.f21934z;
        uVar.dismiss();
        uVar.setContentView((View) null);
        this.f21913c = null;
        this.f21931v.removeCallbacks(this.f21927r);
    }

    public final Drawable e() {
        return this.f21934z.getBackground();
    }

    public final C1536l0 f() {
        return this.f21913c;
    }

    public final void h(Drawable drawable) {
        this.f21934z.setBackgroundDrawable(drawable);
    }

    public final void i(int i6) {
        this.f21917g = i6;
        this.f21919i = true;
    }

    public final void k(int i6) {
        this.f21916f = i6;
    }

    public final int m() {
        if (!this.f21919i) {
            return 0;
        }
        return this.f21917g;
    }

    public void p(ListAdapter listAdapter) {
        e eVar = this.f21923n;
        if (eVar == null) {
            this.f21923n = new e(this, 3);
        } else {
            ListAdapter listAdapter2 = this.f21912b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(eVar);
            }
        }
        this.f21912b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f21923n);
        }
        C1536l0 l0Var = this.f21913c;
        if (l0Var != null) {
            l0Var.setAdapter(this.f21912b);
        }
    }

    public C1536l0 q(Context context, boolean z9) {
        return new C1536l0(context, z9);
    }

    public final void r(int i6) {
        Drawable background = this.f21934z.getBackground();
        if (background != null) {
            Rect rect = this.f21932w;
            background.getPadding(rect);
            this.f21915e = rect.left + rect.right + i6;
            return;
        }
        this.f21915e = i6;
    }
}
