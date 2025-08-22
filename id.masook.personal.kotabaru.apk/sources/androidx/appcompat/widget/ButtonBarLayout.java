package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import h.C1014a;
import id.masook.personal.kotabaru.R;

public class ButtonBarLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6994a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6995b;

    /* renamed from: c  reason: collision with root package name */
    public int f6996c = -1;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = C1014a.f16814k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        ViewCompat.a0(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        this.f6994a = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f6994a);
        }
    }

    private void setStacked(boolean z9) {
        int i6;
        int i9;
        if (this.f6995b == z9) {
            return;
        }
        if (!z9 || this.f6994a) {
            this.f6995b = z9;
            setOrientation(z9 ? 1 : 0);
            if (z9) {
                i6 = 8388613;
            } else {
                i6 = 80;
            }
            setGravity(i6);
            View findViewById = findViewById(R.id.spacer);
            if (findViewById != null) {
                if (z9) {
                    i9 = 8;
                } else {
                    i9 = 4;
                }
                findViewById.setVisibility(i9);
            }
            for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                bringChildToFront(getChildAt(childCount));
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        boolean z9;
        int i10;
        int i11;
        int size = View.MeasureSpec.getSize(i6);
        int i12 = 0;
        if (this.f6994a) {
            if (size > this.f6996c && this.f6995b) {
                setStacked(false);
            }
            this.f6996c = size;
        }
        if (this.f6995b || View.MeasureSpec.getMode(i6) != 1073741824) {
            i10 = i6;
            z9 = false;
        } else {
            i10 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z9 = true;
        }
        super.onMeasure(i10, i9);
        if (this.f6994a && !this.f6995b && (getMeasuredWidthAndState() & -16777216) == 16777216) {
            setStacked(true);
            z9 = true;
        }
        if (z9) {
            super.onMeasure(i6, i9);
        }
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            i11 = -1;
            if (i13 >= childCount) {
                i13 = -1;
                break;
            } else if (getChildAt(i13).getVisibility() == 0) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 >= 0) {
            View childAt = getChildAt(i13);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f6995b) {
                int i14 = i13 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i14 >= childCount2) {
                        break;
                    } else if (getChildAt(i14).getVisibility() == 0) {
                        i11 = i14;
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i11 >= 0) {
                    i12 = getChildAt(i11).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    i12 = measuredHeight;
                }
            } else {
                i12 = getPaddingBottom() + measuredHeight;
            }
        }
        if (ViewCompat.t(this) != i12) {
            setMinimumHeight(i12);
            if (i9 == 0) {
                super.onMeasure(i6, i9);
            }
        }
    }

    public void setAllowStacking(boolean z9) {
        if (this.f6994a != z9) {
            this.f6994a = z9;
            if (!z9 && this.f6995b) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
