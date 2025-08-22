package E;

import B.d;
import B.i;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;

public abstract class c extends View {

    /* renamed from: a  reason: collision with root package name */
    public int[] f688a;

    /* renamed from: b  reason: collision with root package name */
    public int f689b;

    /* renamed from: c  reason: collision with root package name */
    public Context f690c;

    /* renamed from: d  reason: collision with root package name */
    public i f691d;

    /* renamed from: e  reason: collision with root package name */
    public String f692e;

    /* renamed from: f  reason: collision with root package name */
    public String f693f;

    /* renamed from: g  reason: collision with root package name */
    public HashMap f694g;

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x0082
            int r0 = r6.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x0082
        L_0x000a:
            android.content.Context r0 = r5.f690c
            if (r0 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.String r6 = r6.trim()
            android.view.ViewParent r1 = r5.getParent()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r2 = 0
            if (r1 == 0) goto L_0x0023
            android.view.ViewParent r1 = r5.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            boolean r3 = r5.isInEditMode()
            if (r3 == 0) goto L_0x004d
            if (r1 == 0) goto L_0x004d
            boolean r3 = r6 instanceof java.lang.String
            if (r3 == 0) goto L_0x0041
            java.util.HashMap r3 = r1.f7174m
            if (r3 == 0) goto L_0x0041
            boolean r3 = r3.containsKey(r6)
            if (r3 == 0) goto L_0x0041
            java.util.HashMap r3 = r1.f7174m
            java.lang.Object r3 = r3.get(r6)
            goto L_0x0042
        L_0x0041:
            r3 = r2
        L_0x0042:
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x004d
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L_0x004e
        L_0x004d:
            r3 = 0
        L_0x004e:
            if (r3 != 0) goto L_0x0056
            if (r1 == 0) goto L_0x0056
            int r3 = r5.f(r1, r6)
        L_0x0056:
            if (r3 != 0) goto L_0x0064
            java.lang.Class<E.r> r1 = E.r.class
            java.lang.reflect.Field r1 = r1.getField(r6)     // Catch:{ Exception -> 0x0063 }
            int r3 = r1.getInt(r2)     // Catch:{ Exception -> 0x0063 }
            goto L_0x0064
        L_0x0063:
        L_0x0064:
            if (r3 != 0) goto L_0x0074
            android.content.res.Resources r1 = r0.getResources()
            java.lang.String r2 = "id"
            java.lang.String r0 = r0.getPackageName()
            int r3 = r1.getIdentifier(r6, r2, r0)
        L_0x0074:
            if (r3 == 0) goto L_0x0082
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.HashMap r1 = r5.f694g
            r1.put(r0, r6)
            r5.b(r3)
        L_0x0082:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E.c.a(java.lang.String):void");
    }

    public final void b(int i6) {
        if (i6 != getId()) {
            int i9 = this.f689b + 1;
            int[] iArr = this.f688a;
            if (i9 > iArr.length) {
                this.f688a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f688a;
            int i10 = this.f689b;
            iArr2[i10] = i6;
            this.f689b = i10 + 1;
        }
    }

    public final void c(String str) {
        ConstraintLayout constraintLayout;
        if (str != null && str.length() != 0 && this.f690c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            } else {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                int childCount = constraintLayout.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = constraintLayout.getChildAt(i6);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if ((layoutParams instanceof e) && trim.equals(((e) layoutParams).f719Y) && childAt.getId() != -1) {
                        b(childAt.getId());
                    }
                }
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i6 = 0; i6 < this.f689b; i6++) {
            View view = (View) constraintLayout.f7163a.get(this.f688a[i6]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || (resources = this.f690c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f889b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f692e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f693f = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f688a, this.f689b);
    }

    public abstract void h(d dVar, boolean z9);

    public final void i() {
        if (this.f691d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof e) {
                ((e) layoutParams).f749p0 = this.f691d;
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f692e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f693f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public void onMeasure(int i6, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f692e = str;
        if (str != null) {
            int i6 = 0;
            this.f689b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i6);
                if (indexOf == -1) {
                    a(str.substring(i6));
                    return;
                } else {
                    a(str.substring(i6, indexOf));
                    i6 = indexOf + 1;
                }
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f693f = str;
        if (str != null) {
            int i6 = 0;
            this.f689b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i6);
                if (indexOf == -1) {
                    c(str.substring(i6));
                    return;
                } else {
                    c(str.substring(i6, indexOf));
                    i6 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f692e = null;
        this.f689b = 0;
        for (int b9 : iArr) {
            b(b9);
        }
    }

    public final void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f692e == null) {
            b(i6);
        }
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public final void onDraw(Canvas canvas) {
    }
}
