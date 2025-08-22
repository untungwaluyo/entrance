package d2;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f15672a = "0123456789abcdef".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f15673b = new char[64];

    /* renamed from: c  reason: collision with root package name */
    public static volatile Handler f15674c;

    public static void a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public static int c(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        } else {
            throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
        }
    }

    public static int d(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i6 = l.f15671a[config.ordinal()];
        if (i6 == 1) {
            return 1;
        }
        if (i6 == 2 || i6 == 3) {
            return 2;
        }
        if (i6 != 4) {
            return 4;
        }
        return 8;
    }

    public static ArrayList e(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static Handler f() {
        if (f15674c == null) {
            synchronized (m.class) {
                try {
                    if (f15674c == null) {
                        f15674c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15674c;
    }

    public static int g(int i6, int i9) {
        return (i9 * 31) + i6;
    }

    public static int h(int i6, Object obj) {
        int i9;
        if (obj == null) {
            i9 = 0;
        } else {
            i9 = obj.hashCode();
        }
        return g(i9, i6);
    }

    public static boolean i(int i6, int i9) {
        if ((i6 > 0 || i6 == Integer.MIN_VALUE) && (i9 > 0 || i9 == Integer.MIN_VALUE)) {
            return true;
        }
        return false;
    }
}
