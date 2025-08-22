package com.google.android.material.button;

import F3.j;
import F3.k;
import M3.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.timepicker.f;
import g3.C0975a;
import h0.C1015a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import o3.C1497a;
import o3.C1500d;
import o3.C1501e;
import o3.C1502f;
import y3.D;

public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f13884k = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13885a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final C1015a f13886b = new C1015a((Object) this);

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashSet f13887c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    public final C1500d f13888d = new C1500d(this);

    /* renamed from: e  reason: collision with root package name */
    public Integer[] f13889e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13890f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13891g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13892h;

    /* renamed from: i  reason: collision with root package name */
    public final int f13893i;
    public HashSet j = new HashSet();

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, 2131887164), attributeSet, R.attr.materialButtonToggleGroupStyle);
        TypedArray h5 = D.h(getContext(), attributeSet, C0975a.f16335r, R.attr.materialButtonToggleGroupStyle, 2131887164, new int[0]);
        setSingleSelection(h5.getBoolean(3, false));
        this.f13893i = h5.getResourceId(1, -1);
        this.f13892h = h5.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(h5.getBoolean(0, true));
        h5.recycle();
        ViewCompat.j0(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (c(i6)) {
                return i6;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i6 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if ((getChildAt(i9) instanceof MaterialButton) && c(i9)) {
                i6++;
            }
        }
        return i6;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.f());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f13886b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i6 = firstVisibleChildIndex + 1; i6 < getChildCount(); i6++) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i6);
                int min = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i6 - 1)).getStrokeWidth());
                ViewGroup.LayoutParams layoutParams2 = materialButton.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
                }
                if (getOrientation() == 0) {
                    layoutParams.setMarginEnd(0);
                    layoutParams.setMarginStart(-min);
                    layoutParams.topMargin = 0;
                } else {
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = -min;
                    layoutParams.setMarginStart(0);
                }
                materialButton.setLayoutParams(layoutParams);
            }
            if (getChildCount() != 0 && firstVisibleChildIndex != -1) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
                if (getOrientation() == 1) {
                    layoutParams3.topMargin = 0;
                    layoutParams3.bottomMargin = 0;
                    return;
                }
                layoutParams3.setMarginEnd(0);
                layoutParams3.setMarginStart(0);
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
            }
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i6, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            setupButtonChild(materialButton);
            b(materialButton.getId(), materialButton.f13873C);
            k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.f13885a.add(new C1502f(shapeAppearanceModel.f1247e, shapeAppearanceModel.f1250h, shapeAppearanceModel.f1248f, shapeAppearanceModel.f1249g));
            materialButton.setEnabled(isEnabled());
            ViewCompat.b0(materialButton, new C1501e(this));
        }
    }

    public final void b(int i6, boolean z9) {
        if (i6 != -1) {
            HashSet hashSet = new HashSet(this.j);
            if (z9 && !hashSet.contains(Integer.valueOf(i6))) {
                if (this.f13891g && !hashSet.isEmpty()) {
                    hashSet.clear();
                }
                hashSet.add(Integer.valueOf(i6));
            } else if (!z9 && hashSet.contains(Integer.valueOf(i6))) {
                if (!this.f13892h || hashSet.size() > 1) {
                    hashSet.remove(Integer.valueOf(i6));
                }
            } else {
                return;
            }
            d(hashSet);
        }
    }

    public final boolean c(int i6) {
        if (getChildAt(i6).getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void d(Set set) {
        HashSet hashSet = this.j;
        this.j = new HashSet(set);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id2 = ((MaterialButton) getChildAt(i6)).getId();
            boolean contains = set.contains(Integer.valueOf(id2));
            View findViewById = findViewById(id2);
            if (findViewById instanceof MaterialButton) {
                this.f13890f = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.f13890f = false;
            }
            if (hashSet.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                set.contains(Integer.valueOf(id2));
                Iterator it = this.f13887c.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a();
                }
            }
        }
        invalidate();
    }

    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f13888d);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            treeMap.put((MaterialButton) getChildAt(i6), Integer.valueOf(i6));
        }
        this.f13889e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        boolean z9;
        C1502f fVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i6 = 0; i6 < childCount; i6++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i6);
            if (materialButton.getVisibility() != 8) {
                j f9 = materialButton.getShapeAppearanceModel().f();
                C1502f fVar2 = (C1502f) this.f13885a.get(i6);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    if (getOrientation() == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    F3.a aVar = C1502f.f21285e;
                    if (i6 == firstVisibleChildIndex) {
                        if (!z9) {
                            fVar = new C1502f(fVar2.f21286a, aVar, fVar2.f21287b, aVar);
                        } else if (D.g(this)) {
                            fVar = new C1502f(aVar, aVar, fVar2.f21287b, fVar2.f21288c);
                        } else {
                            fVar = new C1502f(fVar2.f21286a, fVar2.f21289d, aVar, aVar);
                        }
                    } else if (i6 != lastVisibleChildIndex) {
                        fVar2 = null;
                    } else if (!z9) {
                        fVar = new C1502f(aVar, fVar2.f21289d, aVar, fVar2.f21288c);
                    } else if (D.g(this)) {
                        fVar = new C1502f(fVar2.f21286a, fVar2.f21289d, aVar, aVar);
                    } else {
                        fVar = new C1502f(aVar, aVar, fVar2.f21287b, fVar2.f21288c);
                    }
                    fVar2 = fVar;
                }
                if (fVar2 == null) {
                    f9.f1235e = new F3.a(0.0f);
                    f9.f1236f = new F3.a(0.0f);
                    f9.f1237g = new F3.a(0.0f);
                    f9.f1238h = new F3.a(0.0f);
                } else {
                    f9.f1235e = fVar2.f21286a;
                    f9.f1238h = fVar2.f21289d;
                    f9.f1236f = fVar2.f21287b;
                    f9.f1237g = fVar2.f21288c;
                }
                materialButton.setShapeAppearanceModel(f9.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f13891g || this.j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            int id2 = ((MaterialButton) getChildAt(i6)).getId();
            if (this.j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    public final int getChildDrawingOrder(int i6, int i9) {
        Integer[] numArr = this.f13889e;
        if (numArr == null || i9 >= numArr.length) {
            return i9;
        }
        return numArr[i9].intValue();
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f13893i;
        if (i6 != -1) {
            d(Collections.singleton(Integer.valueOf(i6)));
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
        int visibleButtonCount = getVisibleButtonCount();
        if (this.f13891g) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        F02.d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(1, visibleButtonCount, false, i6));
    }

    public final void onMeasure(int i6, int i9) {
        e();
        a();
        super.onMeasure(i6, i9);
    }

    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal((C1497a) null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f13885a.remove(indexOfChild);
        }
        e();
        a();
    }

    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((MaterialButton) getChildAt(i6)).setEnabled(z9);
        }
    }

    public void setSelectionRequired(boolean z9) {
        this.f13892h = z9;
    }

    public void setSingleSelection(boolean z9) {
        if (this.f13891g != z9) {
            this.f13891g = z9;
            d(new HashSet());
        }
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((MaterialButton) getChildAt(i6)).setA11yClassName((this.f13891g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }
}
