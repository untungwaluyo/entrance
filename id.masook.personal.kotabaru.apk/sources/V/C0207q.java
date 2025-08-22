package V;

import K.b;
import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: V.q  reason: case insensitive filesystem */
public final class C0207q {

    /* renamed from: a  reason: collision with root package name */
    public final PointerIcon f5877a;

    public C0207q(PointerIcon pointerIcon) {
        this.f5877a = pointerIcon;
    }

    public static C0207q b(Context context, int i6) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new C0207q(b.f(context, i6));
        }
        return new C0207q((PointerIcon) null);
    }

    public Object a() {
        return this.f5877a;
    }
}
