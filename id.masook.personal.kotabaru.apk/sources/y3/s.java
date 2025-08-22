package y3;

import A3.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import o.C;
import o.m;
import o.w;

public final class s implements w {

    /* renamed from: A  reason: collision with root package name */
    public int f24479A;

    /* renamed from: B  reason: collision with root package name */
    public int f24480B = -1;

    /* renamed from: C  reason: collision with root package name */
    public final k f24481C = new k(this, 8);

    /* renamed from: a  reason: collision with root package name */
    public NavigationMenuView f24482a;

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f24483b;

    /* renamed from: c  reason: collision with root package name */
    public o.k f24484c;

    /* renamed from: d  reason: collision with root package name */
    public int f24485d;

    /* renamed from: e  reason: collision with root package name */
    public k f24486e;

    /* renamed from: f  reason: collision with root package name */
    public LayoutInflater f24487f;

    /* renamed from: g  reason: collision with root package name */
    public int f24488g = 0;

    /* renamed from: h  reason: collision with root package name */
    public ColorStateList f24489h;

    /* renamed from: i  reason: collision with root package name */
    public int f24490i = 0;
    public boolean j = true;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f24491k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f24492l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f24493m;

    /* renamed from: n  reason: collision with root package name */
    public RippleDrawable f24494n;

    /* renamed from: o  reason: collision with root package name */
    public int f24495o;

    /* renamed from: p  reason: collision with root package name */
    public int f24496p;

    /* renamed from: q  reason: collision with root package name */
    public int f24497q;

    /* renamed from: r  reason: collision with root package name */
    public int f24498r;

    /* renamed from: s  reason: collision with root package name */
    public int f24499s;

    /* renamed from: t  reason: collision with root package name */
    public int f24500t;

    /* renamed from: u  reason: collision with root package name */
    public int f24501u;

    /* renamed from: v  reason: collision with root package name */
    public int f24502v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f24503w;
    public boolean x = true;

    /* renamed from: y  reason: collision with root package name */
    public int f24504y;

    /* renamed from: z  reason: collision with root package name */
    public int f24505z;

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        r2 = ((y3.o) r2).f24476a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(android.os.Parcelable r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof android.os.Bundle
            if (r0 == 0) goto L_0x0095
            android.os.Bundle r10 = (android.os.Bundle) r10
            java.lang.String r0 = "android:menu:list"
            android.util.SparseArray r0 = r10.getSparseParcelableArray(r0)
            if (r0 == 0) goto L_0x0013
            com.google.android.material.internal.NavigationMenuView r1 = r9.f24482a
            r1.restoreHierarchyState(r0)
        L_0x0013:
            java.lang.String r0 = "android:menu:adapter"
            android.os.Bundle r0 = r10.getBundle(r0)
            if (r0 == 0) goto L_0x0088
            y3.k r1 = r9.f24486e
            r1.getClass()
            java.lang.String r2 = "android:menu:checked"
            r3 = 0
            int r2 = r0.getInt(r2, r3)
            java.util.ArrayList r4 = r1.f24470d
            if (r2 == 0) goto L_0x0053
            r5 = 1
            r1.f24472f = r5
            int r5 = r4.size()
            r6 = 0
        L_0x0033:
            if (r6 >= r5) goto L_0x004e
            java.lang.Object r7 = r4.get(r6)
            y3.m r7 = (y3.m) r7
            boolean r8 = r7 instanceof y3.o
            if (r8 == 0) goto L_0x004b
            y3.o r7 = (y3.o) r7
            o.m r7 = r7.f24476a
            int r8 = r7.f21086a
            if (r8 != r2) goto L_0x004b
            r1.k(r7)
            goto L_0x004e
        L_0x004b:
            int r6 = r6 + 1
            goto L_0x0033
        L_0x004e:
            r1.f24472f = r3
            r1.j()
        L_0x0053:
            java.lang.String r1 = "android:menu:action_views"
            android.util.SparseArray r0 = r0.getSparseParcelableArray(r1)
            if (r0 == 0) goto L_0x0088
            int r1 = r4.size()
        L_0x005f:
            if (r3 >= r1) goto L_0x0088
            java.lang.Object r2 = r4.get(r3)
            y3.m r2 = (y3.m) r2
            boolean r5 = r2 instanceof y3.o
            if (r5 != 0) goto L_0x006c
            goto L_0x0085
        L_0x006c:
            y3.o r2 = (y3.o) r2
            o.m r2 = r2.f24476a
            android.view.View r5 = r2.getActionView()
            if (r5 != 0) goto L_0x0077
            goto L_0x0085
        L_0x0077:
            int r2 = r2.f21086a
            java.lang.Object r2 = r0.get(r2)
            y3.u r2 = (y3.u) r2
            if (r2 != 0) goto L_0x0082
            goto L_0x0085
        L_0x0082:
            r5.restoreHierarchyState(r2)
        L_0x0085:
            int r3 = r3 + 1
            goto L_0x005f
        L_0x0088:
            java.lang.String r0 = "android:menu:header"
            android.util.SparseArray r10 = r10.getSparseParcelableArray(r0)
            if (r10 == 0) goto L_0x0095
            android.widget.LinearLayout r0 = r9.f24483b
            r0.restoreHierarchyState(r10)
        L_0x0095:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.s.d(android.os.Parcelable):void");
    }

    public final void e(boolean z9) {
        k kVar = this.f24486e;
        if (kVar != null) {
            kVar.j();
            kVar.f1582a.b();
        }
    }

    public final boolean g(m mVar) {
        return false;
    }

    public final int getId() {
        return this.f24485d;
    }

    public final void i(Context context, o.k kVar) {
        this.f24487f = LayoutInflater.from(context);
        this.f24484c = kVar;
        this.f24479A = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    public final boolean j() {
        return false;
    }

    public final Parcelable k() {
        View view;
        Bundle bundle = new Bundle();
        if (this.f24482a != null) {
            SparseArray sparseArray = new SparseArray();
            this.f24482a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        k kVar = this.f24486e;
        if (kVar != null) {
            kVar.getClass();
            Bundle bundle2 = new Bundle();
            m mVar = kVar.f24471e;
            if (mVar != null) {
                bundle2.putInt("android:menu:checked", mVar.f21086a);
            }
            SparseArray sparseArray2 = new SparseArray();
            ArrayList arrayList = kVar.f24470d;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                m mVar2 = (m) arrayList.get(i6);
                if (mVar2 instanceof o) {
                    m mVar3 = ((o) mVar2).f24476a;
                    if (mVar3 != null) {
                        view = mVar3.getActionView();
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        SparseArray sparseArray3 = new SparseArray();
                        view.saveHierarchyState(sparseArray3);
                        sparseArray2.put(mVar3.f21086a, sparseArray3);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f24483b != null) {
            SparseArray sparseArray4 = new SparseArray();
            this.f24483b.saveHierarchyState(sparseArray4);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray4);
        }
        return bundle;
    }

    public final boolean l(C c9) {
        return false;
    }

    public final boolean m(m mVar) {
        return false;
    }

    public final void b(o.k kVar, boolean z9) {
    }
}
