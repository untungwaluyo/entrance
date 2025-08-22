package Q1;

import F3.e;
import K1.a;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final s f4730a = new e(8);

    /* JADX INFO: finally extract failed */
    public static C0152d a(a aVar, Drawable drawable, int i6, int i9) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z9 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            if (i6 != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i9 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i6 = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i9 = current.getIntrinsicHeight();
                    }
                    Lock lock = B.f4677d;
                    lock.lock();
                    Bitmap g5 = aVar.g(i6, i9, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(g5);
                        current.setBounds(0, 0, i6, i9);
                        current.draw(canvas);
                        canvas.setBitmap((Bitmap) null);
                        lock.unlock();
                        bitmap = g5;
                        z9 = true;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                current.toString();
            }
            bitmap = null;
            z9 = true;
        } else {
            bitmap = null;
        }
        if (!z9) {
            aVar = f4730a;
        }
        return C0152d.b(aVar, bitmap);
    }
}
