package Q1;

import H1.e;
import K1.a;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* renamed from: Q1.h  reason: case insensitive filesystem */
public final class C0156h extends C0153e {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4704b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(e.f1874a);

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f4704b);
    }

    public final Bitmap c(a aVar, Bitmap bitmap, int i6, int i9) {
        float f9;
        float f10;
        Bitmap.Config config;
        Paint paint = B.f4674a;
        if (bitmap.getWidth() == i6 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f11 = 0.0f;
        if (bitmap.getWidth() * i9 > bitmap.getHeight() * i6) {
            f10 = ((float) i9) / ((float) bitmap.getHeight());
            f11 = (((float) i6) - (((float) bitmap.getWidth()) * f10)) * 0.5f;
            f9 = 0.0f;
        } else {
            f10 = ((float) i6) / ((float) bitmap.getWidth());
            f9 = (((float) i9) - (((float) bitmap.getHeight()) * f10)) * 0.5f;
        }
        matrix.setScale(f10, f10);
        matrix.postTranslate((float) ((int) (f11 + 0.5f)), (float) ((int) (f9 + 0.5f)));
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap g5 = aVar.g(i6, i9, config);
        g5.setHasAlpha(bitmap.hasAlpha());
        B.a(bitmap, g5, matrix);
        return g5;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0156h;
    }

    public final int hashCode() {
        return -599754482;
    }
}
