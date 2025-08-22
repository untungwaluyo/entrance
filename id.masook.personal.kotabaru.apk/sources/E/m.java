package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public int f864a;

    /* renamed from: b  reason: collision with root package name */
    public int f865b;

    /* renamed from: c  reason: collision with root package name */
    public float f866c;

    /* renamed from: d  reason: collision with root package name */
    public float f867d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f894g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 1) {
                this.f866c = obtainStyledAttributes.getFloat(index, this.f866c);
            } else if (index == 0) {
                int i9 = obtainStyledAttributes.getInt(index, this.f864a);
                this.f864a = i9;
                this.f864a = o.f881d[i9];
            } else if (index == 4) {
                this.f865b = obtainStyledAttributes.getInt(index, this.f865b);
            } else if (index == 3) {
                this.f867d = obtainStyledAttributes.getFloat(index, this.f867d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
