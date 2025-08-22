package V;

import I7.c;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.l;

public final class N extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public static final N f5794h = new l(1);

    public final Object invoke(Object obj) {
        ViewGroup viewGroup;
        View view = (View) obj;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            return new c(viewGroup, 1);
        }
        return null;
    }
}
