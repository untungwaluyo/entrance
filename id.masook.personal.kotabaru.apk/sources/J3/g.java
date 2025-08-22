package J3;

import F3.e;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.tabs.TabLayout;
import y3.D;

public final class g extends LinearLayout {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f3114d = 0;

    /* renamed from: a  reason: collision with root package name */
    public ValueAnimator f3115a;

    /* renamed from: b  reason: collision with root package name */
    public int f3116b = -1;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TabLayout f3117c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(TabLayout tabLayout, Context context) {
        super(context);
        this.f3117c = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i6) {
        TabLayout tabLayout = this.f3117c;
        if (tabLayout.f14157T == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i6);
            e eVar = tabLayout.f14146H;
            Drawable drawable = tabLayout.f14172o;
            eVar.getClass();
            RectF m4 = e.m(tabLayout, childAt);
            drawable.setBounds((int) m4.left, drawable.getBounds().top, (int) m4.right, drawable.getBounds().bottom);
            tabLayout.f14159a = i6;
        }
    }

    public final void b(int i6) {
        TabLayout tabLayout = this.f3117c;
        Rect bounds = tabLayout.f14172o.getBounds();
        tabLayout.f14172o.setBounds(bounds.left, 0, bounds.right, i6);
        requestLayout();
    }

    public final void c(View view, View view2, float f9) {
        TabLayout tabLayout = this.f3117c;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f14172o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f14172o.getBounds().bottom);
        } else {
            tabLayout.f14146H.p(tabLayout, view, view2, f9, tabLayout.f14172o);
        }
        ViewCompat.T(this);
    }

    public final void d(int i6, int i9, boolean z9) {
        TabLayout tabLayout = this.f3117c;
        if (tabLayout.f14159a != i6) {
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i6);
            if (childAt2 == null) {
                a(tabLayout.getSelectedTabPosition());
                return;
            }
            tabLayout.f14159a = i6;
            f fVar = new f(this, childAt, childAt2);
            if (z9) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f3115a = valueAnimator;
                valueAnimator.setInterpolator(tabLayout.f14147I);
                valueAnimator.setDuration((long) i9);
                valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
                valueAnimator.addUpdateListener(fVar);
                valueAnimator.start();
                return;
            }
            this.f3115a.removeAllUpdateListeners();
            this.f3115a.addUpdateListener(fVar);
        }
    }

    public final void draw(Canvas canvas) {
        int i6;
        TabLayout tabLayout = this.f3117c;
        int height = tabLayout.f14172o.getBounds().height();
        if (height < 0) {
            height = tabLayout.f14172o.getIntrinsicHeight();
        }
        int i9 = tabLayout.f14139A;
        if (i9 == 0) {
            i6 = getHeight() - height;
            height = getHeight();
        } else if (i9 != 1) {
            i6 = 0;
            if (i9 != 2) {
                if (i9 != 3) {
                    height = 0;
                } else {
                    height = getHeight();
                }
            }
        } else {
            i6 = (getHeight() - height) / 2;
            height = (getHeight() + height) / 2;
        }
        if (tabLayout.f14172o.getBounds().width() > 0) {
            Rect bounds = tabLayout.f14172o.getBounds();
            tabLayout.f14172o.setBounds(bounds.left, i6, bounds.right, height);
            tabLayout.f14172o.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        ValueAnimator valueAnimator = this.f3115a;
        TabLayout tabLayout = this.f3117c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (tabLayout.f14159a == -1) {
                tabLayout.f14159a = tabLayout.getSelectedTabPosition();
            }
            a(tabLayout.f14159a);
            return;
        }
        d(tabLayout.getSelectedTabPosition(), -1, false);
    }

    public final void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            TabLayout tabLayout = this.f3117c;
            boolean z9 = true;
            if (tabLayout.f14181y == 1 || tabLayout.f14140B == 2) {
                int childCount = getChildCount();
                int i10 = 0;
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if (childAt.getVisibility() == 0) {
                        i10 = Math.max(i10, childAt.getMeasuredWidth());
                    }
                }
                if (i10 > 0) {
                    if (i10 * childCount <= getMeasuredWidth() - (((int) D.e(getContext(), 16)) * 2)) {
                        boolean z10 = false;
                        for (int i12 = 0; i12 < childCount; i12++) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i12).getLayoutParams();
                            if (layoutParams.width != i10 || layoutParams.weight != 0.0f) {
                                layoutParams.width = i10;
                                layoutParams.weight = 0.0f;
                                z10 = true;
                            }
                        }
                        z9 = z10;
                    } else {
                        tabLayout.f14181y = 0;
                        tabLayout.j(false);
                    }
                    if (z9) {
                        super.onMeasure(i6, i9);
                    }
                }
            }
        }
    }

    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (Build.VERSION.SDK_INT < 23 && this.f3116b != i6) {
            requestLayout();
            this.f3116b = i6;
        }
    }
}
