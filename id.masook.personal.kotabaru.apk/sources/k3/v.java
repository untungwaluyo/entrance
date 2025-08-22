package K3;

import F3.g;
import F5.i;
import M3.a;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.bumptech.glide.d;
import com.google.android.material.textfield.TextInputLayout;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import java.util.List;
import java.util.Locale;
import p.C1541o;
import p.C1555v0;
import y3.D;

public final class v extends C1541o {

    /* renamed from: e  reason: collision with root package name */
    public final C1555v0 f3515e;

    /* renamed from: f  reason: collision with root package name */
    public final AccessibilityManager f3516f;

    /* renamed from: g  reason: collision with root package name */
    public final Rect f3517g = new Rect();

    /* renamed from: h  reason: collision with root package name */
    public final int f3518h;

    /* renamed from: i  reason: collision with root package name */
    public final float f3519i;
    public ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public int f3520k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f3521l;

    public v(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        Context context2 = getContext();
        TypedArray h5 = D.h(context2, attributeSet, C0975a.f16333p, R.attr.autoCompleteTextViewStyle, 2131886864, new int[0]);
        if (h5.hasValue(0) && h5.getInt(0, 0) == 0) {
            setKeyListener((KeyListener) null);
        }
        this.f3518h = h5.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f3519i = (float) h5.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (h5.hasValue(2)) {
            this.j = ColorStateList.valueOf(h5.getColor(2, 0));
        }
        this.f3520k = h5.getColor(4, 0);
        this.f3521l = d.j(context2, h5, 5);
        this.f3516f = (AccessibilityManager) context2.getSystemService("accessibility");
        C1555v0 v0Var = new C1555v0(context2, (AttributeSet) null, R.attr.listPopupWindowStyle);
        this.f3515e = v0Var;
        v0Var.f21933y = true;
        v0Var.f21934z.setFocusable(true);
        v0Var.f21924o = this;
        v0Var.f21934z.setInputMethodMode(2);
        v0Var.p(getAdapter());
        v0Var.f21925p = new i(this, 1);
        if (h5.hasValue(6)) {
            setSimpleItems(h5.getResourceId(6, 0));
        }
        h5.recycle();
    }

    public static void a(v vVar, Object obj) {
        vVar.setText(vVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f3516f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            if (!(accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null)) {
                for (AccessibilityServiceInfo next : enabledAccessibilityServiceList) {
                    if (next.getSettingsActivityName() == null || !next.getSettingsActivityName().contains("SwitchAccess")) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void dismissDropDown() {
        if (c()) {
            this.f3515e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.j;
    }

    public CharSequence getHint() {
        TextInputLayout b9 = b();
        if (b9 == null || !b9.f14194E) {
            return super.getHint();
        }
        return b9.getHint();
    }

    public float getPopupElevation() {
        return this.f3519i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f3520k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f3521l;
    }

    public final void onAttachedToWindow() {
        String str;
        super.onAttachedToWindow();
        TextInputLayout b9 = b();
        if (b9 != null && b9.f14194E && super.getHint() == null) {
            String str2 = Build.MANUFACTURER;
            if (str2 != null) {
                str = str2.toLowerCase(Locale.ENGLISH);
            } else {
                str = "";
            }
            if (str.equals("meizu")) {
                setHint("");
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3515e.dismiss();
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        super.onMeasure(i6, i9);
        if (View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b9 = b();
            int i11 = 0;
            if (!(adapter == null || b9 == null)) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C1555v0 v0Var = this.f3515e;
                if (!v0Var.f21934z.isShowing()) {
                    i10 = -1;
                } else {
                    i10 = v0Var.f21913c.getSelectedItemPosition();
                }
                int min = Math.min(adapter.getCount(), Math.max(0, i10) + 15);
                View view = null;
                int i12 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i11) {
                        view = null;
                        i11 = itemViewType;
                    }
                    view = adapter.getView(max, view, b9);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i12 = Math.max(i12, view.getMeasuredWidth());
                }
                Drawable background = v0Var.f21934z.getBackground();
                if (background != null) {
                    Rect rect = this.f3517g;
                    background.getPadding(rect);
                    i12 += rect.left + rect.right;
                }
                i11 = b9.getEndIconView().getMeasuredWidth() + i12;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i11), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    public final void onWindowFocusChanged(boolean z9) {
        if (!c()) {
            super.onWindowFocusChanged(z9);
        }
    }

    public <T extends ListAdapter & Filterable> void setAdapter(T t2) {
        super.setAdapter(t2);
        this.f3515e.p(getAdapter());
    }

    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C1555v0 v0Var = this.f3515e;
        if (v0Var != null) {
            v0Var.h(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i6) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i6));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof g) {
            ((g) dropDownBackground).l(this.j);
        }
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f3515e.f21926q = getOnItemSelectedListener();
    }

    public void setRawInputType(int i6) {
        super.setRawInputType(i6);
        TextInputLayout b9 = b();
        if (b9 != null) {
            b9.s();
        }
    }

    public void setSimpleItemSelectedColor(int i6) {
        this.f3520k = i6;
        if (getAdapter() instanceof u) {
            ((u) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f3521l = colorStateList;
        if (getAdapter() instanceof u) {
            ((u) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i6) {
        setSimpleItems(getResources().getStringArray(i6));
    }

    public final void showDropDown() {
        if (c()) {
            this.f3515e.c();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new u(this, getContext(), this.f3518h, strArr));
    }
}
