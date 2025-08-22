package y3;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.ChipGroup;
import id.masook.personal.kotabaru.R;

/* renamed from: y3.d  reason: case insensitive filesystem */
public abstract class C1877d extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public int f24457a;

    /* renamed from: b  reason: collision with root package name */
    public int f24458b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f24459c;

    /* renamed from: d  reason: collision with root package name */
    public int f24460d;

    public int getItemSpacing() {
        return this.f24458b;
    }

    public int getLineSpacing() {
        return this.f24457a;
    }

    public int getRowCount() {
        return this.f24460d;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        if (getChildCount() == 0) {
            this.f24460d = 0;
            return;
        }
        this.f24460d = 1;
        if (ViewCompat.s(this) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = getPaddingRight();
        } else {
            i12 = getPaddingLeft();
        }
        if (z10) {
            i13 = getPaddingLeft();
        } else {
            i13 = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int i16 = (i10 - i6) - i13;
        int i17 = i12;
        int i18 = paddingTop;
        for (int i19 = 0; i19 < getChildCount(); i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i14 = marginLayoutParams.getMarginStart();
                    i15 = marginLayoutParams.getMarginEnd();
                } else {
                    i15 = 0;
                    i14 = 0;
                }
                int measuredWidth = childAt.getMeasuredWidth() + i17 + i14;
                if (!this.f24459c && measuredWidth > i16) {
                    i18 = this.f24457a + paddingTop;
                    this.f24460d++;
                    i17 = i12;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f24460d - 1));
                int i20 = i17 + i14;
                int measuredWidth2 = childAt.getMeasuredWidth() + i20;
                int measuredHeight = childAt.getMeasuredHeight() + i18;
                if (z10) {
                    childAt.layout(i16 - measuredWidth2, i18, (i16 - i17) - i14, measuredHeight);
                } else {
                    childAt.layout(i20, i18, measuredWidth2, measuredHeight);
                }
                i17 += childAt.getMeasuredWidth() + i14 + i15 + this.f24458b;
                paddingTop = measuredHeight;
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i9);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = size;
        } else {
            i10 = Integer.MAX_VALUE;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i10 - getPaddingRight();
        int i15 = paddingTop;
        int i16 = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                int i18 = i6;
                int i19 = i9;
            } else {
                measureChild(childAt, i6, i9);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i13 = 0;
                    i12 = 0;
                }
                int i20 = paddingLeft;
                if (childAt.getMeasuredWidth() + paddingLeft + i12 <= paddingRight || ((ChipGroup) this).f24459c) {
                    i14 = i20;
                } else {
                    i14 = getPaddingLeft();
                    i15 = this.f24457a + paddingTop;
                }
                int measuredWidth = childAt.getMeasuredWidth() + i14 + i12;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (measuredWidth > i16) {
                    i16 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i12 + i13 + this.f24458b + i14;
                if (i17 == getChildCount() - 1) {
                    i16 += i13;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i16;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i11 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i11 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i11) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i6) {
        this.f24458b = i6;
    }

    public void setLineSpacing(int i6) {
        this.f24457a = i6;
    }

    public void setSingleLine(boolean z9) {
        this.f24459c = z9;
    }
}
