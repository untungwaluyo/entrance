package Q1;

import H1.e;
import K1.a;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

public final class i extends C0153e {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4705b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(e.f1874a);

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f4705b);
    }

    public final Bitmap c(a aVar, Bitmap bitmap, int i6, int i9) {
        Paint paint = B.f4674a;
        if (bitmap.getWidth() > i6 || bitmap.getHeight() > i9) {
            Log.isLoggable("TransformationUtils", 2);
            return B.b(aVar, bitmap, i6, i9);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    public final boolean equals(Object obj) {
        return obj instanceof i;
    }

    public final int hashCode() {
        return -670243078;
    }
}
