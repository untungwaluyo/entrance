package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import h.C1014a;

public class AlertController$RecycleListView extends ListView {

    /* renamed from: a  reason: collision with root package name */
    public final int f6841a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6842b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16824u);
        this.f6842b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f6841a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
