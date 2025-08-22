package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import d0.C0827a;
import d0.g;
import java.util.ArrayList;
import java.util.List;

public class DataBinderMapperImpl extends C0827a {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f7346a = new SparseIntArray(0);

    public final List a() {
        return new ArrayList(0);
    }

    public final g b(View view, int i6) {
        if (f7346a.get(i6) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public final g c(View[] viewArr, int i6) {
        if (viewArr.length == 0 || f7346a.get(i6) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
