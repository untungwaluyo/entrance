package Q1;

import H1.l;
import J1.z;
import K1.a;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.b;
import d2.m;

/* renamed from: Q1.e  reason: case insensitive filesystem */
public abstract class C0153e implements l {
    public final z b(Context context, z zVar, int i6, int i9) {
        if (m.i(i6, i9)) {
            a aVar = b.a(context).f9217a;
            Bitmap bitmap = (Bitmap) zVar.get();
            if (i6 == Integer.MIN_VALUE) {
                i6 = bitmap.getWidth();
            }
            if (i9 == Integer.MIN_VALUE) {
                i9 = bitmap.getHeight();
            }
            Bitmap c9 = c(aVar, bitmap, i6, i9);
            if (bitmap.equals(c9)) {
                return zVar;
            }
            return C0152d.b(aVar, c9);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i6 + " or height: " + i9 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap c(a aVar, Bitmap bitmap, int i6, int i9);
}
