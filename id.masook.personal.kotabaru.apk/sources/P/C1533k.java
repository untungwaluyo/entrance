package p;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import o.C;
import o.k;
import o.m;
import o.n;
import o.s;
import o.v;
import o.w;
import o.x;
import o.y;

/* renamed from: p.k  reason: case insensitive filesystem */
public final class C1533k implements w {

    /* renamed from: a  reason: collision with root package name */
    public final Context f21823a;

    /* renamed from: b  reason: collision with root package name */
    public Context f21824b;

    /* renamed from: c  reason: collision with root package name */
    public k f21825c;

    /* renamed from: d  reason: collision with root package name */
    public final LayoutInflater f21826d;

    /* renamed from: e  reason: collision with root package name */
    public v f21827e;

    /* renamed from: f  reason: collision with root package name */
    public final int f21828f = R.layout.abc_action_menu_layout;

    /* renamed from: g  reason: collision with root package name */
    public final int f21829g = R.layout.abc_action_menu_item_layout;

    /* renamed from: h  reason: collision with root package name */
    public y f21830h;

    /* renamed from: i  reason: collision with root package name */
    public int f21831i;
    public C1529i j;

    /* renamed from: k  reason: collision with root package name */
    public Drawable f21832k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f21833l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f21834m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f21835n;

    /* renamed from: o  reason: collision with root package name */
    public int f21836o;

    /* renamed from: p  reason: collision with root package name */
    public int f21837p;

    /* renamed from: q  reason: collision with root package name */
    public int f21838q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21839r;

    /* renamed from: s  reason: collision with root package name */
    public final SparseBooleanArray f21840s = new SparseBooleanArray();

    /* renamed from: t  reason: collision with root package name */
    public C1523f f21841t;

    /* renamed from: u  reason: collision with root package name */
    public C1523f f21842u;

    /* renamed from: v  reason: collision with root package name */
    public C1527h f21843v;

    /* renamed from: w  reason: collision with root package name */
    public C1525g f21844w;
    public final C1096w x = new C1096w(this, 7);

    /* renamed from: y  reason: collision with root package name */
    public int f21845y;

    public C1533k(Context context) {
        this.f21823a = context;
        this.f21826d = LayoutInflater.from(context);
    }

