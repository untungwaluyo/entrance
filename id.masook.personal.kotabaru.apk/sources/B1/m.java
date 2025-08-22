package B1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.os.Build;
import java.io.Closeable;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final Matrix f388a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    public static final l f389b = new l(0);

    /* renamed from: c  reason: collision with root package name */
    public static final l f390c = new l(1);

    /* renamed from: d  reason: collision with root package name */
    public static final l f391d = new l(2);

    /* renamed from: e  reason: collision with root package name */
    public static final l f392e = new l(3);

    /* renamed from: f  reason: collision with root package name */
    public static final float f393f = ((float) (Math.sqrt(2.0d) / 2.0d));

    public static void a(Path path, float f9, float f10, float f11) {
        PathMeasure pathMeasure = (PathMeasure) f389b.get();
        Path path2 = (Path) f390c.get();
        Path path3 = (Path) f391d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f9 == 1.0f && f10 == 0.0f) && length >= 1.0f && ((double) Math.abs((f10 - f9) - 1.0f)) >= 0.01d) {
            float f12 = f9 * length;
            float f13 = f10 * length;
            float f14 = f11 * length;
            float min = Math.min(f12, f13) + f14;
            float max = Math.max(f12, f13) + f14;
            if (min >= length && max >= length) {
                min = (float) g.d(min, length);
                max = (float) g.d(max, length);
            }
            if (min < 0.0f) {
                min = (float) g.d(min, length);
            }
            if (max < 0.0f) {
                max = (float) g.d(max, length);
            }
            int i6 = (min > max ? 1 : (min == max ? 0 : -1));
            if (i6 == 0) {
                path.reset();
                return;
            }
            if (i6 >= 0) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e9) {
            throw e9;
        } catch (Exception unused) {
        }
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static Bitmap d(Bitmap bitmap, int i6, int i9) {
        if (bitmap.getWidth() == i6 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i6, i9, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static void e(Canvas canvas, RectF rectF, Paint paint, int i6) {
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i6);
        } else {
            canvas.saveLayer(rectF, paint);
        }
    }
}
