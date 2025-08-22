package m3;

import A3.l;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import o.k;

public final class b extends l {

    /* renamed from: H  reason: collision with root package name */
    public final int f20554H;

    /* renamed from: I  reason: collision with root package name */
    public final int f20555I;

    /* renamed from: J  reason: collision with root package name */
    public final int f20556J;

    /* renamed from: K  reason: collision with root package name */
    public final int f20557K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f20558L;

    /* renamed from: M  reason: collision with root package name */
    public final ArrayList f20559M = new ArrayList();

    public b(Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f20554H = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.f20555I = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.f20556J = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.f20557K = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int i12 = i10 - i6;
        int i13 = i11 - i9;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.s(this) == 1) {
                    int i16 = i12 - i14;
                    childAt.layout(i16 - childAt.getMeasuredWidth(), 0, i16, i13);
                } else {
                    childAt.layout(i14, 0, childAt.getMeasuredWidth() + i14, i13);
                }
                i14 += childAt.getMeasuredWidth();
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        boolean z9;
        int i10;
        int i11;
        int i12;
        k menu = getMenu();
        int size = View.MeasureSpec.getSize(i6);
        int size2 = menu.l().size();
        int childCount = getChildCount();
        ArrayList arrayList = this.f20559M;
        arrayList.clear();
        int size3 = View.MeasureSpec.getSize(i9);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        int labelVisibilityMode = getLabelVisibilityMode();
        int i13 = 1;
        if (labelVisibilityMode != -1 ? labelVisibilityMode != 0 : size2 <= 3) {
            z9 = false;
        } else {
            z9 = true;
        }
        int i14 = this.f20556J;
        if (!z9 || !this.f20558L) {
            if (size2 != 0) {
                i13 = size2;
            }
            int min = Math.min(size / i13, i14);
            int i15 = size - (size2 * min);
            for (int i16 = 0; i16 < childCount; i16++) {
                if (getChildAt(i16).getVisibility() == 8) {
                    i10 = 0;
                } else if (i15 > 0) {
                    i10 = min + 1;
                    i15--;
                } else {
                    i10 = min;
                }
                arrayList.add(Integer.valueOf(i10));
            }
        } else {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int i17 = this.f20557K;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), makeMeasureSpec);
                i17 = Math.max(i17, childAt.getMeasuredWidth());
            }
            if (childAt.getVisibility() != 8) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            int i18 = size2 - i11;
            int min2 = Math.min(size - (this.f20555I * i18), Math.min(i17, i14));
            int i19 = size - min2;
            if (i18 != 0) {
                i13 = i18;
            }
            int min3 = Math.min(i19 / i13, this.f20554H);
            int i20 = i19 - (i18 * min3);
            for (int i21 = 0; i21 < childCount; i21++) {
                if (getChildAt(i21).getVisibility() != 8) {
                    if (i21 == getSelectedItemPosition()) {
                        i12 = min2;
                    } else {
                        i12 = min3;
                    }
                    if (i20 > 0) {
                        i12++;
                        i20--;
                    }
                } else {
                    i12 = 0;
                }
                arrayList.add(Integer.valueOf(i12));
            }
        }
        int i22 = 0;
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt2 = getChildAt(i23);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i23)).intValue(), 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i22 = childAt2.getMeasuredWidth() + i22;
            }
        }
        setMeasuredDimension(i22, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z9) {
        this.f20558L = z9;
    }
}
