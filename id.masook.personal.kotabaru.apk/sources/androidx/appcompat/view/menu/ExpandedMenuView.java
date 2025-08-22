package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import g6.V;
import o.j;
import o.k;
import o.m;
import o.w;
import o.y;

public final class ExpandedMenuView extends ListView implements j, y, AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f6855b = {16842964, 16843049};

    /* renamed from: a  reason: collision with root package name */
    public k f6856a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        V X2 = V.X(context, attributeSet, f6855b, 16842868);
        TypedArray typedArray = (TypedArray) X2.f16483c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(X2.Q(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(X2.Q(1));
        }
        X2.Z();
    }

    public final void c(k kVar) {
        this.f6856a = kVar;
    }

    public final boolean d(m mVar) {
        return this.f6856a.q(mVar, (w) null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        d((m) getAdapter().getItem(i6));
    }
}
