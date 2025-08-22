package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.android.core.internal.threaddump.a;
import java.util.ArrayList;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f767a;

    /* renamed from: b  reason: collision with root package name */
    public final int f768b;

    /* renamed from: c  reason: collision with root package name */
    public int f769c;

    public g(ArrayList arrayList) {
        this.f767a = arrayList;
        this.f768b = arrayList.size();
    }

    public a a() {
        int i6 = this.f769c;
        if (i6 < 0 || i6 >= this.f768b) {
            return null;
        }
        this.f769c = i6 + 1;
        return (a) this.f767a.get(i6);
    }

    public g(Context context, XmlResourceParser xmlResourceParser) {
        this.f767a = new ArrayList();
        this.f769c = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.f895h);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                this.f768b = obtainStyledAttributes.getResourceId(index, this.f768b);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f769c);
                this.f769c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new o().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
