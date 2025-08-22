package K1;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import d2.m;
import d4.C0846b;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class g implements a {

    /* renamed from: f  reason: collision with root package name */
    public static final Bitmap.Config f3392f = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    public final k f3393a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f3394b;

    /* renamed from: c  reason: collision with root package name */
    public final C0846b f3395c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3396d;

    /* renamed from: e  reason: collision with root package name */
    public long f3397e;

    public g(long j) {
        k kVar = new k();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i6 = Build.VERSION.SDK_INT;
        hashSet.add((Object) null);
        if (i6 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f3396d = j;
        this.f3393a = kVar;
        this.f3394b = unmodifiableSet;
        this.f3395c = new C0846b(8);
    }

    public final synchronized Bitmap a(int i6, int i9, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap b9;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                if (config == Bitmap.Config.HARDWARE) {
                    throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
                }
            }
            k kVar = this.f3393a;
            if (config != null) {
                config2 = config;
            } else {
                config2 = f3392f;
            }
            b9 = kVar.b(i6, i9, config2);
            if (b9 != null) {
                long j = this.f3397e;
                this.f3393a.getClass();
                this.f3397e = j - ((long) m.c(b9));
                this.f3395c.getClass();
                b9.setHasAlpha(true);
                b9.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f3393a.getClass();
                k.c(m.d(config) * i6 * i9, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f3393a.getClass();
                k.c(m.d(config) * i6 * i9, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f3393a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b9;
    }

    public final synchronized void b(long j) {
        while (this.f3397e > j) {
            k kVar = this.f3393a;
            Bitmap bitmap = (Bitmap) kVar.f3408b.J();
            if (bitmap != null) {
                kVar.a(Integer.valueOf(m.c(bitmap)), bitmap);
            }
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.f3393a);
                }
                this.f3397e = 0;
                return;
            }
            this.f3395c.getClass();
            long j5 = this.f3397e;
            this.f3393a.getClass();
            this.f3397e = j5 - ((long) m.c(bitmap));
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f3393a.getClass();
                k.c(m.c(bitmap), bitmap.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f3393a);
            }
            bitmap.recycle();
        }
    }

    public final Bitmap f(int i6, int i9, Bitmap.Config config) {
        Bitmap a3 = a(i6, i9, config);
        if (a3 != null) {
            return a3;
        }
        if (config == null) {
            config = f3392f;
        }
        return Bitmap.createBitmap(i6, i9, config);
    }

    public final Bitmap g(int i6, int i9, Bitmap.Config config) {
        Bitmap a3 = a(i6, i9, config);
        if (a3 != null) {
            a3.eraseColor(0);
            return a3;
        }
        if (config == null) {
            config = f3392f;
        }
        return Bitmap.createBitmap(i6, i9, config);
    }

    public final synchronized void h(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable()) {
                        this.f3393a.getClass();
                        if (((long) m.c(bitmap)) <= this.f3396d) {
                            if (this.f3394b.contains(bitmap.getConfig())) {
                                this.f3393a.getClass();
                                int c9 = m.c(bitmap);
                                this.f3393a.e(bitmap);
                                this.f3395c.getClass();
                                this.f3397e += (long) c9;
                                if (Log.isLoggable("LruBitmapPool", 2)) {
                                    this.f3393a.getClass();
                                    k.c(m.c(bitmap), bitmap.getConfig());
                                }
                                if (Log.isLoggable("LruBitmapPool", 2)) {
                                    Objects.toString(this.f3393a);
                                }
                                b(this.f3396d);
                                return;
                            }
                        }
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f3393a.getClass();
                        k.c(m.c(bitmap), bitmap.getConfig());
                        bitmap.isMutable();
                        this.f3394b.contains(bitmap.getConfig());
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            throw new NullPointerException("Bitmap must not be null");
        }
    }

    public final void i(int i6) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i6 >= 40 || (Build.VERSION.SDK_INT >= 23 && i6 >= 20)) {
            k();
        } else if (i6 >= 20 || i6 == 15) {
            b(this.f3396d / 2);
        }
    }

    public final void k() {
        Log.isLoggable("LruBitmapPool", 3);
        b(0);
    }
}
