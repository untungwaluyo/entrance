package y3;

import D5.a;
import X0.n;
import X0.v;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* renamed from: y3.B  reason: case insensitive filesystem */
public final class C1873B extends n {
    public final void c(v vVar) {
        View view = vVar.f6367b;
        if (view instanceof TextView) {
            vVar.f6366a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    public final void f(v vVar) {
        View view = vVar.f6367b;
        if (view instanceof TextView) {
            vVar.f6366a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    public final Animator j(ViewGroup viewGroup, v vVar, v vVar2) {
        float f9;
        if (vVar == null || vVar2 == null || !(vVar.f6367b instanceof TextView)) {
            return null;
        }
        View view = vVar2.f6367b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap hashMap = vVar.f6366a;
        HashMap hashMap2 = vVar2.f6366a;
        float f10 = 1.0f;
        if (hashMap.get("android:textscale:scale") != null) {
            f9 = ((Float) hashMap.get("android:textscale:scale")).floatValue();
        } else {
            f9 = 1.0f;
        }
        if (hashMap2.get("android:textscale:scale") != null) {
            f10 = ((Float) hashMap2.get("android:textscale:scale")).floatValue();
        }
        if (f9 == f10) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f9, f10});
        ofFloat.addUpdateListener(new a(textView, 6));
        return ofFloat;
    }
}
