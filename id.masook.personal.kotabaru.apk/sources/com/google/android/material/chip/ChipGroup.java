package com.google.android.material.chip;

import S0.c;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import io.sentry.C1261v1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import r3.e;
import r3.f;
import r3.g;
import r3.h;
import y3.C1877d;
import y3.C1880g;

public class ChipGroup extends C1877d {

    /* renamed from: e  reason: collision with root package name */
    public int f13917e;

    /* renamed from: f  reason: collision with root package name */
    public int f13918f;

    /* renamed from: g  reason: collision with root package name */
    public g f13919g;

    /* renamed from: h  reason: collision with root package name */
    public final c f13920h;

    /* renamed from: i  reason: collision with root package name */
    public final int f13921i;
    public final h j;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ChipGroup(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            r9 = this;
            r3 = 2130903244(0x7f0300cc, float:1.74133E38)
            r0 = 2131887150(0x7f12042e, float:1.9408899E38)
            android.content.Context r10 = M3.a.a(r10, r11, r3, r0)
            r9.<init>(r10, r11, r3)
            r6 = 0
            r9.f24459c = r6
            android.content.res.Resources$Theme r10 = r10.getTheme()
            int[] r0 = g3.C0975a.f16330m
            android.content.res.TypedArray r10 = r10.obtainStyledAttributes(r11, r0, r6, r6)
            r7 = 1
            int r0 = r10.getDimensionPixelSize(r7, r6)
            r9.f24457a = r0
            int r0 = r10.getDimensionPixelSize(r6, r6)
            r9.f24458b = r0
            r10.recycle()
            S0.c r10 = new S0.c
            r10.<init>()
            r9.f13920h = r10
            r3.h r8 = new r3.h
            r8.<init>(r9)
            r9.j = r8
            android.content.Context r0 = r9.getContext()
            int[] r2 = g3.C0975a.f16325g
            r4 = 2131887150(0x7f12042e, float:1.9408899E38)
            int[] r5 = new int[r6]
            r1 = r11
            android.content.res.TypedArray r11 = y3.D.h(r0, r1, r2, r3, r4, r5)
            int r0 = r11.getDimensionPixelOffset(r7, r6)
            r1 = 2
            int r1 = r11.getDimensionPixelOffset(r1, r0)
            r9.setChipSpacingHorizontal(r1)
            r1 = 3
            int r0 = r11.getDimensionPixelOffset(r1, r0)
            r9.setChipSpacingVertical(r0)
            r0 = 5
            boolean r0 = r11.getBoolean(r0, r6)
            r9.setSingleLine((boolean) r0)
            r0 = 6
            boolean r0 = r11.getBoolean(r0, r6)
            r9.setSingleSelection((boolean) r0)
            r0 = 4
            boolean r0 = r11.getBoolean(r0, r6)
            r9.setSelectionRequired(r0)
            r0 = -1
            int r0 = r11.getResourceId(r6, r0)
            r9.f13921i = r0
            r11.recycle()
            i.w r11 = new i.w
            r0 = 11
            r11.<init>(r9, r0)
            r10.f5262e = r11
            super.setOnHierarchyChangeListener(r8)
            androidx.core.view.ViewCompat.j0(r9, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.ChipGroup.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private int getVisibleChipCount() {
        int i6 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if ((getChildAt(i9) instanceof Chip) && getChildAt(i9).getVisibility() == 0) {
                i6++;
            }
        }
        return i6;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof e)) {
            return false;
        }
        return true;
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f13920h.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f13920h.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f13917e;
    }

    public int getChipSpacingVertical() {
        return this.f13918f;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f13921i;
        if (i6 != -1) {
            c cVar = this.f13920h;
            C1880g gVar = (C1880g) ((HashMap) cVar.f5260c).get(Integer.valueOf(i6));
            if (gVar != null && cVar.a(gVar)) {
                cVar.d();
            }
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        int i9;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
        if (this.f24459c) {
            i6 = getVisibleChipCount();
        } else {
            i6 = -1;
        }
        int rowCount = getRowCount();
        if (this.f13920h.f5258a) {
            i9 = 1;
        } else {
            i9 = 2;
        }
        F02.d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(rowCount, i6, false, i9));
    }

    public void setChipSpacing(int i6) {
        setChipSpacingHorizontal(i6);
        setChipSpacingVertical(i6);
    }

    public void setChipSpacingHorizontal(int i6) {
        if (this.f13917e != i6) {
            this.f13917e = i6;
            setItemSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i6) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingResource(int i6) {
        setChipSpacing(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingVertical(int i6) {
        if (this.f13918f != i6) {
            this.f13918f = i6;
            setLineSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i6) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i6));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i6) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(f fVar) {
        if (fVar == null) {
            setOnCheckedStateChangeListener((g) null);
        } else {
            setOnCheckedStateChangeListener(new C1261v1((Object) this));
        }
    }

    public void setOnCheckedStateChangeListener(g gVar) {
        this.f13919g = gVar;
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.j.f22859a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z9) {
        this.f13920h.f5259b = z9;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(boolean z9) {
        super.setSingleLine(z9);
    }

    public void setSingleSelection(boolean z9) {
        c cVar = this.f13920h;
        if (cVar.f5258a != z9) {
            cVar.f5258a = z9;
            boolean isEmpty = ((HashSet) cVar.f5261d).isEmpty();
            for (C1880g e9 : ((HashMap) cVar.f5260c).values()) {
                cVar.e(e9, false);
            }
            if (!isEmpty) {
                cVar.d();
            }
        }
    }

    public void setSingleLine(int i6) {
        setSingleLine(getResources().getBoolean(i6));
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }
}
