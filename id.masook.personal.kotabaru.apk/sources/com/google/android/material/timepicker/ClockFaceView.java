package com.google.android.material.timepicker;

import E.j;
import E.k;
import E.o;
import K.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bumptech.glide.d;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ClockFaceView extends e implements d {

    /* renamed from: A  reason: collision with root package name */
    public final float[] f14260A;

    /* renamed from: B  reason: collision with root package name */
    public final int f14261B;

    /* renamed from: C  reason: collision with root package name */
    public final int f14262C;

    /* renamed from: D  reason: collision with root package name */
    public final int f14263D;

    /* renamed from: E  reason: collision with root package name */
    public final int f14264E;

    /* renamed from: F  reason: collision with root package name */
    public final String[] f14265F;

    /* renamed from: G  reason: collision with root package name */
    public float f14266G;

    /* renamed from: H  reason: collision with root package name */
    public final ColorStateList f14267H;

    /* renamed from: t  reason: collision with root package name */
    public final ClockHandView f14268t;

    /* renamed from: u  reason: collision with root package name */
    public final Rect f14269u = new Rect();

    /* renamed from: v  reason: collision with root package name */
    public final RectF f14270v = new RectF();

    /* renamed from: w  reason: collision with root package name */
    public final Rect f14271w = new Rect();
    public final SparseArray x;

    /* renamed from: y  reason: collision with root package name */
    public final c f14272y;

    /* renamed from: z  reason: collision with root package name */
    public final int[] f14273z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SparseArray sparseArray = new SparseArray();
        this.x = sparseArray;
        this.f14260A = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16326h, R.attr.materialClockStyle, 2131887224);
        Resources resources = getResources();
        ColorStateList j = d.j(context, obtainStyledAttributes, 1);
        this.f14267H = j;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f14268t = clockHandView;
        this.f14261B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = j.getColorForState(new int[]{16842913}, j.getDefaultColor());
        this.f14273z = new int[]{colorForState, colorForState, j.getDefaultColor()};
        clockHandView.f14276c.add(this);
        int defaultColor = e.d(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList j5 = d.j(context, obtainStyledAttributes, 0);
        setBackgroundColor(j5 != null ? j5.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f14272y = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f14265F = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z9 = false;
        for (int i6 = 0; i6 < Math.max(this.f14265F.length, size); i6++) {
            TextView textView = (TextView) sparseArray.get(i6);
            if (i6 >= this.f14265F.length) {
                removeView(textView);
                sparseArray.remove(i6);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, this, false);
                    sparseArray.put(i6, textView);
                    addView(textView);
                }
                textView.setText(this.f14265F[i6]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i6));
                int i9 = (i6 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i9));
                z9 = i9 > 1 ? true : z9;
                ViewCompat.b0(textView, this.f14272y);
                textView.setTextColor(this.f14267H);
            }
        }
        ClockHandView clockHandView2 = this.f14268t;
        if (clockHandView2.f14275b && !z9) {
            clockHandView2.f14285m = 1;
        }
        clockHandView2.f14275b = z9;
        clockHandView2.invalidate();
        this.f14262C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f14263D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f14264E = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    public final void m() {
        int i6;
        o oVar = new o();
        oVar.b(this);
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i10 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i10 == null) {
                    i10 = 1;
                }
                if (!hashMap.containsKey(i10)) {
                    hashMap.put(i10, new ArrayList());
                }
                ((List) hashMap.get(i10)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List<View> list = (List) entry.getValue();
            if (((Integer) entry.getKey()).intValue() == 2) {
                i6 = Math.round(((float) this.f14292r) * 0.66f);
            } else {
                i6 = this.f14292r;
            }
            float f9 = 0.0f;
            for (View id2 : list) {
                int id3 = id2.getId();
                HashMap hashMap2 = oVar.f886c;
                if (!hashMap2.containsKey(Integer.valueOf(id3))) {
                    hashMap2.put(Integer.valueOf(id3), new j());
                }
                k kVar = ((j) hashMap2.get(Integer.valueOf(id3))).f789d;
                kVar.f854z = R.id.circle_center;
                kVar.f793A = i6;
                kVar.f794B = f9;
                f9 += 360.0f / ((float) list.size());
            }
        }
        oVar.a(this);
        setConstraintSet((o) null);
        requestLayout();
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.x;
            if (i11 < sparseArray.size()) {
                ((TextView) sparseArray.get(i11)).setVisibility(0);
                i11++;
            } else {
                return;
            }
        }
    }

    public final void n() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        boolean z9;
        RadialGradient radialGradient;
        RectF rectF2 = this.f14268t.f14280g;
        float f9 = Float.MAX_VALUE;
        TextView textView = null;
        int i6 = 0;
        while (true) {
            sparseArray = this.x;
            int size = sparseArray.size();
            rectF = this.f14270v;
            rect = this.f14269u;
            if (i6 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i6);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f9) {
                    textView = textView2;
                    f9 = height;
                }
            }
            i6++;
        }
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            TextView textView3 = (TextView) sparseArray.get(i9);
            if (textView3 != null) {
                if (textView3 == textView) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                textView3.setSelected(z9);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.f14271w;
                textView3.getLineBounds(0, rect2);
                rectF.inset((float) rect2.left, (float) rect2.top);
                if (!RectF.intersects(rectF2, rectF)) {
                    radialGradient = null;
                } else {
                    radialGradient = new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f14273z, this.f14260A, Shader.TileMode.CLAMP);
                }
                textView3.getPaint().setShader(radialGradient);
                textView3.invalidate();
            }
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo).d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(1, this.f14265F.length, false, 1));
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        n();
    }

    public final void onMeasure(int i6, int i9) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (((float) this.f14264E) / Math.max(Math.max(((float) this.f14262C) / ((float) displayMetrics.heightPixels), ((float) this.f14263D) / ((float) displayMetrics.widthPixels)), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
