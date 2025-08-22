package A3;

import F3.g;
import F3.k;
import K4.c;
import M3.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import b0.C0330b;
import com.bumptech.glide.d;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import g3.C0975a;
import g6.V;
import id.masook.personal.kotabaru.R;
import m3.b;
import n.h;
import o.y;
import y3.D;

public abstract class t extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final j f117a;

    /* renamed from: b  reason: collision with root package name */
    public final b f118b;

    /* renamed from: c  reason: collision with root package name */
    public final o f119c;

    /* renamed from: d  reason: collision with root package name */
    public h f120d;

    /* renamed from: e  reason: collision with root package name */
    public q f121e;

    /* JADX WARNING: type inference failed for: r14v2, types: [o.w, java.lang.Object, A3.o] */
    public t(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.bottomNavigationStyle, 2131886930), attributeSet, R.attr.bottomNavigationStyle);
        ? obj = new Object();
        obj.f113b = false;
        this.f119c = obj;
        Context context2 = getContext();
        V i6 = D.i(context2, attributeSet, C0975a.f16306B, R.attr.bottomNavigationStyle, 2131886930, 12, 10);
        j jVar = new j(context2, getClass(), getMaxItemCount());
        this.f117a = jVar;
        b bVar = new b(context2);
        this.f118b = bVar;
        obj.f112a = bVar;
        obj.f114c = 1;
        bVar.setPresenter(obj);
        jVar.b(obj, jVar.f21058a);
        getContext();
        obj.f112a.f84E = jVar;
        TypedArray typedArray = (TypedArray) i6.f16483c;
        if (typedArray.hasValue(6)) {
            bVar.setIconTintList(i6.P(6));
        } else {
            bVar.setIconTintList(bVar.b());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(12)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(12, 0));
        }
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceActive(typedArray.getResourceId(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(11, true));
        if (typedArray.hasValue(13)) {
            setItemTextColor(i6.P(13));
        }
        Drawable background = getBackground();
        ColorStateList j = i0.j(background);
        if (background == null || j != null) {
            g gVar = new g(k.c(context2, attributeSet, R.attr.bottomNavigationStyle, 2131886930).a());
            if (j != null) {
                gVar.l(j);
            }
            gVar.j(context2);
            ViewCompat.f0(this, gVar);
        }
        if (typedArray.hasValue(8)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(8, 0));
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation((float) typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(d.k(context2, i6, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            bVar.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(d.k(context2, i6, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, C0975a.f16305A);
            setItemActiveIndicatorWidth(obtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(obtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(obtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(d.j(context2, obtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(k.a(context2, obtainStyledAttributes.getResourceId(4, 0), 0).a());
            obtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            obj.f113b = true;
            getMenuInflater().inflate(resourceId3, jVar);
            obj.f113b = false;
            obj.e(true);
        }
        i6.Z();
        addView(bVar);
        jVar.f21062e = new c((Object) (BottomNavigationView) this, 1);
    }

    private MenuInflater getMenuInflater() {
        if (this.f120d == null) {
            this.f120d = new h(getContext());
        }
        return this.f120d;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f118b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f118b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f118b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f118b.getItemActiveIndicatorMarginHorizontal();
    }

    public k getItemActiveIndicatorShapeAppearance() {
        return this.f118b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f118b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f118b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f118b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f118b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f118b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f118b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f118b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f118b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f118b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f118b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f118b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f118b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f117a;
    }

    public y getMenuView() {
        return this.f118b;
    }

    public o getPresenter() {
        return this.f119c;
    }

    public int getSelectedItemId() {
        return this.f118b.getSelectedItemId();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i0.w(this);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof s)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        s sVar = (s) parcelable;
        super.onRestoreInstanceState(sVar.f7980a);
        this.f117a.t(sVar.f116c);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, A3.s, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.f116c = bundle;
        this.f117a.v(bundle);
        return bVar;
    }

    public void setActiveIndicatorLabelPadding(int i6) {
        this.f118b.setActiveIndicatorLabelPadding(i6);
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        i0.t(this, f9);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f118b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z9) {
        this.f118b.setItemActiveIndicatorEnabled(z9);
    }

    public void setItemActiveIndicatorHeight(int i6) {
        this.f118b.setItemActiveIndicatorHeight(i6);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i6) {
        this.f118b.setItemActiveIndicatorMarginHorizontal(i6);
    }

    public void setItemActiveIndicatorShapeAppearance(k kVar) {
        this.f118b.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i6) {
        this.f118b.setItemActiveIndicatorWidth(i6);
    }

    public void setItemBackground(Drawable drawable) {
        this.f118b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i6) {
        this.f118b.setItemBackgroundRes(i6);
    }

    public void setItemIconSize(int i6) {
        this.f118b.setItemIconSize(i6);
    }

    public void setItemIconSizeRes(int i6) {
        setItemIconSize(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f118b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i6) {
        this.f118b.setItemPaddingBottom(i6);
    }

    public void setItemPaddingTop(int i6) {
        this.f118b.setItemPaddingTop(i6);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f118b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i6) {
        this.f118b.setItemTextAppearanceActive(i6);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z9) {
        this.f118b.setItemTextAppearanceActiveBoldEnabled(z9);
    }

    public void setItemTextAppearanceInactive(int i6) {
        this.f118b.setItemTextAppearanceInactive(i6);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f118b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i6) {
        b bVar = this.f118b;
        if (bVar.getLabelVisibilityMode() != i6) {
            bVar.setLabelVisibilityMode(i6);
            this.f119c.e(false);
        }
    }

    public void setOnItemSelectedListener(q qVar) {
        this.f121e = qVar;
    }

    public void setSelectedItemId(int i6) {
        j jVar = this.f117a;
        MenuItem findItem = jVar.findItem(i6);
        if (findItem != null && !jVar.q(findItem, this.f119c, 0)) {
            findItem.setChecked(true);
        }
    }

    public void setOnItemReselectedListener(p pVar) {
    }
}
