package s0;

import A1.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import r0.C1667a;
import t0.C1736a;
import t0.C1738c;
import t0.C1739d;

public final class w implements LayoutInflater.Factory2 {

    /* renamed from: a  reason: collision with root package name */
    public final C1689E f23127a;

    public w(C1689E e9) {
        this.f23127a = e9;
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z9;
        K k2;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        C1689E e9 = this.f23127a;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, e9);
        }
        FragmentActivity fragmentActivity = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue((String) null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1667a.f22655a);
        int i6 = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                z9 = C1709q.class.isAssignableFrom(z.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                z9 = false;
            }
            if (z9) {
                if (view != null) {
                    i6 = view.getId();
                }
                if (i6 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                C1709q B9 = resourceId != -1 ? e9.B(resourceId) : null;
                if (B9 == null && string != null) {
                    B9 = e9.C(string);
                }
                if (B9 == null && i6 != -1) {
                    B9 = e9.B(i6);
                }
                if (B9 == null) {
                    z E9 = e9.E();
                    context.getClassLoader();
                    B9 = E9.a(attributeValue);
                    B9.f23101n = true;
                    B9.f23110w = resourceId != 0 ? resourceId : i6;
                    B9.x = i6;
                    B9.f23111y = string;
                    B9.f23102o = true;
                    B9.f23106s = e9;
                    s sVar = e9.f22926t;
                    B9.f23107t = sVar;
                    FragmentActivity fragmentActivity2 = sVar.f23116b;
                    B9.f23074E = true;
                    if (sVar != null) {
                        fragmentActivity = sVar.f23115a;
                    }
                    if (fragmentActivity != null) {
                        B9.f23074E = true;
                    }
                    k2 = e9.a(B9);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        B9.toString();
                        Integer.toHexString(resourceId);
                    }
                } else if (!B9.f23102o) {
                    B9.f23102o = true;
                    B9.f23106s = e9;
                    s sVar2 = e9.f22926t;
                    B9.f23107t = sVar2;
                    FragmentActivity fragmentActivity3 = sVar2.f23116b;
                    B9.f23074E = true;
                    if (sVar2 != null) {
                        fragmentActivity = sVar2.f23115a;
                    }
                    if (fragmentActivity != null) {
                        B9.f23074E = true;
                    }
                    k2 = e9.f(B9);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        B9.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i6) + " with another fragment for " + attributeValue);
                }
                ViewGroup viewGroup = (ViewGroup) view;
                C1738c cVar = C1739d.f23340a;
                C1739d.b(new C1736a(B9, "Attempting to use <fragment> tag to add fragment " + B9 + " to container " + viewGroup));
                C1739d.a(B9).getClass();
                B9.f23075F = viewGroup;
                k2.k();
                k2.j();
                View view2 = B9.f23076G;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (B9.f23076G.getTag() == null) {
                        B9.f23076G.setTag(string);
                    }
                    B9.f23076G.addOnAttachStateChangeListener(new v(this, k2));
                    return B9.f23076G;
                }
                throw new IllegalStateException(c.k("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }
}