    public final View a(m mVar, View view, ViewGroup viewGroup) {
        x xVar;
        View actionView = mVar.getActionView();
        int i6 = 0;
        if (actionView == null || mVar.e()) {
            if (view instanceof x) {
                xVar = (x) view;
            } else {
                xVar = (x) this.f21826d.inflate(this.f21829g, viewGroup, false);
            }
            xVar.a(mVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) xVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f21830h);
            if (this.f21844w == null) {
                this.f21844w = new C1525g(this);
            }
            actionMenuItemView.setPopupCallback(this.f21844w);
            actionView = (View) xVar;
        }
        if (mVar.f21085C) {
            i6 = 8;
        }
        actionView.setVisibility(i6);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1537m)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    public final void b(k kVar, boolean z9) {
        c();
        C1523f fVar = this.f21842u;
        if (fVar != null && fVar.b()) {
            fVar.f21130i.dismiss();
        }
        v vVar = this.f21827e;
        if (vVar != null) {
            vVar.b(kVar, z9);
        }
    }

    public final boolean c() {
        y yVar;
        C1527h hVar = this.f21843v;
        if (hVar == null || (yVar = this.f21830h) == null) {
            C1523f fVar = this.f21841t;
            if (fVar == null) {
                return false;
            }
            if (fVar.b()) {
                fVar.f21130i.dismiss();
            }
            return true;
        }
        ((View) yVar).removeCallbacks(hVar);
        this.f21843v = null;
        return true;
    }

    public final void d(Parcelable parcelable) {
        int i6;
        MenuItem findItem;
        if ((parcelable instanceof C1531j) && (i6 = ((C1531j) parcelable).f21820a) > 0 && (findItem = this.f21825c.findItem(i6)) != null) {
            l((C) findItem.getSubMenu());
        }
    }

    public final void e(boolean z9) {
        y yVar;
        int i6;
        m mVar;
        ViewGroup viewGroup = (ViewGroup) this.f21830h;
        ArrayList arrayList = null;
        boolean z10 = false;
        if (viewGroup != null) {
            k kVar = this.f21825c;
            if (kVar != null) {
                kVar.i();
                ArrayList l5 = this.f21825c.l();
                int size = l5.size();
                i6 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    m mVar2 = (m) l5.get(i9);
                    if (mVar2.f()) {
                        View childAt = viewGroup.getChildAt(i6);
                        if (childAt instanceof x) {
                            mVar = ((x) childAt).getItemData();
                        } else {
                            mVar = null;
                        }
                        View a3 = a(mVar2, childAt, viewGroup);
                        if (mVar2 != mVar) {
                            a3.setPressed(false);
                            a3.jumpDrawablesToCurrentState();
                        }
                        if (a3 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a3.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a3);
                            }
                            ((ViewGroup) this.f21830h).addView(a3, i6);
                        }
                        i6++;
                    }
                }
            } else {
                i6 = 0;
            }
            while (i6 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i6) == this.j) {
                    i6++;
                } else {
                    viewGroup.removeViewAt(i6);
                }
            }
        }
        ((View) this.f21830h).requestLayout();
        k kVar2 = this.f21825c;
        if (kVar2 != null) {
            kVar2.i();
            ArrayList arrayList2 = kVar2.f21066i;
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                n nVar = ((m) arrayList2.get(i10)).f21083A;
            }
        }
        k kVar3 = this.f21825c;
        if (kVar3 != null) {
            kVar3.i();
            arrayList = kVar3.j;
        }
        if (this.f21834m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z10 = !((m) arrayList.get(0)).f21085C;
            } else if (size3 > 0) {
                z10 = true;
            }
        }
        if (z10) {
            if (this.j == null) {
                this.j = new C1529i(this, this.f21823a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.f21830h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f21830h;
                C1529i iVar = this.j;
                actionMenuView.getClass();
                C1537m l7 = ActionMenuView.l();
                l7.f21861a = true;
                actionMenuView.addView(iVar, l7);
            }
        } else {
            C1529i iVar2 = this.j;
            if (iVar2 != null && iVar2.getParent() == (yVar = this.f21830h)) {
                ((ViewGroup) yVar).removeView(this.j);
            }
        }
        ((ActionMenuView) this.f21830h).setOverflowReserved(this.f21834m);
    }

    public final boolean f() {
        C1523f fVar = this.f21841t;
        if (fVar == null || !fVar.b()) {
            return false;
        }
        return true;
    }

    public final boolean g(m mVar) {
        return false;
    }

    public final int getId() {
        return this.f21831i;
    }

    public final void h(v vVar) {
        throw null;
    }

    public final void i(Context context, k kVar) {
        this.f21824b = context;
        LayoutInflater.from(context);
        this.f21825c = kVar;
        Resources resources = context.getResources();
        if (!this.f21835n) {
            this.f21834m = true;
        }
        int i6 = 2;
        this.f21836o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i9 > 600 || ((i9 > 960 && i10 > 720) || (i9 > 720 && i10 > 960))) {
            i6 = 5;
        } else if (i9 >= 500 || ((i9 > 640 && i10 > 480) || (i9 > 480 && i10 > 640))) {
            i6 = 4;
        } else if (i9 >= 360) {
            i6 = 3;
        }
        this.f21838q = i6;
        int i11 = this.f21836o;
        if (this.f21834m) {
            if (this.j == null) {
                C1529i iVar = new C1529i(this, this.f21823a);
                this.j = iVar;
                if (this.f21833l) {
                    iVar.setImageDrawable(this.f21832k);
                    this.f21832k = null;
                    this.f21833l = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i11 -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.f21837p = i11;
        float f9 = resources.getDisplayMetrics().density;
    }

    public final boolean j() {
        int i6;
        ArrayList arrayList;
        int i9;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        k kVar = this.f21825c;
        if (kVar != null) {
            arrayList = kVar.l();
            i6 = arrayList.size();
        } else {
            arrayList = null;
            i6 = 0;
        }
        int i10 = this.f21838q;
        int i11 = this.f21837p;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f21830h;
        int i12 = 0;
        boolean z13 = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i9 = 2;
            z9 = true;
            if (i12 >= i6) {
                break;
            }
            m mVar = (m) arrayList.get(i12);
            int i15 = mVar.f21108y;
            if ((i15 & 2) == 2) {
                i13++;
            } else if ((i15 & 1) == 1) {
                i14++;
            } else {
                z13 = true;
            }
            if (this.f21839r && mVar.f21085C) {
                i10 = 0;
            }
            i12++;
        }
        if (this.f21834m && (z13 || i14 + i13 > i10)) {
            i10--;
        }
        int i16 = i10 - i13;
        SparseBooleanArray sparseBooleanArray = this.f21840s;
        sparseBooleanArray.clear();
        int i17 = 0;
        int i18 = 0;
        while (i17 < i6) {
            m mVar2 = (m) arrayList.get(i17);
            int i19 = mVar2.f21108y;
            if ((i19 & 2) == i9) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i20 = mVar2.f21087b;
            if (z10) {
                View a3 = a(mVar2, (View) null, viewGroup);
                a3.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a3.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                if (i20 != 0) {
                    sparseBooleanArray.put(i20, z9);
                }
                mVar2.h(z9);
            } else if ((i19 & true) == z9) {
                boolean z14 = sparseBooleanArray.get(i20);
                if ((i16 > 0 || z14) && i11 > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    View a7 = a(mVar2, (View) null, viewGroup);
                    a7.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a7.getMeasuredWidth();
                    i11 -= measuredWidth2;
                    if (i18 == 0) {
                        i18 = measuredWidth2;
                    }
                    if (i11 + i18 > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z11 &= z12;
                }
                if (z11 && i20 != 0) {
                    sparseBooleanArray.put(i20, true);
                } else if (z14) {
                    sparseBooleanArray.put(i20, false);
                    for (int i21 = 0; i21 < i17; i21++) {
                        m mVar3 = (m) arrayList.get(i21);
                        if (mVar3.f21087b == i20) {
                            if (mVar3.f()) {
                                i16++;
                            }
                            mVar3.h(false);
                        }
                    }
                }
                if (z11) {
                    i16--;
                }
                mVar2.h(z11);
            } else {
                mVar2.h(false);
                i17++;
                i9 = 2;
                z9 = true;
            }
            i17++;
            i9 = 2;
            z9 = true;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, java.lang.Object, p.j] */
    public final Parcelable k() {
        ? obj = new Object();
        obj.f21820a = this.f21845y;
        return obj;
    }

    public final boolean l(C c9) {
        boolean z9;
        if (!c9.hasVisibleItems()) {
            return false;
        }
        C c10 = c9;
        while (true) {
            k kVar = c10.f21000z;
            if (kVar == this.f21825c) {
                break;
            }
            c10 = kVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f21830h;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i6);
                if ((childAt instanceof x) && ((x) childAt).getItemData() == c10.f20999A) {
                    view = childAt;
                    break;
                }
                i6++;
            }
        }
        if (view == null) {
            return false;
        }
        this.f21845y = c9.f20999A.f21086a;
        int size = c9.f21063f.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                z9 = false;
                break;
            }
            MenuItem item = c9.getItem(i9);
            if (item.isVisible() && item.getIcon() != null) {
                z9 = true;
                break;
            }
            i9++;
        }
        C1523f fVar = new C1523f(this, this.f21824b, c9, view);
        this.f21842u = fVar;
        fVar.f21128g = z9;
        s sVar = fVar.f21130i;
        if (sVar != null) {
            sVar.q(z9);
        }
        C1523f fVar2 = this.f21842u;
        if (!fVar2.b()) {
            if (fVar2.f21126e != null) {
                fVar2.d(0, 0, false, false);
            } else {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
        }
        v vVar = this.f21827e;
        if (vVar != null) {
            vVar.i(c9);
        }
        return true;
    }

    public final boolean m(m mVar) {
        return false;
    }

    public final boolean n() {
        k kVar;
        if (!this.f21834m || f() || (kVar = this.f21825c) == null || this.f21830h == null || this.f21843v != null) {
            return false;
        }
        kVar.i();
        if (kVar.j.isEmpty()) {
            return false;
        }
        C1527h hVar = new C1527h(this, new C1523f(this, this.f21824b, this.f21825c, (View) this.j));
        this.f21843v = hVar;
        ((View) this.f21830h).post(hVar);
        return true;
    }
}
