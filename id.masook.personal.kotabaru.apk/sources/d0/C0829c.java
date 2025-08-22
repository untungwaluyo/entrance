package d0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;

/* renamed from: d0.c  reason: case insensitive filesystem */
public abstract class C0829c {

    /* renamed from: a  reason: collision with root package name */
    public static final DataBinderMapperImpl f15534a = new DataBinderMapperImpl();

    public static g a(ViewGroup viewGroup, int i6, int i9) {
        int childCount = viewGroup.getChildCount();
        int i10 = childCount - i6;
        DataBinderMapperImpl dataBinderMapperImpl = f15534a;
        if (i10 == 1) {
            return dataBinderMapperImpl.b(viewGroup.getChildAt(childCount - 1), i9);
        }
        View[] viewArr = new View[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            viewArr[i11] = viewGroup.getChildAt(i11 + i6);
        }
        return dataBinderMapperImpl.c(viewArr, i9);
    }

    public static g b(LayoutInflater layoutInflater, int i6, ViewGroup viewGroup, boolean z9) {
        boolean z10;
        int i9 = 0;
        if (viewGroup == null || !z9) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i9 = viewGroup.getChildCount();
        }
        View inflate = layoutInflater.inflate(i6, viewGroup, z9);
        if (z10) {
            return a(viewGroup, i9, i6);
        }
        return f15534a.b(inflate, i6);
    }
}
