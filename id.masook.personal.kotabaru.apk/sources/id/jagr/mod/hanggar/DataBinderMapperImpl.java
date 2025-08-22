package id.jagr.mod.hanggar;

import android.util.SparseIntArray;
import android.view.View;
import d0.C0827a;
import d0.g;
import java.util.ArrayList;
import java.util.List;

public class DataBinderMapperImpl extends C0827a {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f17568a = new SparseIntArray(0);

    public final List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    public final g b(View view, int i6) {
        if (f17568a.get(i6) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public final g c(View[] viewArr, int i6) {
        if (viewArr.length == 0 || f17568a.get(i6) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
