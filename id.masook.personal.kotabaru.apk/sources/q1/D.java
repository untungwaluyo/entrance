package Q1;

import H1.h;
import H1.j;
import J1.z;
import S1.b;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

public final class D implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4680a;

    public /* synthetic */ D(int i6) {
        this.f4680a = i6;
    }

    public final z a(Object obj, int i6, int i9, h hVar) {
        switch (this.f4680a) {
            case 0:
                return new C((Bitmap) obj, 0);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new b(drawable, 0);
                }
                return null;
            default:
                return new C((File) obj);
        }
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, h hVar) {
        switch (this.f4680a) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                return true;
            case 1:
                Drawable drawable = (Drawable) obj;
                return true;
            default:
                File file = (File) obj;
                return true;
        }
    }
}
