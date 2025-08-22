package Q1;

import H1.e;
import K1.a;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import d2.f;
import d2.m;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

public final class z extends C0153e {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4748c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(e.f1874a);

    /* renamed from: b  reason: collision with root package name */
    public final int f4749b = 40;

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f4748c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4749b).array());
    }

    /* JADX INFO: finally extract failed */
    public final Bitmap c(a aVar, Bitmap bitmap, int i6, int i9) {
        boolean z9;
        Paint paint = B.f4674a;
        int i10 = this.f4749b;
        if (i10 > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        f.a("roundingRadius must be greater than 0.", z9);
        Bitmap.Config d9 = B.d(bitmap);
        Bitmap c9 = B.c(aVar, bitmap);
        Bitmap g5 = aVar.g(c9.getWidth(), c9.getHeight(), d9);
        g5.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(c9, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, (float) g5.getWidth(), (float) g5.getHeight());
        Lock lock = B.f4677d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(g5);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f9 = (float) i10;
            canvas.drawRoundRect(rectF, f9, f9, paint2);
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
        if (!(obj instanceof z) || this.f4749b != ((z) obj).f4749b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return m.g(-569625254, m.g(this.f4749b, 17));
    }
}
