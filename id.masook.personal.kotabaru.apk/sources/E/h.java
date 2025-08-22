package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final float f770a = Float.NaN;

    /* renamed from: b  reason: collision with root package name */
    public final float f771b = Float.NaN;

    /* renamed from: c  reason: collision with root package name */
    public final float f772c = Float.NaN;

    /* renamed from: d  reason: collision with root package name */
    public final float f773d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public final int f774e = -1;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.j);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f774e);
                this.f774e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new o().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f773d = obtainStyledAttributes.getDimension(index, this.f773d);
            } else if (index == 2) {
                this.f771b = obtainStyledAttributes.getDimension(index, this.f771b);
            } else if (index == 3) {
                this.f772c = obtainStyledAttributes.getDimension(index, this.f772c);
            } else if (index == 4) {
                this.f770a = obtainStyledAttributes.getDimension(index, this.f770a);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
