package A3;

import F3.g;
import F3.k;
import K.e;
import U.d;
import X0.C0244a;
import X0.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import j3.C1288a;
import java.util.HashSet;
import l1.C1393f;
import m3.b;
import o.m;
import o.y;

public abstract class l extends ViewGroup implements y {

    /* renamed from: F  reason: collision with root package name */
    public static final int[] f78F = {16842912};

    /* renamed from: G  reason: collision with root package name */
    public static final int[] f79G = {-16842910};

    /* renamed from: A  reason: collision with root package name */
    public k f80A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f81B = false;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f82C;

    /* renamed from: D  reason: collision with root package name */
    public o f83D;

    /* renamed from: E  reason: collision with root package name */
    public o.k f84E;

    /* renamed from: a  reason: collision with root package name */
    public final C0244a f85a;

    /* renamed from: b  reason: collision with root package name */
    public final k f86b;

    /* renamed from: c  reason: collision with root package name */
    public final d f87c = new d(5);

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray f88d = new SparseArray(5);

    /* renamed from: e  reason: collision with root package name */
    public int f89e;

    /* renamed from: f  reason: collision with root package name */
    public i[] f90f;

    /* renamed from: g  reason: collision with root package name */
    public int f91g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f92h = 0;

    /* renamed from: i  reason: collision with root package name */
    public ColorStateList f93i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f94k;

    /* renamed from: l  reason: collision with root package name */
    public final ColorStateList f95l = b();

    /* renamed from: m  reason: collision with root package name */
    public int f96m;

    /* renamed from: n  reason: collision with root package name */
    public int f97n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f98o;

    /* renamed from: p  reason: collision with root package name */
    public Drawable f99p;

    /* renamed from: q  reason: collision with root package name */
    public ColorStateList f100q;

    /* renamed from: r  reason: collision with root package name */
    public int f101r;

    /* renamed from: s  reason: collision with root package name */
    public final SparseArray f102s = new SparseArray(5);

    /* renamed from: t  reason: collision with root package name */
    public int f103t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f104u = -1;

    /* renamed from: v  reason: collision with root package name */
    public int f105v = -1;

    /* renamed from: w  reason: collision with root package name */
    public boolean f106w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public int f107y;

    /* renamed from: z  reason: collision with root package name */
    public int f108z;

    public l(Context context) {
        super(context);
        if (isInEditMode()) {
            this.f85a = null;
        } else {
            C0244a aVar = new C0244a();
            this.f85a = aVar;
            aVar.N(0);
            aVar.C((long) C1393f.t(getContext(), R.attr.motionDurationMedium4, getResources().getInteger(R.integer.material_motion_duration_long_1)));
            aVar.E(C1393f.u(getContext(), R.attr.motionEasingStandard, C1041a.f16919b));
            aVar.K(new n());
        }
        this.f86b = new k((b) this, 0);
        ViewCompat.j0(this, 1);
    }

    private i getNewItem() {
        i iVar = (i) this.f87c.a();
        if (iVar == null) {
            return new i(getContext());
        }
        return iVar;
    }

    private void setBadgeIfNeeded(i iVar) {
        C1288a aVar;
        int id2 = iVar.getId();
        if (id2 != -1 && (aVar = (C1288a) this.f102s.get(id2)) != null) {
            iVar.setBadge(aVar);
        }
    }

