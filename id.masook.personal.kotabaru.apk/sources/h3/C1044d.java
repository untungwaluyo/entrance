package h3;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import u.i;

/* renamed from: h3.d  reason: case insensitive filesystem */
public final class C1044d {

    /* renamed from: a  reason: collision with root package name */
    public final i f16924a = new i(0);

    /* renamed from: b  reason: collision with root package name */
    public final i f16925b = new i(0);

    public static C1044d a(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static C1044d b(Context context, int i6) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i6);
            if (loadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return c(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i6);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [h3.e, java.lang.Object] */
    public static C1044d c(ArrayList arrayList) {
        C1044d dVar = new C1044d();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Animator animator = (Animator) arrayList.get(i6);
            if (animator instanceof ObjectAnimator) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                dVar.f16925b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
                String propertyName = objectAnimator.getPropertyName();
                long startDelay = objectAnimator.getStartDelay();
                long duration = objectAnimator.getDuration();
                TimeInterpolator interpolator = objectAnimator.getInterpolator();
                if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                    interpolator = C1041a.f16919b;
                } else if (interpolator instanceof AccelerateInterpolator) {
                    interpolator = C1041a.f16920c;
                } else if (interpolator instanceof DecelerateInterpolator) {
                    interpolator = C1041a.f16921d;
                }
                ? obj = new Object();
                obj.f16929d = 0;
                obj.f16930e = 1;
                obj.f16926a = startDelay;
                obj.f16927b = duration;
                obj.f16928c = interpolator;
                obj.f16929d = objectAnimator.getRepeatCount();
                obj.f16930e = objectAnimator.getRepeatMode();
                dVar.f16924a.put(propertyName, obj);
                i6++;
            } else {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
        }
        return dVar;
    }

    public final e d(String str) {
        i iVar = this.f16924a;
        if (iVar.get(str) != null) {
            return (e) iVar.get(str);
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044d)) {
            return false;
        }
        return this.f16924a.equals(((C1044d) obj).f16924a);
    }

    public final int hashCode() {
        return this.f16924a.hashCode();
    }

    public final String toString() {
        return "\n" + C1044d.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f16924a + "}\n";
    }
}
