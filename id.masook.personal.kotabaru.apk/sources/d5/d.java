package d5;

import H0.I;
import H0.L;
import H0.Y;
import android.view.View;
import kotlin.jvm.internal.k;

public final class d extends L {

    /* renamed from: e  reason: collision with root package name */
    public I f15709e;

    /* renamed from: f  reason: collision with root package name */
    public I f15710f;

    public final int[] b(Y y8, View view) {
        int i6;
        k.f(y8, "layoutManager");
        k.f(view, "targetView");
        int i9 = 0;
        if (y8.d()) {
            I i10 = this.f15710f;
            if (i10 == null || !k.a((Y) i10.f1571b, y8)) {
                this.f15710f = new I(y8, 0);
            }
            I i11 = this.f15710f;
            if (i11 != null) {
                i6 = i11.g(view) - ((Y) i11.f1571b).D();
            } else {
                k.m("horizontalHelper");
                throw null;
            }
        } else {
            i6 = 0;
        }
        if (y8.e()) {
            I i12 = this.f15709e;
            if (i12 == null || !k.a((Y) i12.f1571b, y8)) {
                this.f15709e = new I(y8, 1);
            }
            I i13 = this.f15709e;
            if (i13 != null) {
                i9 = i13.g(view) - ((Y) i13.f1571b).F();
            } else {
                k.m("verticalHelper");
                throw null;
            }
        }
        return new int[]{i6, i9};
    }
}