    public final void a() {
        boolean z9;
        removeAllViews();
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar != null) {
                    this.f87c.c(iVar);
                    if (iVar.f49F != null) {
                        ImageView imageView = iVar.f62n;
                        if (imageView != null) {
                            iVar.setClipChildren(true);
                            iVar.setClipToPadding(true);
                            C1288a aVar = iVar.f49F;
                            if (aVar != null) {
                                if (aVar.d() != null) {
                                    aVar.d().setForeground((Drawable) null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        iVar.f49F = null;
                    }
                    iVar.f68t = null;
                    iVar.f73z = 0.0f;
                    iVar.f50a = false;
                }
            }
        }
        if (this.f84E.f21063f.size() == 0) {
            this.f91g = 0;
            this.f92h = 0;
            this.f90f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < this.f84E.f21063f.size(); i6++) {
            hashSet.add(Integer.valueOf(this.f84E.getItem(i6).getItemId()));
        }
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f102s;
            if (i9 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i9);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                sparseArray.delete(keyAt);
            }
            i9++;
        }
        this.f90f = new i[this.f84E.f21063f.size()];
        int i10 = this.f89e;
        int size = this.f84E.l().size();
        if (i10 != -1 ? i10 != 0 : size <= 3) {
            z9 = false;
        } else {
            z9 = true;
        }
        for (int i11 = 0; i11 < this.f84E.f21063f.size(); i11++) {
            this.f83D.f113b = true;
            this.f84E.getItem(i11).setCheckable(true);
            this.f83D.f113b = false;
            i newItem = getNewItem();
            this.f90f[i11] = newItem;
            newItem.setIconTintList(this.f93i);
            newItem.setIconSize(this.j);
            newItem.setTextColor(this.f95l);
            newItem.setTextAppearanceInactive(this.f96m);
            newItem.setTextAppearanceActive(this.f97n);
            newItem.setTextAppearanceActiveBoldEnabled(this.f98o);
            newItem.setTextColor(this.f94k);
            int i12 = this.f103t;
            if (i12 != -1) {
                newItem.setItemPaddingTop(i12);
            }
            int i13 = this.f104u;
            if (i13 != -1) {
                newItem.setItemPaddingBottom(i13);
            }
            int i14 = this.f105v;
            if (i14 != -1) {
                newItem.setActiveIndicatorLabelPadding(i14);
            }
            newItem.setActiveIndicatorWidth(this.x);
            newItem.setActiveIndicatorHeight(this.f107y);
            newItem.setActiveIndicatorMarginHorizontal(this.f108z);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.f81B);
            newItem.setActiveIndicatorEnabled(this.f106w);
            Drawable drawable = this.f99p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f101r);
            }
            newItem.setItemRippleColor(this.f100q);
            newItem.setShifting(z9);
            newItem.setLabelVisibilityMode(this.f89e);
            m mVar = (m) this.f84E.getItem(i11);
            newItem.a(mVar);
            newItem.setItemPosition(i11);
            SparseArray sparseArray2 = this.f88d;
            int i15 = mVar.f21086a;
            newItem.setOnTouchListener((View.OnTouchListener) sparseArray2.get(i15));
            newItem.setOnClickListener(this.f86b);
            int i16 = this.f91g;
            if (i16 != 0 && i15 == i16) {
                this.f92h = i11;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f84E.f21063f.size() - 1, this.f92h);
        this.f92h = min;
        this.f84E.getItem(min).setChecked(true);
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(16842808, typedValue, true)) {
            return null;
        }
        ColorStateList d9 = e.d(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i6 = typedValue.data;
        int defaultColor = d9.getDefaultColor();
        int[] iArr = f79G;
        return new ColorStateList(new int[][]{iArr, f78F, ViewGroup.EMPTY_STATE_SET}, new int[]{d9.getColorForState(iArr, defaultColor), i6, defaultColor});
    }

    public final void c(o.k kVar) {
        this.f84E = kVar;
    }

    public final g d() {
        if (this.f80A == null || this.f82C == null) {
            return null;
        }
        g gVar = new g(this.f80A);
        gVar.l(this.f82C);
        return gVar;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f105v;
    }

    public SparseArray<C1288a> getBadgeDrawables() {
        return this.f102s;
    }

    public ColorStateList getIconTintList() {
        return this.f93i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f82C;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f106w;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f107y;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f108z;
    }

    public k getItemActiveIndicatorShapeAppearance() {
        return this.f80A;
    }

    public int getItemActiveIndicatorWidth() {
        return this.x;
    }

    public Drawable getItemBackground() {
        i[] iVarArr = this.f90f;
        if (iVarArr == null || iVarArr.length <= 0) {
            return this.f99p;
        }
        return iVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f101r;
    }

    public int getItemIconSize() {
        return this.j;
    }

    public int getItemPaddingBottom() {
        return this.f104u;
    }

    public int getItemPaddingTop() {
        return this.f103t;
    }

    public ColorStateList getItemRippleColor() {
        return this.f100q;
    }

    public int getItemTextAppearanceActive() {
        return this.f97n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f96m;
    }

    public ColorStateList getItemTextColor() {
        return this.f94k;
    }

    public int getLabelVisibilityMode() {
        return this.f89e;
    }

    public o.k getMenu() {
        return this.f84E;
    }

    public int getSelectedItemId() {
        return this.f91g;
    }

    public int getSelectedItemPosition() {
        return this.f92h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo).d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(1, this.f84E.l().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i6) {
        this.f105v = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorLabelPadding : iVarArr) {
                activeIndicatorLabelPadding.setActiveIndicatorLabelPadding(i6);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f93i = colorStateList;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i iconTintList : iVarArr) {
                iconTintList.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f82C = colorStateList;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorDrawable : iVarArr) {
                activeIndicatorDrawable.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z9) {
        this.f106w = z9;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorEnabled : iVarArr) {
                activeIndicatorEnabled.setActiveIndicatorEnabled(z9);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i6) {
        this.f107y = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorHeight : iVarArr) {
                activeIndicatorHeight.setActiveIndicatorHeight(i6);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i6) {
        this.f108z = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorMarginHorizontal : iVarArr) {
                activeIndicatorMarginHorizontal.setActiveIndicatorMarginHorizontal(i6);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z9) {
        this.f81B = z9;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorResizeable : iVarArr) {
                activeIndicatorResizeable.setActiveIndicatorResizeable(z9);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(k kVar) {
        this.f80A = kVar;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorDrawable : iVarArr) {
                activeIndicatorDrawable.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i6) {
        this.x = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i activeIndicatorWidth : iVarArr) {
                activeIndicatorWidth.setActiveIndicatorWidth(i6);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f99p = drawable;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i itemBackground : iVarArr) {
                itemBackground.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i6) {
        this.f101r = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i itemBackground : iVarArr) {
                itemBackground.setItemBackground(i6);
            }
        }
    }

    public void setItemIconSize(int i6) {
        this.j = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i iconSize : iVarArr) {
                iconSize.setIconSize(i6);
            }
        }
    }

    public void setItemPaddingBottom(int i6) {
        this.f104u = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i itemPaddingBottom : iVarArr) {
                itemPaddingBottom.setItemPaddingBottom(i6);
            }
        }
    }

    public void setItemPaddingTop(int i6) {
        this.f103t = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i itemPaddingTop : iVarArr) {
                itemPaddingTop.setItemPaddingTop(i6);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f100q = colorStateList;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i itemRippleColor : iVarArr) {
                itemRippleColor.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i6) {
        this.f97n = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                iVar.setTextAppearanceActive(i6);
                ColorStateList colorStateList = this.f94k;
                if (colorStateList != null) {
                    iVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z9) {
        this.f98o = z9;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i textAppearanceActiveBoldEnabled : iVarArr) {
                textAppearanceActiveBoldEnabled.setTextAppearanceActiveBoldEnabled(z9);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i6) {
        this.f96m = i6;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                iVar.setTextAppearanceInactive(i6);
                ColorStateList colorStateList = this.f94k;
                if (colorStateList != null) {
                    iVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f94k = colorStateList;
        i[] iVarArr = this.f90f;
        if (iVarArr != null) {
            for (i textColor : iVarArr) {
                textColor.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i6) {
        this.f89e = i6;
    }

    public void setPresenter(o oVar) {
        this.f83D = oVar;
    }
}
