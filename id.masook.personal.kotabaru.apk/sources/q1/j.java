package Q1;

import H1.e;
import K1.a;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

public final class j extends C0153e {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4706b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(e.f1874a);

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f4706b);
    }

    /* JADX INFO: finally extract failed */
    public final Bitmap c(a aVar, Bitmap bitmap, int i6, int i9) {
        Paint paint = B.f4674a;
        int min = Math.min(i6, i9);
        float f9 = (float) min;
        float f10 = f9 / 2.0f;
        float width = (float) bitmap.getWidth();
        float height = (float) bitmap.getHeight();
        float max = Math.max(f9 / width, f9 / height);
        float f11 = width * max;
        float f12 = max * height;
        float f13 = (f9 - f11) / 2.0f;
        float f14 = (f9 - f12) / 2.0f;
        RectF rectF = new RectF(f13, f14, f11 + f13, f12 + f14);
        Bitmap c9 = B.c(aVar, bitmap);
        Bitmap g5 = aVar.g(min, min, B.d(bitmap));
        g5.setHasAlpha(true);
        Lock lock = B.f4677d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(g5);
            canvas.drawCircle(f10, f10, f10, B.f4675b);
            canvas.drawBitmap(c9, (Rect) null, rectF, B.f4676c);
            canvas.setBitmap((Bitmap) null);
            lock.unlock();
            if (!c9.equals(bitmap)) {
                aVar.h(c9);
            }
            return g5;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        return obj instanceof j;
    }

    public final int hashCode() {
        return 1101716364;
    }
}
