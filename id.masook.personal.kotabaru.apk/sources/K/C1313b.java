package k;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.StateSet;
import com.bumptech.glide.d;
import u.g;
import u.h;
import u.j;
import v.C1781a;

/* renamed from: k.b  reason: case insensitive filesystem */
public final class C1313b extends Drawable.ConstantState {

    /* renamed from: A  reason: collision with root package name */
    public boolean f19795A;

    /* renamed from: B  reason: collision with root package name */
    public ColorFilter f19796B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f19797C;

    /* renamed from: D  reason: collision with root package name */
    public ColorStateList f19798D;

    /* renamed from: E  reason: collision with root package name */
    public PorterDuff.Mode f19799E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f19800F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f19801G;

    /* renamed from: H  reason: collision with root package name */
    public int[][] f19802H;

    /* renamed from: I  reason: collision with root package name */
    public g f19803I;

    /* renamed from: J  reason: collision with root package name */
    public j f19804J;

    /* renamed from: a  reason: collision with root package name */
    public final C1316e f19805a;

    /* renamed from: b  reason: collision with root package name */
    public Resources f19806b;

    /* renamed from: c  reason: collision with root package name */
    public int f19807c;

    /* renamed from: d  reason: collision with root package name */
    public int f19808d;

    /* renamed from: e  reason: collision with root package name */
    public int f19809e;

    /* renamed from: f  reason: collision with root package name */
    public SparseArray f19810f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable[] f19811g;

    /* renamed from: h  reason: collision with root package name */
    public int f19812h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f19813i = false;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public Rect f19814k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f19815l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f19816m;

    /* renamed from: n  reason: collision with root package name */
    public int f19817n;

    /* renamed from: o  reason: collision with root package name */
    public int f19818o;

    /* renamed from: p  reason: collision with root package name */
    public int f19819p;

    /* renamed from: q  reason: collision with root package name */
    public int f19820q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f19821r;

    /* renamed from: s  reason: collision with root package name */
    public int f19822s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f19823t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f19824u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f19825v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f19826w = true;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public int f19827y = 0;

    /* renamed from: z  reason: collision with root package name */
    public int f19828z = 0;

    public C1313b(C1313b bVar, C1316e eVar, Resources resources) {
        Resources resources2;
        int i6;
        this.f19805a = eVar;
        Rect rect = null;
        if (resources != null) {
            resources2 = resources;
        } else if (bVar != null) {
            resources2 = bVar.f19806b;
        } else {
            resources2 = null;
        }
        this.f19806b = resources2;
        if (bVar != null) {
            i6 = bVar.f19807c;
        } else {
            i6 = 0;
        }
        int i9 = C1317f.f19841m;
        i6 = resources != null ? resources.getDisplayMetrics().densityDpi : i6;
        i6 = i6 == 0 ? 160 : i6;
        this.f19807c = i6;
        if (bVar != null) {
            this.f19808d = bVar.f19808d;
            this.f19809e = bVar.f19809e;
            this.f19824u = true;
            this.f19825v = true;
            this.f19813i = bVar.f19813i;
            this.f19815l = bVar.f19815l;
            this.f19826w = bVar.f19826w;
            this.x = bVar.x;
            this.f19827y = bVar.f19827y;
            this.f19828z = bVar.f19828z;
            this.f19795A = bVar.f19795A;
            this.f19796B = bVar.f19796B;
            this.f19797C = bVar.f19797C;
            this.f19798D = bVar.f19798D;
            this.f19799E = bVar.f19799E;
            this.f19800F = bVar.f19800F;
            this.f19801G = bVar.f19801G;
            if (bVar.f19807c == i6) {
                if (bVar.j) {
                    this.f19814k = bVar.f19814k != null ? new Rect(bVar.f19814k) : rect;
                    this.j = true;
                }
                if (bVar.f19816m) {
                    this.f19817n = bVar.f19817n;
                    this.f19818o = bVar.f19818o;
                    this.f19819p = bVar.f19819p;
                    this.f19820q = bVar.f19820q;
                    this.f19816m = true;
                }
            }
            if (bVar.f19821r) {
                this.f19822s = bVar.f19822s;
                this.f19821r = true;
            }
            if (bVar.f19823t) {
                this.f19823t = true;
            }
            Drawable[] drawableArr = bVar.f19811g;
            this.f19811g = new Drawable[drawableArr.length];
            this.f19812h = bVar.f19812h;
            SparseArray sparseArray = bVar.f19810f;
            if (sparseArray != null) {
                this.f19810f = sparseArray.clone();
            } else {
                this.f19810f = new SparseArray(this.f19812h);
            }
            int i10 = this.f19812h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f19810f.put(i11, constantState);
                    } else {
                        this.f19811g[i11] = drawableArr[i11];
                    }
                }
            }
        } else {
            this.f19811g = new Drawable[10];
            this.f19812h = 0;
        }
        if (bVar != null) {
            this.f19802H = bVar.f19802H;
        } else {
            this.f19802H = new int[this.f19811g.length][];
        }
        if (bVar != null) {
            this.f19803I = bVar.f19803I;
            this.f19804J = bVar.f19804J;
            return;
        }
        this.f19803I = new g();
        this.f19804J = new j();
    }

    public final int a(Drawable drawable) {
        int i6 = this.f19812h;
        if (i6 >= this.f19811g.length) {
            int i9 = i6 + 10;
            Drawable[] drawableArr = new Drawable[i9];
            Drawable[] drawableArr2 = this.f19811g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i6);
            }
            this.f19811g = drawableArr;
            int[][] iArr = new int[i9][];
            System.arraycopy(this.f19802H, 0, iArr, 0, i6);
            this.f19802H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f19805a);
        this.f19811g[i6] = drawable;
        this.f19812h++;
        this.f19809e = drawable.getChangingConfigurations() | this.f19809e;
        this.f19821r = false;
        this.f19823t = false;
        this.f19814k = null;
        this.j = false;
        this.f19816m = false;
        this.f19824u = false;
        return i6;
    }

    public final void b() {
        this.f19816m = true;
        c();
        int i6 = this.f19812h;
        Drawable[] drawableArr = this.f19811g;
        this.f19818o = -1;
        this.f19817n = -1;
        this.f19820q = 0;
        this.f19819p = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            Drawable drawable = drawableArr[i9];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f19817n) {
                this.f19817n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f19818o) {
                this.f19818o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f19819p) {
                this.f19819p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f19820q) {
                this.f19820q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f19810f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                int keyAt = this.f19810f.keyAt(i6);
                Drawable[] drawableArr = this.f19811g;
                Drawable newDrawable = ((Drawable.ConstantState) this.f19810f.valueAt(i6)).newDrawable(this.f19806b);
                if (Build.VERSION.SDK_INT >= 23) {
                    d.A(newDrawable, this.x);
                }
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f19805a);
                drawableArr[keyAt] = mutate;
            }
            this.f19810f = null;
        }
    }

    public final boolean canApplyTheme() {
        int i6 = this.f19812h;
        Drawable[] drawableArr = this.f19811g;
        for (int i9 = 0; i9 < i6; i9++) {
            Drawable drawable = drawableArr[i9];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f19810f.get(i9);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (drawable.canApplyTheme()) {
                return true;
            }
        }
        return false;
    }

    public final Drawable d(int i6) {
        int indexOfKey;
        Drawable drawable = this.f19811g[i6];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f19810f;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i6)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f19810f.valueAt(indexOfKey)).newDrawable(this.f19806b);
        if (Build.VERSION.SDK_INT >= 23) {
            d.A(newDrawable, this.x);
        }
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f19805a);
        this.f19811g[i6] = mutate;
        this.f19810f.removeAt(indexOfKey);
        if (this.f19810f.size() == 0) {
            this.f19810f = null;
        }
        return mutate;
    }

    public final int e(int i6) {
        Object obj;
        if (i6 < 0) {
            return 0;
        }
        j jVar = this.f19804J;
        int i9 = 0;
        int a3 = C1781a.a(jVar.f23411c, i6, jVar.f23409a);
        if (a3 >= 0 && (obj = jVar.f23410b[a3]) != h.f23405b) {
            i9 = obj;
        }
        return i9.intValue();
    }

    public final int f(int[] iArr) {
        int[][] iArr2 = this.f19802H;
        int i6 = this.f19812h;
        for (int i9 = 0; i9 < i6; i9++) {
            if (StateSet.stateSetMatches(iArr2[i9], iArr)) {
                return i9;
            }
        }
        return -1;
    }

    public final int getChangingConfigurations() {
        return this.f19808d | this.f19809e;
    }

    public final Drawable newDrawable() {
        return new C1316e(this, (Resources) null);
    }

    public final Drawable newDrawable(Resources resources) {
        return new C1316e(this, resources);
    }
}
